package dev.cele.asa_sm.services;

import dev.cele.asa_sm.dto.github.Asset;
import dev.cele.asa_sm.dto.github.Release;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UpdateServiceTest {

    private static Release release(String tag, boolean draft, boolean prerelease, String... assetNames) {
        var release = new Release();
        release.setTag_name(tag);
        release.setDraft(draft);
        release.setPrerelease(prerelease);
        release.setAssets(java.util.Arrays.stream(assetNames).map(name -> {
            var asset = new Asset();
            asset.setName(name);
            return asset;
        }).toArray(Asset[]::new));
        return release;
    }

    @Test
    void comparesEveryPartOfTheVersion() {
        assertTrue(UpdateService.isNewer("v0.0.24", "0.0.23"));
        assertTrue(UpdateService.isNewer("v0.1.0", "0.0.23"));
        assertTrue(UpdateService.isNewer("v1.0.0", "0.9.9"));
        // the old check said yes here: any part bigger, regardless of the more significant ones
        assertFalse(UpdateService.isNewer("v0.0.5", "0.1.0"));
        assertFalse(UpdateService.isNewer("v0.0.23", "0.0.23"));
        assertFalse(UpdateService.isNewer("v0.0.22", "v0.0.23"));
    }

    @Test
    void unknownVersionsAreNeverNewer() {
        assertFalse(UpdateService.isNewer("nightly", "0.0.23"));
        assertFalse(UpdateService.isNewer("v0.0.24", "dev"));
        assertFalse(UpdateService.isNewer(null, "0.0.23"));
    }

    @Test
    void latestReleaseIsTheHighestVersionIncludingPrereleases() {
        var latest = UpdateService.latestRelease(List.of(
                release("v0.0.22", false, false),
                release("v0.0.24", false, true),
                release("v0.0.30", true, false), // draft: not published
                release("v0.0.9", false, false),
                release("not-a-version", false, false)
        ));
        assertEquals("v0.0.24", latest.map(Release::getTag_name).orElse(null));
        assertEquals(Optional.empty(), UpdateService.latestRelease(List.of()));
    }

    @Test
    void picksTheSetupInstaller() {
        assertEquals("asa_sm_setup.exe",
                UpdateService.findInstaller(release("v1.0.0", false, false, "asa_sm.jar", "other.exe", "asa_sm_setup.exe"))
                        .map(Asset::getName).orElse(null));
        assertEquals("other.exe",
                UpdateService.findInstaller(release("v1.0.0", false, false, "asa_sm.jar", "other.exe"))
                        .map(Asset::getName).orElse(null));
        assertTrue(UpdateService.findInstaller(release("v1.0.0", false, false, "asa_sm.jar")).isEmpty());
    }

    @Test
    void displayVersionHasASingleV() {
        assertEquals("v0.0.23", UpdateService.displayVersion("v0.0.23"));
        assertEquals("v0.0.23", UpdateService.displayVersion("0.0.23"));
    }
}
