package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game.ShooterGameMode;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static dev.cele.asa_sm.ui.components.forms.SettingsForm.num;

public class AdvancedAccordion extends AccordionPanel {

    public AdvancedAccordion(AsaServerConfigDto configDto) {
        super("Advanced", true);
        //these DTO objects get replaced when the ini files are read, so they are always navigated from configDto
        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        Supplier<ShooterGameMode> g = () -> configDto.getGameINI().getShooterGameMode();

        var root = SettingsForm.stack();

        //region command line
        var mods = SettingsForm.labeled();
        mods.optionalText("Passive Mod IDs", "id1,id2 (data loaded, functionality disabled)", configDto::getPassiveModIds, configDto::setPassiveModIds);
        mods.optionalText("Total Conversion Mod ID", "CurseForge project id", configDto::getTotalConversionMod, configDto::setTotalConversionMod);
        root.section("Mods", mods);

        var network = SettingsForm.labeled();
        network.optionalText("Multihome IP", "bind the server to this IP", configDto::getMultiHomeIp, configDto::setMultiHomeIp);
        network.optionalNumber("Max Connections per IP", true, "unlimited", configDto::getMaxConnectionsPerIP,
                v -> configDto.setMaxConnectionsPerIP(v == null ? null : v.intValue()));
        var networkFlags = SettingsForm.grid(3);
        networkFlags.checkbox("Use Vivox (voice on Steam only servers)", configDto::getUseVivox, configDto::setUseVivox);
        networkFlags.checkbox("Exclusive Join (whitelist)", configDto::getExclusiveJoin, configDto::setExclusiveJoin);
        networkFlags.checkbox("Allow Ansel", configDto::getServerAllowAnsel, configDto::setServerAllowAnsel);
        networkFlags.checkbox("Web Alarm", configDto::getWebAlarm, configDto::setWebAlarm);
        networkFlags.checkbox("Server Net Speed Check", configDto::getUseServerNetSpeedCheck, configDto::setUseServerNetSpeedCheck);
        network.embed(networkFlags);
        root.section("Networking", network);

        var performance = SettingsForm.labeledWithUnit();
        performance.slider("Force Restart Above Memory Usage (0 = off)", "GB", 0, 256, 1,
                () -> num(configDto.getGbUsageToForceRestart(), 35), v -> configDto.setGbUsageToForceRestart(v.intValue()));
        performance.slider("Anti Speed Hack Bias", "x", 0, 10, 0.01,
                () -> num(configDto.getSpeedHackBias(), 1.0), configDto::setSpeedHackBias);
        var performanceFlags = SettingsForm.grid(2);
        performanceFlags.checkbox("Always Tick Dedicated Skeletal Meshes", configDto::getAlwaysTickDedicatedSkeletalMeshes, configDto::setAlwaysTickDedicatedSkeletalMeshes);
        performanceFlags.checkbox("Disable Dino Net Range Scaling", configDto::getDisableDinoNetRangeScaling, configDto::setDisableDinoNetRangeScaling);
        performance.embed(performanceFlags);
        root.section("Performance", performance);

        var saves = SettingsForm.labeledWithUnit();
        var saveFlags = SettingsForm.grid(3);
        saveFlags.checkbox("New Save Format", configDto::getNewSaveFormat, configDto::setNewSaveFormat);
        saveFlags.checkbox("Use Store", configDto::getUseStore, configDto::setUseStore);
        saveFlags.checkbox("Convert to Store", configDto::getConvertToStore, configDto::setConvertToStore);
        saves.embed(saveFlags);
        saves.slider("Min Time Between Inventory Retrieval", "seconds", 0, 86400, 1,
                () -> num(configDto.getMinimumTimeBetweenInventoryRetrieval(), 3600), v -> configDto.setMinimumTimeBetweenInventoryRetrieval(v.intValue()));
        root.section("Saves", saves);

        var events = SettingsForm.labeled();
        var eventFlags = SettingsForm.grid(3);
        eventFlags.checkbox("Use Event Colors", configDto::getServerUseEventColors, configDto::setServerUseEventColors);
        eventFlags.checkbox("Easter Colors", configDto::getEasterColors, configDto::setEasterColors);
        eventFlags.checkbox("New Year Event", configDto::getNewYearEvent, configDto::setNewYearEvent);
        eventFlags.checkbox("Disable Custom Cosmetics", configDto::getDisableCustomCosmetics, configDto::setDisableCustomCosmetics);
        eventFlags.checkbox("Validate Custom Cosmetics", configDto::getDoCustomCosmeticValidation, configDto::setDoCustomCosmeticValidation);
        events.embed(eventFlags);
        events.optionalNumber("Event Colors Chance Override", false, "0.0 - 1.0", configDto::getEventColorsChanceOverride,
                v -> configDto.setEventColorsChanceOverride(v == null ? null : v.doubleValue()));
        events.optionalText("New Year 1 (UTC)", "unix timestamp", configDto::getNewYear1UTC, configDto::setNewYear1UTC);
        events.optionalText("New Year 2 (UTC)", "unix timestamp", configDto::getNewYear2UTC, configDto::setNewYear2UTC);
        events.optionalText("Cosmetic Whitelist URL", "CosmeticWhitelistOverride", () -> s.get().getCosmeticWhitelistOverride(), v -> s.get().setCosmeticWhitelistOverride(v));
        root.section("Events and Cosmetics", events);
        //endregion

        //region misc GameUserSettings.ini options
        var misc = SettingsForm.labeledWithUnit();
        var miscFlags = SettingsForm.grid(2);
        miscFlags.checkbox("Disable Cryopod Enemy Check", () -> s.get().getDisableCryopodEnemyCheck(), v -> s.get().setDisableCryopodEnemyCheck(v));
        miscFlags.checkbox("Disable Cryopod Fridge Requirement", () -> s.get().getDisableCryopodFridgeRequirement(), v -> s.get().setDisableCryopodFridgeRequirement(v));
        miscFlags.checkbox("Allow Tribe Merging", () -> s.get().getTribeMergeAllowed(), v -> s.get().setTribeMergeAllowed(v));
        miscFlags.checkbox("Prevent Out of Tribe Pin Code Use", () -> s.get().getPreventOutOfTribePinCodeUse(), v -> s.get().setPreventOutOfTribePinCodeUse(v));
        miscFlags.checkbox("Enable Mesh Biting Protection", () -> s.get().getEnableMeshBitingProtection(), v -> s.get().setEnableMeshBitingProtection(v));
        miscFlags.checkbox("Server Mesh Checking", () -> s.get().getServerEnableMeshChecking(), v -> s.get().setServerEnableMeshChecking(v));
        miscFlags.checkbox("Use Exclusive List", () -> s.get().getUseExclusiveList(), v -> s.get().setUseExclusiveList(v));
        miscFlags.checkbox("Don't Restore Backup", () -> s.get().getDontRestoreBackup(), v -> s.get().setDontRestoreBackup(v));
        miscFlags.checkbox("Log Chat Messages", () -> s.get().getLogChatMessages(), v -> s.get().setLogChatMessages(v));
        misc.embed(miscFlags);
        misc.slider("Tribe Merge Cooldown", "seconds", 0, 604800, 1,
                () -> num(s.get().getTribeMergeCooldown(), 0), v -> s.get().setTribeMergeCooldown(v));
        misc.slider("Max Tribe Logs", "entries", 0, 10000, 1,
                () -> num(g.get().getMaxTribeLogs(), 400), v -> g.get().setMaxTribeLogs(v.intValue()));
        misc.slider("Chat Log Max Age", "days", 0, 365, 1,
                () -> num(s.get().getChatLogMaxAgeInDays(), 5), v -> s.get().setChatLogMaxAgeInDays(v.intValue()));
        misc.slider("Chat Log File Split Interval", "seconds", 0, 604800, 1,
                () -> num(s.get().getChatLogFileSplitIntervalSeconds(), 86400), v -> s.get().setChatLogFileSplitIntervalSeconds(v.intValue()));
        misc.slider("Chat Log Flush Interval", "seconds", 0, 604800, 1,
                () -> num(s.get().getChatLogFlushIntervalSeconds(), 86400), v -> s.get().setChatLogFlushIntervalSeconds(v.intValue()));
        misc.slider("AFK Kick Player Count", "%", 0, 1, 0.01,
                () -> num(s.get().getEnableAFKKickPlayerCountPercent(), 0), v -> s.get().setEnableAFKKickPlayerCountPercent(v));
        misc.slider("Max Structures in Small Radius", "", 0, 10000, 1,
                () -> num(s.get().getMaxStructuresInSmallRadius(), 0), v -> s.get().setMaxStructuresInSmallRadius(v.intValue()));
        misc.slider("Small Radius", "units", 0, 100000, 1,
                () -> num(s.get().getRadiusStructuresInSmallRadius(), 0), v -> s.get().setRadiusStructuresInSmallRadius(v));
        misc.slider("Max Structures to Process", "", 0, 100000, 1,
                () -> num(s.get().getMaxStructuresToProcess(), 0), v -> s.get().setMaxStructuresToProcess(v.intValue()));
        misc.slider("Implant Suicide Cooldown", "seconds", 0, 86400, 1,
                () -> num(s.get().getImplantSuicideCD(), 28800), v -> s.get().setImplantSuicideCD(v.intValue()));
        misc.slider("Max Cosmo Weapon Ammo (-1 = default)", "", -1, 1000, 1,
                () -> num(s.get().getMaxCosmoWeaponAmmo(), -1), v -> s.get().setMaxCosmoWeaponAmmo(v.intValue()));
        misc.slider("Cosmo Weapon Ammo Reload Amount", "", 0, 100, 1,
                () -> num(s.get().getCosmoWeaponAmmoReloadAmount(), 1), v -> s.get().setCosmoWeaponAmmoReloadAmount(v.intValue()));
        misc.slider("Update Allowed Cheaters Interval", "seconds", 0, 86400, 1,
                () -> num(s.get().getUpdateAllowedCheatersInterval(), 600), v -> s.get().setUpdateAllowedCheatersInterval(v));
        root.section("Misc", misc);

        var urls = SettingsForm.labeled();
        urls.optionalText("Admin List URL", "AdminListURL", () -> s.get().getAdminListURL(), v -> s.get().setAdminListURL(v));
        urls.optionalText("Allowed Cheaters URL", "AllowedCheatersURL", () -> s.get().getAllowedCheatersURL(), v -> s.get().setAllowedCheatersURL(v));
        root.section("URLs", urls);
        //endregion

        //region custom ini lines, for the list style options (ConfigOverrideItemCraftingCosts, NPCReplacements...)
        var custom = SettingsForm.labeled();
        custom.note("One Key=Value per line, a key can be repeated. Don't repeat keys already handled by the options above.");
        iniLines(custom, "Game.ini", () -> g.get().getExtraIniMap(), map -> g.get().setExtraIniMap(map));
        iniLines(custom, "GameUserSettings.ini", () -> s.get().getExtraIniMap(), map -> s.get().setExtraIniMap(map));
        root.section("Custom INI Lines", custom);
        //endregion

        setContent(root);
    }

    private static void iniLines(SettingsForm form, String label,
                                 Supplier<Map<String, List<String>>> getter, Consumer<Map<String, List<String>>> setter) {
        form.textArea(label, 8, () -> toLines(getter.get()), text -> setter.accept(fromLines(text)));
    }

    static String toLines(Map<String, List<String>> map) {
        if (map == null) return "";
        var builder = new StringBuilder();
        map.forEach((key, values) -> {
            if (values == null) return;
            values.forEach(value -> builder.append(key).append('=').append(value).append('\n'));
        });
        return builder.toString();
    }

    static Map<String, List<String>> fromLines(String text) {
        var map = new LinkedHashMap<String, List<String>>();
        if (text == null) return map;
        for (var line : text.split("\\R")) {
            var separator = line.indexOf('=');
            if (separator <= 0) continue;
            var key = line.substring(0, separator).trim();
            if (key.isEmpty()) continue;
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(line.substring(separator + 1));
        }
        return map;
    }
}
