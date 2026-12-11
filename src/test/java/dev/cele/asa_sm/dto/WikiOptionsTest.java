package dev.cele.asa_sm.dto;

import dev.cele.asa_sm.dto.ini.game_user_settings.GameUserSettingsINI;
import dev.cele.asa_sm.services.IniSerializerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class WikiOptionsTest {

    @Test
    void newCommandLineOptionsAreWrittenOnlyWhenSet() {
        var dto = new AsaServerConfigDto();
        var before = Arrays.asList(dto.getCommand());
        assertFalse(before.contains("-NoAI"));
        assertFalse(before.stream().anyMatch(it -> it.startsWith("-ActiveEvent")));
        assertFalse(before.get(1).contains("MapPlayerLocation"));

        dto.setNoAI(true);
        dto.setActiveEvent("Easter");
        dto.setDormancyNetMultiplier(0.5);
        dto.setMapPlayerLocation(false);
        var after = Arrays.asList(dto.getCommand());
        assertTrue(after.contains("-NoAI"));
        assertTrue(after.contains("-ActiveEvent=Easter"));
        assertTrue(after.contains("-DormancyNetMultiplier=0.5"));
        assertTrue(after.get(1).contains("?MapPlayerLocation=false"));
    }

    @Test
    void ragnarokSectionRoundTrips(@TempDir Path dir) throws Exception {
        var service = new IniSerializerService();
        var file = dir.resolve("GameUserSettings.ini").toFile();
        Files.writeString(file.toPath(), "[Ragnarok]\nEnableVolcano=False\nVolcanoInterval=7\nCustomKey=1\n");

        var ini = new GameUserSettingsINI();
        service.readIniFile(ini, file);
        assertEquals(Boolean.FALSE, ini.getRagnarok().getEnableVolcano());
        assertEquals(7, ini.getRagnarok().getVolcanoInterval());
        assertNull(ini.getRagnarok().getUnicornSpawnInterval());

        ini.getRagnarok().setUnicornSpawnInterval(12);
        service.writeIniFile(ini, file);
        var text = Files.readString(file.toPath()).replace(" = ", "=");
        assertTrue(text.contains("UnicornSpawnInterval=12"));
        assertTrue(text.contains("EnableVolcano=false"));
        assertTrue(text.contains("CustomKey=1"));
        assertFalse(text.contains("VolcanoIntensity"));
    }
}
