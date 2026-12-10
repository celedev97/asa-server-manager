package dev.cele.asa_sm.services;

import dev.cele.asa_sm.Const;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Reads the version of an installed ASA dedicated server.
 * <ul>
 *     <li>the Steam build id, from the SteamCMD app manifest: available as soon as the server is installed</li>
 *     <li>the game version (e.g. 65.20), from the server log: available only after the server has been started once</li>
 * </ul>
 */
public final class ServerVersionReader {
    private static final Pattern BUILD_ID = Pattern.compile("\"buildid\"\\s+\"(\\d+)\"");
    private static final Pattern GAME_VERSION = Pattern.compile("ARK Version:\\s*v?(\\d+(?:\\.\\d+)+)");

    private ServerVersionReader() {
    }

    public static Path appManifest(Path serverPath) {
        return serverPath.resolve("steamapps").resolve("appmanifest_" + Const.ASA_STEAM_GAME_NUMBER + ".acf");
    }

    public static Path serverLog(Path serverPath) {
        return serverPath.resolve("ShooterGame").resolve("Saved").resolve("Logs").resolve("ShooterGame.log");
    }

    /** The Steam build id of the installed server, from steamapps/appmanifest_2430930.acf. */
    public static Optional<String> readBuildId(Path serverPath) {
        var manifest = appManifest(serverPath);
        if (!Files.isRegularFile(manifest)) return Optional.empty();
        try {
            var matcher = BUILD_ID.matcher(Files.readString(manifest, StandardCharsets.UTF_8));
            return matcher.find() ? Optional.of(matcher.group(1)) : Optional.empty();
        } catch (IOException e) {
            return Optional.empty();
        }
    }

    /** The game version written by the server in its log at startup ("ARK Version: 65.20"). */
    public static Optional<String> readGameVersion(Path serverPath) {
        var logFile = serverLog(serverPath);
        if (!Files.isRegularFile(logFile)) return Optional.empty();
        // the log can be huge and is kept open by the running server: read it line by line, shared
        try (var reader = openText(new FileInputStream(logFile.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                var matcher = GAME_VERSION.matcher(line);
                if (matcher.find()) return Optional.of(matcher.group(1));
            }
        } catch (IOException ignored) {
        }
        return Optional.empty();
    }

    /** Text shown in the UI, e.g. "65.20 (build 16345622)", "build 16345622" or "?" */
    public static String describe(Path serverPath) {
        var gameVersion = readGameVersion(serverPath);
        var buildId = readBuildId(serverPath);
        if (gameVersion.isPresent() && buildId.isPresent()) {
            return gameVersion.get() + " (build " + buildId.get() + ")";
        }
        return gameVersion.orElseGet(() -> buildId.map(id -> "build " + id).orElse("?"));
    }

    /** Opens a text stream honoring a UTF-16 byte order mark (Unreal logs can be UTF-16), UTF-8 otherwise. */
    static BufferedReader openText(InputStream input) throws IOException {
        var stream = new PushbackInputStream(input, 3);
        var bom = new byte[3];
        var read = stream.read(bom, 0, 3);
        Charset charset = StandardCharsets.UTF_8;
        var skip = 0;
        if (read >= 2 && (bom[0] & 0xFF) == 0xFF && (bom[1] & 0xFF) == 0xFE) {
            charset = StandardCharsets.UTF_16LE;
            skip = 2;
        } else if (read >= 2 && (bom[0] & 0xFF) == 0xFE && (bom[1] & 0xFF) == 0xFF) {
            charset = StandardCharsets.UTF_16BE;
            skip = 2;
        } else if (read == 3 && (bom[0] & 0xFF) == 0xEF && (bom[1] & 0xFF) == 0xBB && (bom[2] & 0xFF) == 0xBF) {
            skip = 3;
        }
        if (read > skip) stream.unread(bom, skip, read - skip);
        return new BufferedReader(new InputStreamReader(stream, charset));
    }
}
