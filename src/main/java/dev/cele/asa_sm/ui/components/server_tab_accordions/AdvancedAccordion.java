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

import static dev.cele.asa_sm.ui.components.forms.SettingsForm.bool;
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

        //region wiki audit options (1.0)
        var g0 = SettingsForm.labeled();
        g0.optionalText("Active Event", "", configDto::getActiveEvent, configDto::setActiveEvent);
        root.section("Events", g0);
        var g1 = SettingsForm.labeled();
        g1.optionalText("Custom Notification URL (http)", "", configDto::getCustomNotificationUrl, configDto::setCustomNotificationUrl);
        g1.optionalText("Custom Admin Command Tracking URL (http)", "", configDto::getCustomAdminCommandTrackingUrl, configDto::setCustomAdminCommandTrackingUrl);
        g1.optionalText("Custom Metrics URL (http)", "", configDto::getCustomMetricsUrl, configDto::setCustomMetricsUrl);
        g1.optionalText("Structure Destruction Tag", "", configDto::getStructureDestructionTag, configDto::setStructureDestructionTag);
        root.section("Integrations", g1);
        var g2 = SettingsForm.labeled();
        g2.optionalText("Server IP (with Multihome)", "", configDto::getServerIp, configDto::setServerIp);
        g2.optionalNumber("Nitrado Query Port", true, "", configDto::getNitradoQueryPort, n -> configDto.setNitradoQueryPort(n == null ? null : n.intValue()));
        root.section("Networking", g2);
        var g3 = SettingsForm.labeled();
        g3.optionalNumber("Dormancy Net Multiplier", false, "", configDto::getDormancyNetMultiplier, n -> configDto.setDormancyNetMultiplier(n == null ? null : n.doubleValue()));
        root.section("Performance", g3);
        var g4 = SettingsForm.labeled();
        var g4Flags = SettingsForm.grid(2);
        g4Flags.checkbox("Disable Character Tracker", configDto::getDisableCharacterTracker, configDto::setDisableCharacterTracker);
        g4Flags.checkbox("Disable Dupe Log Deletes", configDto::getDisableDupeLogDeletes, configDto::setDisableDupeLogDeletes);
        g4Flags.checkbox("Force Dupe Log", configDto::getForceDupeLog, configDto::setForceDupeLog);
        g4Flags.checkbox("Ignore Duped Items", configDto::getIgnoreDupedItems, configDto::setIgnoreDupedItems);
        g4Flags.checkbox("Victory Core Dupe Check", configDto::getEnableVictoryCoreDupeCheck, configDto::setEnableVictoryCoreDupeCheck);
        g4Flags.checkbox("Enable SteelShield (Nitrado anti-DDoS)", configDto::getEnableSteelShield, configDto::setEnableSteelShield);
        g4Flags.checkbox("Pause on DDoS", configDto::getPauseOnDDoS, configDto::setPauseOnDDoS);
        g4Flags.checkbox("BattlEye Server Recheck", configDto::getBattlEyeServerRecheck, configDto::setBattlEyeServerRecheck);
        g4Flags.checkbox("Allow Chat Spam", configDto::getAllowChatSpam, configDto::setAllowChatSpam);
        g4Flags.checkbox("Official Only Versioning Code", configDto::getEnableOfficialOnlyVersioningCode, configDto::setEnableOfficialOnlyVersioningCode);
        g4.embed(g4Flags);
        root.section("Anti-cheat and logs", g4);
        var g5 = SettingsForm.labeled();
        var g5Flags = SettingsForm.grid(2);
        g5Flags.checkbox("No AI", configDto::getNoAI, configDto::setNoAI);
        g5Flags.checkbox("No Dinos Except Forced Spawn", configDto::getNoDinosExceptForcedSpawn, configDto::setNoDinosExceptForcedSpawn);
        g5Flags.checkbox("No Dinos Except Streaming Spawn", configDto::getNoDinosExceptStreamingSpawn, configDto::setNoDinosExceptStreamingSpawn);
        g5Flags.checkbox("No Dinos Except Manual Spawn", configDto::getNoDinosExceptManualSpawn, configDto::setNoDinosExceptManualSpawn);
        g5Flags.checkbox("No Dinos Except Water Spawn", configDto::getNoDinosExceptWaterSpawn, configDto::setNoDinosExceptWaterSpawn);
        g5Flags.checkbox("Unstasis Dino Obstruction Check", configDto::getUnstasisDinoObstructionCheck, configDto::setUnstasisDinoObstructionCheck);
        g5Flags.checkbox("Ignore Singleplayer Spawn Range Check", configDto::getForceIgnoreSingleplayerSpawnRangeCheck, configDto::setForceIgnoreSingleplayerSpawnRangeCheck);
        g5Flags.checkbox("No Fish Loot", configDto::getNoFishLoot, configDto::setNoFishLoot);
        g5Flags.checkbox("Clear Old Items", configDto::getClearOldItems, configDto::setClearOldItems);
        g5Flags.checkbox("No Biome Walls", configDto::getNoBiomeWalls, configDto::setNoBiomeWalls);
        g5.embed(g5Flags);
        root.section("Spawns", g5);
        var g6 = SettingsForm.labeled();
        var g6Flags = SettingsForm.grid(2);
        g6Flags.checkbox("PvE Allow Tribe War", configDto::getPveAllowTribeWar, configDto::setPveAllowTribeWar);
        g6Flags.checkbox("PvE Disallow Tribe War", configDto::getPveDisallowTribeWar, configDto::setPveDisallowTribeWar);
        g6Flags.checkbox("PvP Disable Penetrating Hits", configDto::getPvpDisablePenetratingHits, configDto::setPvpDisablePenetratingHits);
        g6Flags.checkbox("Valentine's Day Event", configDto::getVday, configDto::setVday);
        g6.embed(g6Flags);
        root.section("Gameplay", g6);
        var g7 = SettingsForm.labeled();
        var g7Flags = SettingsForm.grid(2);
        g7Flags.checkbox("No Perf Threads", configDto::getNoPerfThreads, configDto::setNoPerfThreads);
        g7Flags.checkbox("Force Use Perf Threads", configDto::getForceUsePerfThreads, configDto::setForceUsePerfThreads);
        g7Flags.checkbox("One Thread", configDto::getOneThread, configDto::setOneThread);
        g7Flags.checkbox("No RHI Thread", configDto::getNoRhiThread, configDto::setNoRhiThread);
        g7Flags.checkbox("Low Memory", configDto::getLowMemory, configDto::setLowMemory);
        g7Flags.checkbox("No Memory Bias", configDto::getNoMemoryBias, configDto::setNoMemoryBias);
        g7Flags.checkbox("No Dormancy Throttling", configDto::getNoDormancyThrottling, configDto::setNoDormancyThrottling);
        g7Flags.checkbox("Dedicated Server Hibernation", configDto::getDediHibernation, configDto::setDediHibernation);
        g7Flags.checkbox("Prevent Hibernation", configDto::getPreventHibernation, configDto::setPreventHibernation);
        g7Flags.checkbox("Force Disable Mesh Checking", configDto::getForceDisableMeshChecking, configDto::setForceDisableMeshChecking);
        g7Flags.checkbox("No Sound", configDto::getNoSound, configDto::setNoSound);
        g7Flags.checkbox("No Man Sky", configDto::getNoManSky, configDto::setNoManSky);
        g7Flags.checkbox("Vulkan", configDto::getVulkan, configDto::setVulkan);
        g7.embed(g7Flags);
        root.section("Threads and memory", g7);
        var g8 = SettingsForm.labeled();
        var g8Flags = SettingsForm.grid(2);
        g8Flags.checkbox("LAN Play", configDto::getLanPlay, configDto::setLanPlay);
        g8Flags.checkbox("Inline Save Load", configDto::getInlineSaveLoad, configDto::setInlineSaveLoad);
        g8Flags.checkbox("No Inline Save Load", configDto::getNoInlineSaveLoad, configDto::setNoInlineSaveLoad);
        g8Flags.checkbox("Old Save Format", configDto::getOldSaveFormat, configDto::setOldSaveFormat);
        g8Flags.checkbox("Use Cache", configDto::getUseCache, configDto::setUseCache);
        g8Flags.checkbox("Backup Transfer Player Datas", configDto::getBackupTransferPlayerDatas, configDto::setBackupTransferPlayerDatas);
        g8Flags.checkbox("Reloaded For Backup", configDto::getReloadedForBackup, configDto::setReloadedForBackup);
        g8Flags.checkbox("Prevent Total Conversion Save Dir", configDto::getPreventTotalConversionSaveDir, configDto::setPreventTotalConversionSaveDir);
        g8Flags.checkbox("Parse Server to JSON", configDto::getParseServerToJson, configDto::setParseServerToJson);
        g8.embed(g8Flags);
        root.section("Saves and compatibility", g8);
        var mapLoc = SettingsForm.labeled();
        mapLoc.combo("Show Player Location on Map", new String[]{"Default", "Yes", "No"},
                () -> configDto.getMapPlayerLocation() == null ? "Default" : configDto.getMapPlayerLocation() ? "Yes" : "No",
                v -> configDto.setMapPlayerLocation("Default".equals(v) ? null : "Yes".equals(v)));
        root.section("Map", mapLoc);

        var extra = SettingsForm.labeledWithUnit();
        var extraFlags = SettingsForm.grid(2);
        extraFlags.checkbox("Allow Cryofridge on Saddle", () -> bool(s.get().getAllowCryoFridgeOnSaddle(), false), v -> s.get().setAllowCryoFridgeOnSaddle(v));
        extraFlags.checkbox("Use Character Tracker", () -> bool(s.get().getUseCharacterTracker(), false), v -> s.get().setUseCharacterTracker(v));
        extraFlags.checkbox("Clamp Item Stats", () -> bool(s.get().getClampItemStats(), false), v -> s.get().setClampItemStats(v));
        extra.embed(extraFlags);
        extra.optionalNumber("Auto Restart Interval (seconds)", false, "off", () -> s.get().getAutoRestartIntervalSeconds(), n -> s.get().setAutoRestartIntervalSeconds(n == null ? null : n.doubleValue()));
        extra.optionalNumber("Listen Server Tether Distance Multiplier", false, "1.0", () -> s.get().getListenServerTetherDistanceMultiplier(), n -> s.get().setListenServerTetherDistanceMultiplier(n == null ? null : n.doubleValue()));
        extra.optionalNumber("Max Tribute Characters", true, "10", () -> s.get().getMaxTributeCharacters(), n -> s.get().setMaxTributeCharacters(n == null ? 10 : n.intValue()));
        extra.optionalNumber("Max XP Override (Tames)", true, "", () -> g.get().getOverrideMaxExperiencePointsDino(), n -> g.get().setOverrideMaxExperiencePointsDino(n == null ? null : n.intValue()));
        extra.optionalNumber("Max XP Override (Players)", true, "", () -> g.get().getOverrideMaxExperiencePointsPlayer(), n -> g.get().setOverrideMaxExperiencePointsPlayer(n == null ? null : n.intValue()));
        root.section("More Options", extra);

        var legacy = SettingsForm.labeledWithUnit();
        legacy.note("Deprecated options, they may no longer work. Empty = not written.");
        var legacyFlags = SettingsForm.grid(2);
        legacyFlags.checkbox("Allow Deprecated Structures", () -> bool(s.get().getAllowDeprecatedStructures(), false), v -> s.get().setAllowDeprecatedStructures(v));
        legacyFlags.checkbox("Allow Flyer Carry PvE (bAllowFlyerCarryPVE)", () -> bool(s.get().getLegacyAllowFlyerCarryPVE(), false), v -> s.get().setLegacyAllowFlyerCarryPVE(v));
        legacyFlags.checkbox("Disable Structure Decay PvE (bDisableStructureDecayPvE)", () -> bool(s.get().getLegacyDisableStructureDecayPvE(), false), v -> s.get().setLegacyDisableStructureDecayPvE(v));
        legacyFlags.checkbox("Force Flyer Explosives", () -> bool(s.get().getForceFlyerExplosives(), false), v -> s.get().setForceFlyerExplosives(v));
        legacy.embed(legacyFlags);
        legacy.optionalNumber("Max Structures In Range", true, "1300", () -> s.get().getMaxStructuresInRange(), n -> s.get().setMaxStructuresInRange(n == null ? null : n.intValue()));
        legacy.optionalNumber("New Max Structures In Range", true, "6000", () -> s.get().getNewMaxStructuresInRange(), n -> s.get().setNewMaxStructuresInRange(n == null ? null : n.intValue()));
        legacy.optionalNumber("PvE Structure Decay Destruction Period", true, "0", () -> s.get().getPvEStructureDecayDestructionPeriod(), n -> s.get().setPvEStructureDecayDestructionPeriod(n == null ? null : n.intValue()));
        root.section("Deprecated", legacy);
        //endregion

        //region list options, stored in Game.ini as repeated keys
        var lists = SettingsForm.labeled();
        lists.note("One value per line, each line is written as Key=<line> in Game.ini.");
        for (var key : LIST_KEYS) {
            lists.textArea(key, 4, () -> String.join("\n", listValues(g.get().getExtraIniMap(), key)),
                    text -> g.get().setExtraIniMap(withListValues(g.get().getExtraIniMap(), key, text)));
        }
        root.section("List Options", lists);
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
        form_gameIni(custom, g);
        iniLines(custom, "GameUserSettings.ini", () -> s.get().getExtraIniMap(), map -> s.get().setExtraIniMap(map));
        root.section("Custom INI Lines", custom);
        //endregion

        setContent(root);
    }

    /** Game.ini keys that are edited in the List Options section, hidden from the free text area. */
    static final List<String> LIST_KEYS = List.of(
            "ConfigOverrideItemCraftingCosts", "ConfigOverrideItemMaxQuantity", "ConfigOverrideSupplyCrateItems",
            "ConfigAddNPCSpawnEntriesContainer", "ConfigSubtractNPCSpawnEntriesContainer", "ConfigOverrideNPCSpawnEntriesContainer",
            "DinoSpawnWeightMultipliers", "NPCReplacements",
            "DinoClassDamageMultipliers", "DinoClassResistanceMultipliers",
            "TamedDinoClassDamageMultipliers", "TamedDinoClassResistanceMultipliers",
            "TamedDinoClassSpeedMultipliers", "TamedDinoClassStaminaMultipliers",
            "OverrideEngramEntries", "OverrideNamedEngramEntries", "EngramEntryAutoUnlocks", "ExcludeItemIndices",
            "HarvestResourceItemAmountClassMultipliers", "LevelExperienceRampOverrides", "OverridePlayerLevelEngramPoints",
            "PreventBreedingForClassNames", "PreventDinoTameClassNames", "PreventTransferForClassNames",
            "ValgueroMemorialEntries", "CheatTeleportLocations");

    static List<String> listValues(Map<String, List<String>> map, String key) {
        if (map == null) return List.of();
        var values = map.get(key);
        return values == null ? List.of() : values;
    }

    static Map<String, List<String>> withListValues(Map<String, List<String>> map, String key, String text) {
        var copy = new LinkedHashMap<String, List<String>>(map == null ? Map.of() : map);
        var values = new ArrayList<String>();
        if (text != null) for (var line : text.split("\\R")) if (!line.isBlank()) values.add(line.strip());
        if (values.isEmpty()) copy.remove(key); else copy.put(key, values);
        return copy;
    }

    private static void form_gameIni(SettingsForm form, Supplier<ShooterGameMode> g) {
        form.textArea("Game.ini", 8,
                () -> toLines(withoutListKeys(g.get().getExtraIniMap())),
                text -> {
                    var map = fromLines(text);
                    var old = g.get().getExtraIniMap();
                    if (old != null) LIST_KEYS.forEach(key -> { if (old.containsKey(key)) map.put(key, old.get(key)); });
                    g.get().setExtraIniMap(map);
                });
    }

    private static Map<String, List<String>> withoutListKeys(Map<String, List<String>> map) {
        if (map == null) return null;
        var copy = new LinkedHashMap<>(map);
        LIST_KEYS.forEach(copy::remove);
        return copy;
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
