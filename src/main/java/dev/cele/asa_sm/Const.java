package dev.cele.asa_sm;

import org.apache.commons.lang3.SystemUtils;

import java.nio.file.Path;

public final class Const {
    public final static String ASA_STEAM_GAME_NUMBER = "2430930";

    /**
     * Folder that holds data, servers and steamcmd: the install folder when started from the packaged
     * "ASA Server Manager.exe" (jpackage sets jpackage.app-path), otherwise the working directory.
     */
    public final static Path APP_DIR = appDir();

    public final static Path DATA_DIR = APP_DIR.resolve("data");
    public final static Path PROFILES_DIR = DATA_DIR.resolve("profiles");
    public final static Path SERVERS_DIR = APP_DIR.resolve("servers");
    public final static Path STEAM_CMD_DIR = APP_DIR.resolve("steamcmd");


    public final static Path THEME_DIR = DATA_DIR.resolve("themes");
    public final static Path MOD_CACHE_DIR = DATA_DIR.resolve("mod_cache");

    public final static Path SETTINGS_FILE = DATA_DIR.resolve("settings.json");

    public final static Path TEMP_DIR = SystemUtils.getJavaIoTmpDir().toPath().resolve("asa_sm");

    private static Path appDir() {
        var launcher = System.getProperty("jpackage.app-path");
        if (launcher != null && !launcher.isBlank()) {
            var parent = Path.of(launcher).toAbsolutePath().getParent();
            if (parent != null) return parent;
        }
        return Path.of("").toAbsolutePath();
    }
}
