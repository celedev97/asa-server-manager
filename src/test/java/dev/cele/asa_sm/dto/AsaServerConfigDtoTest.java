package dev.cele.asa_sm.dto;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AsaServerConfigDtoTest {

    private static List<String> command(AsaServerConfigDto dto) {
        return List.of(dto.getCommand());
    }

    @Test
    void defaultsAddNoOptionalFlags() {
        var cmd = command(new AsaServerConfigDto());
        assertTrue(cmd.contains("-port=7777"));
        assertFalse(cmd.stream().anyMatch(it -> it.startsWith("-imprintlimit")));
        assertFalse(cmd.stream().anyMatch(it -> it.startsWith("-GBUsageToForceRestart")));
        assertFalse(cmd.stream().anyMatch(it -> it.startsWith("-MinimumTimeBetweenInventoryRetrieval")));
        assertFalse(cmd.stream().anyMatch(it -> it.startsWith("-passivemods")));
        assertFalse(cmd.contains("-MULTIHOME"));
    }

    @Test
    void questionMarkOptionsComeBeforeTheAdminPassword() {
        var dto = new AsaServerConfigDto();
        dto.setServerAdminPassword("secret");
        dto.setMultiHomeIp("10.0.0.2");
        dto.setAltSaveDirectoryName("Island1");
        dto.setEventColorsChanceOverride(0.5);
        dto.setNewYearEvent(true);
        dto.setNewYear1UTC("1767225600");

        var cmd = command(dto);
        var mainArg = cmd.get(1);
        assertTrue(mainArg.contains("?MultiHome=10.0.0.2"));
        assertTrue(mainArg.contains("?AltSaveDirectoryName=Island1"));
        assertTrue(mainArg.contains("?EventColorsChanceOverride=0.5"));
        assertTrue(mainArg.contains("?NewYear1UTC=1767225600"));
        assertTrue(mainArg.endsWith("?ServerAdminPassword=secret"));
        assertTrue(cmd.contains("-MULTIHOME"));
        assertTrue(cmd.contains("-NewYearEvent"));
    }

    @Test
    void newFlagsAreWritten() {
        var dto = new AsaServerConfigDto();
        dto.setPassiveModIds("123,456");
        dto.setTotalConversionMod("789");
        dto.setImprintLimit(101);
        dto.setGbUsageToForceRestart(0);
        dto.setNoWildBabies(true);
        dto.setUseStore(true);

        var cmd = command(dto);
        assertTrue(cmd.contains("-passivemods=123,456"));
        assertTrue(cmd.contains("-TotalConversionMod=789"));
        assertTrue(cmd.contains("-imprintlimit=101"));
        assertTrue(cmd.contains("-GBUsageToForceRestart=0"));
        assertTrue(cmd.contains("-NoWildBabies"));
        assertTrue(cmd.contains("-usestore"));
    }
}
