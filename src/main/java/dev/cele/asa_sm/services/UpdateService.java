package dev.cele.asa_sm.services;

import dev.cele.asa_sm.Const;
import dev.cele.asa_sm.dto.github.Asset;
import dev.cele.asa_sm.dto.github.Release;
import dev.cele.asa_sm.feign.GithubClient;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Checks GitHub for new releases and installs them.
 * <ul>
 *     <li>{@link #checkForUpdates(Window)}: at startup, silent, only if enabled in the settings; does nothing on errors</li>
 *     <li>{@link #checkForUpdatesManual(Window)}: from the menu, always runs and always tells the outcome</li>
 * </ul>
 * When a newer version is found the user can install it now (the installer is downloaded and run silently,
 * then it restarts the app), be asked later, or skip that version.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UpdateService {
    private static final String GITHUB_OWNER = "celedev97";
    private static final String GITHUB_REPO = "asa-server-manager";
    private static final Pattern VERSION_REGEX = Pattern.compile("v?(\\d+)\\.(\\d+)\\.(\\d+)");

    private final GithubClient githubClient;
    private final SettingsService settingsService;

    @Getter
    @Value("${application.version}")
    private String currentVersion;

    /** Local and snapshot builds never look for updates on their own. */
    public boolean isDevBuild() {
        return currentVersion == null || currentVersion.contains("SNAPSHOT") || parseSemver(currentVersion).isEmpty();
    }

    // region entry points

    /** Startup check: silent, honors the "auto update" setting and the skipped version. */
    public void checkForUpdates(Window owner) {
        if (!Boolean.TRUE.equals(settingsService.getSettings().getAutoUpdate())) return;
        if (isDevBuild()) {
            log.info("Development build ({}), skipping the update check", currentVersion);
            return;
        }
        fetchAndNotify(owner, true);
    }

    /** Manual check (Help menu, settings): always runs, reports "up to date" and errors too. */
    public void checkForUpdatesManual(Window owner) {
        fetchAndNotify(owner, false);
    }

    // endregion

    private void fetchAndNotify(Window owner, boolean silent) {
        new SwingWorker<Optional<Release>, Void>() {
            @Override
            protected Optional<Release> doInBackground() {
                log.info("Checking for updates...");
                return latestRelease(Arrays.asList(githubClient.getReleases(GITHUB_OWNER, GITHUB_REPO, 20)));
            }

            @Override
            protected void done() {
                Optional<Release> latest;
                try {
                    latest = get();
                } catch (Exception e) {
                    log.warn("Update check failed", e);
                    if (!silent) {
                        JOptionPane.showMessageDialog(owner, "Could not reach GitHub. Check your connection.",
                                "Update check failed", JOptionPane.WARNING_MESSAGE);
                    }
                    return;
                }

                if (latest.isEmpty()) {
                    if (!silent) {
                        JOptionPane.showMessageDialog(owner, "No release found.", "Update check", JOptionPane.INFORMATION_MESSAGE);
                    }
                    return;
                }

                var release = latest.get();
                var newTag = release.getTag_name();
                if (!isNewer(newTag, currentVersion)) {
                    log.info("Up to date ({}, latest release {})", currentVersion, newTag);
                    if (!silent) {
                        JOptionPane.showMessageDialog(owner, "ASA Server Manager " + displayVersion(currentVersion) + " is up to date.",
                                "No updates", JOptionPane.INFORMATION_MESSAGE);
                    }
                    return;
                }
                if (silent && newTag.equals(settingsService.getSettings().getIgnoredUpdateVersion())) {
                    log.info("Release {} was skipped by the user", newTag);
                    return;
                }

                askAndInstall(owner, release);
            }
        }.execute();
    }

    private void askAndInstall(Window owner, Release release) {
        var newTag = release.getTag_name();
        var installer = SystemUtils.IS_OS_WINDOWS ? findInstaller(release) : Optional.<Asset>empty();

        String[] options = {installer.isPresent() ? "Install now" : "Open release page", "Ask me later", "Skip this version"};
        var choice = JOptionPane.showOptionDialog(
                owner,
                "ASA Server Manager " + displayVersion(newTag) + " is available (current: " + displayVersion(currentVersion) + ")."
                        + "\n\nWould you like to update?",
                "Update available",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {
            case 0 -> {
                if (installer.isPresent()) downloadAndInstall(owner, installer.get());
                else openBrowser(owner, release.getHtml_url());
            }
            case 2 -> {
                settingsService.getSettings().setIgnoredUpdateVersion(newTag);
                settingsService.save();
            }
            default -> {
                // ask me later: nothing to do, the next startup will ask again
            }
        }
    }

    // region download and install

    private void downloadAndInstall(Window owner, Asset asset) {
        var monitor = new ProgressMonitor(owner, "Downloading update...", asset.getName(), 0, 100);
        monitor.setMillisToDecideToPopup(300);
        monitor.setMillisToPopup(500);

        new SwingWorker<File, Integer>() {
            @Override
            protected File doInBackground() throws Exception {
                var file = File.createTempFile("asa_sm_update_", ".exe");
                file.deleteOnExit();

                var client = HttpClient.newBuilder()
                        .followRedirects(HttpClient.Redirect.NORMAL)
                        .connectTimeout(Duration.ofSeconds(10))
                        .build();
                var request = HttpRequest.newBuilder(URI.create(asset.getBrowser_download_url()))
                        .header("User-Agent", "ASA-Server-Manager/" + currentVersion)
                        .GET()
                        .build();
                var response = client.send(request, HttpResponse.BodyHandlers.ofInputStream());
                if (response.statusCode() != 200) {
                    throw new IOException("HTTP " + response.statusCode() + " while downloading " + asset.getName());
                }

                long size = asset.getSize() == null ? -1 : asset.getSize();
                try (var input = response.body(); var output = new FileOutputStream(file)) {
                    var buffer = new byte[64 * 1024];
                    long total = 0;
                    int read;
                    while ((read = input.read(buffer)) >= 0) {
                        if (isCancelled()) return null;
                        output.write(buffer, 0, read);
                        total += read;
                        if (size > 0) publish((int) (total * 100 / size));
                    }
                }
                return file;
            }

            @Override
            protected void process(List<Integer> chunks) {
                monitor.setProgress(chunks.get(chunks.size() - 1));
                if (monitor.isCanceled()) cancel(true);
            }

            @Override
            protected void done() {
                monitor.close();
                if (isCancelled()) return;
                try {
                    var installerFile = get();
                    if (installerFile == null) return;
                    log.info("Running the installer {}", installerFile);
                    // the installer closes this app, updates it and starts it again
                    new ProcessBuilder(installerFile.getAbsolutePath(), "/SILENT", "/FORCECLOSEAPPLICATIONS", "/RESTARTAPPLICATIONS")
                            .start();
                    System.exit(0);
                } catch (Exception e) {
                    log.error("Update failed", e);
                    JOptionPane.showMessageDialog(owner, "Update failed:\n" + e.getMessage(), "Update", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void openBrowser(Window owner, String url) {
        try {
            Desktop.getDesktop().browse(URI.create(url));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(owner, "Open in your browser:\n" + url);
        }
    }

    // endregion

    // region helpers (package visible for tests)

    /** The installer published by the release workflow (asa_sm_setup.exe), or any .exe as a fallback. */
    static Optional<Asset> findInstaller(Release release) {
        if (release.getAssets() == null) return Optional.empty();
        var assets = Arrays.stream(release.getAssets()).filter(Objects::nonNull).toList();
        return assets.stream().filter(a -> StringUtils.endsWithIgnoreCase(a.getName(), "_setup.exe")).findFirst()
                .or(() -> assets.stream().filter(a -> StringUtils.endsWithIgnoreCase(a.getName(), ".exe")).findFirst());
    }

    /** The highest version among the published releases (drafts excluded, pre-releases included). */
    static Optional<Release> latestRelease(List<Release> releases) {
        return releases.stream()
                .filter(Objects::nonNull)
                .filter(r -> !r.isDraft())
                .filter(r -> parseSemver(r.getTag_name()).isPresent())
                .max(Comparator.comparing(r -> parseSemver(r.getTag_name()).get(), UpdateService::compareSemver));
    }

    static boolean isNewer(String candidate, String current) {
        var c = parseSemver(current);
        var n = parseSemver(candidate);
        return c.isPresent() && n.isPresent() && compareSemver(n.get(), c.get()) > 0;
    }

    static Optional<int[]> parseSemver(String version) {
        if (version == null) return Optional.empty();
        var matcher = VERSION_REGEX.matcher(version);
        if (!matcher.find()) return Optional.empty();
        return Optional.of(new int[]{
                Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)), Integer.parseInt(matcher.group(3))
        });
    }

    private static int compareSemver(int[] a, int[] b) {
        return Arrays.compare(a, b);
    }

    /** "v0.0.24" and "0.0.24" are both shown as "v0.0.24". */
    public static String displayVersion(String version) {
        return version == null ? "?" : "v" + version.replaceFirst("^v", "");
    }

    // endregion

    /** Before the settings had it, a skipped version was saved in data/ignoredVersion.txt: carry it over once. */
    @jakarta.annotation.PostConstruct
    void migrateIgnoredVersionFile() {
        var oldFile = Const.DATA_DIR.resolve("ignoredVersion.txt");
        if (!Files.isRegularFile(oldFile)) return;
        try {
            var settings = settingsService.getSettings();
            if (StringUtils.isEmpty(settings.getIgnoredUpdateVersion())) {
                settings.setIgnoredUpdateVersion(Files.readString(oldFile).trim());
                settingsService.save();
            }
            Files.delete(oldFile);
        } catch (Exception e) {
            log.warn("Could not migrate {}", oldFile, e);
        }
    }
}
