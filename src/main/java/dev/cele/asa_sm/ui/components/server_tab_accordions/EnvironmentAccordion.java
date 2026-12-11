package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game.ShooterGameMode;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.function.Consumer;
import java.util.function.Supplier;

import static dev.cele.asa_sm.ui.components.forms.SettingsForm.bool;
import static dev.cele.asa_sm.ui.components.forms.SettingsForm.num;

public class EnvironmentAccordion extends AccordionPanel {

    public EnvironmentAccordion(AsaServerConfigDto configDto) {
        super("Environment", true);
        //these DTO objects get replaced when the ini files are read, so they are always navigated from configDto
        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        Supplier<ShooterGameMode> g = () -> configDto.getGameINI().getShooterGameMode();

        var root = SettingsForm.stack();

        //region time and weather
        var time = SettingsForm.labeledWithUnit();
        multiplier(time, "Day Cycle Speed", 10, 1.0, () -> s.get().getDayCycleSpeedScale(), v -> s.get().setDayCycleSpeedScale(v));
        multiplier(time, "Day Time Speed", 10, 1.0, () -> s.get().getDayTimeSpeedScale(), v -> s.get().setDayTimeSpeedScale(v));
        multiplier(time, "Night Time Speed", 10, 1.0, () -> s.get().getNightTimeSpeedScale(), v -> s.get().setNightTimeSpeedScale(v));
        multiplier(time, "Base Temperature", 10, 1.0, () -> g.get().getBaseTemperatureMultiplier(), v -> g.get().setBaseTemperatureMultiplier(v));
        time.checkbox("Disable Weather Fog", () -> s.get().getDisableWeatherFog(), v -> s.get().setDisableWeatherFog(v), "span 3");
        root.section("Time and Weather", time);
        //endregion

        //region harvesting and resources
        var harvest = SettingsForm.labeledWithUnit();
        multiplier(harvest, "Harvest Amount", 100, 1.0, () -> s.get().getHarvestAmountMultiplier(), v -> s.get().setHarvestAmountMultiplier(v));
        multiplier(harvest, "Harvest Health", 100, 1.0, () -> s.get().getHarvestHealthMultiplier(), v -> s.get().setHarvestHealthMultiplier(v));
        multiplier(harvest, "Resources Respawn Period", 10, 1.0, () -> s.get().getResourcesRespawnPeriodMultiplier(), v -> s.get().setResourcesRespawnPeriodMultiplier(v));
        multiplier(harvest, "Resource No Replenish Radius (Players)", 10, 1.0, () -> g.get().getResourceNoReplenishRadiusPlayers(), v -> g.get().setResourceNoReplenishRadiusPlayers(v));
        multiplier(harvest, "Resource No Replenish Radius (Structures)", 10, 1.0, () -> g.get().getResourceNoReplenishRadiusStructures(), v -> g.get().setResourceNoReplenishRadiusStructures(v));
        multiplier(harvest, "Item Stack Size", 100, 1.0, () -> s.get().getItemStackSizeMultiplier(), v -> s.get().setItemStackSizeMultiplier(v));
        harvest.checkbox("Clamp Resource Harvest Damage", () -> s.get().getClampResourceHarvestDamage(), v -> s.get().setClampResourceHarvestDamage(v), "span 3");
        harvest.checkbox("Use Optimized Harvesting Health", () -> s.get().getUseOptimizedHarvestingHealth(), v -> s.get().setUseOptimizedHarvestingHealth(v), "span 3");
        root.section("Harvesting and Resources", harvest);
        //endregion

        //region crops, spoiling and decomposition
        var spoiling = SettingsForm.labeledWithUnit();
        multiplier(spoiling, "Crop Growth Speed", 100, 1.0, () -> g.get().getCropGrowthSpeedMultiplier(), v -> g.get().setCropGrowthSpeedMultiplier(v));
        multiplier(spoiling, "Crop Decay Speed", 10, 1.0, () -> g.get().getCropDecaySpeedMultiplier(), v -> g.get().setCropDecaySpeedMultiplier(v));
        multiplier(spoiling, "Spoiling Time", 100, 1.0, () -> g.get().getGlobalSpoilingTimeMultiplier(), v -> g.get().setGlobalSpoilingTimeMultiplier(v));
        multiplier(spoiling, "Item Decomposition Time", 100, 1.0, () -> g.get().getGlobalItemDecompositionTimeMultiplier(), v -> g.get().setGlobalItemDecompositionTimeMultiplier(v));
        multiplier(spoiling, "Corpse Decomposition Time", 100, 1.0, () -> g.get().getGlobalCorpseDecompositionTimeMultiplier(), v -> g.get().setGlobalCorpseDecompositionTimeMultiplier(v));
        spoiling.checkbox("Clamp Item Spoiling Times", () -> s.get().getClampItemSpoilingTimes(), v -> s.get().setClampItemSpoilingTimes(v), "span 3");
        root.section("Crops, Spoiling and Decomposition", spoiling);
        //endregion

        //region XP
        var xp = SettingsForm.labeledWithUnit();
        multiplier(xp, "Generic XP", 100, 1.0, () -> g.get().getGenericXPMultiplier(), v -> g.get().setGenericXPMultiplier(v));
        multiplier(xp, "Crafting XP", 100, 1.0, () -> g.get().getCraftXPMultiplier(), v -> g.get().setCraftXPMultiplier(v));
        multiplier(xp, "Harvesting XP", 100, 1.0, () -> g.get().getHarvestXPMultiplier(), v -> g.get().setHarvestXPMultiplier(v));
        multiplier(xp, "Kill XP", 100, 1.0, () -> g.get().getKillXPMultiplier(), v -> g.get().setKillXPMultiplier(v));
        multiplier(xp, "Special XP", 100, 1.0, () -> g.get().getSpecialXPMultiplier(), v -> g.get().setSpecialXPMultiplier(v));
        root.section("Experience", xp);
        //endregion

        //region engrams
        var engrams = SettingsForm.grid(2);
        engrams.checkbox("Auto Unlock All Engrams", () -> g.get().getAutoUnlockAllEngrams(), v -> g.get().setAutoUnlockAllEngrams(v));
        engrams.checkbox("Only Allow Specified Engrams", () -> g.get().getOnlyAllowSpecifiedEngrams(), v -> g.get().setOnlyAllowSpecifiedEngrams(v));
        engrams.note("Engram lists (OverrideNamedEngramEntries, EngramEntryAutoUnlocks...) are in the List Options section of the Advanced accordion.");
        root.section("Engrams", engrams);
        //endregion

        //region photo mode
        var photo = SettingsForm.labeledWithUnit();
        photo.checkbox("Disable Photo Mode", () -> g.get().getDisablePhotoMode(), v -> g.get().setDisablePhotoMode(v), "span 3");
        photo.slider("Photo Mode Range Limit", "units", 0, 100000, 1,
                () -> num(g.get().getPhotoModeRangeLimit(), 3000), v -> g.get().setPhotoModeRangeLimit(v));
        root.section("Photo Mode", photo);
        //endregion

        //region maps
        var maps = SettingsForm.labeledWithUnit();
        maps.checkbox("Use Fjordur Traversal Buff", () -> s.get().getUseFjordurTraversalBuff(), v -> s.get().setUseFjordurTraversalBuff(v), "span 3");
        maps.checkbox("Use Astraeos Traversal Buff", () -> bool(s.get().getUseAstraeosTraversalBuff(), true), v -> s.get().setUseAstraeosTraversalBuff(v), "span 3");
        maps.checkbox("Force Gacha Unhappy in Caves", () -> bool(s.get().getForceGachaUnhappyInCaves(), true), v -> s.get().setForceGachaUnhappyInCaves(v), "span 3");
        maps.checkbox("Allow Tek Suit Powers in Genesis", () -> s.get().getAllowTekSuitPowersInGenesis(), v -> s.get().setAllowTekSuitPowersInGenesis(v), "span 3");
        maps.slider("Armadoggo Death Cooldown", "seconds", 0, 86400, 1,
                () -> num(s.get().getArmadoggoDeathCooldown(), 3600), v -> s.get().setArmadoggoDeathCooldown(v.intValue()));
        maps.slider("Young Ice Fox Death Cooldown", "seconds", 0, 86400, 1,
                () -> num(s.get().getYoungIceFoxDeathCooldown(), 3600), v -> s.get().setYoungIceFoxDeathCooldown(v.intValue()));
        maps.optionalText("King Kaiju Spawn Time", "19:00:00 (UTC)", () -> s.get().getWorldBossKingKaijuSpawnTime(), v -> s.get().setWorldBossKingKaijuSpawnTime(v));
        maps.add(new javax.swing.JLabel("UTC"));
        root.section("Map Specific", maps);
        //endregion

        //region Genesis
        var genesis = SettingsForm.labeledWithUnit();
        var genesisFlags = SettingsForm.grid(2);
        genesisFlags.checkbox("Disable Hexagon Store", () -> g.get().getDisableHexagonStore(), v -> g.get().setDisableHexagonStore(v));
        genesisFlags.checkbox("Hexagon Store Allow Only Engram Trade", () -> g.get().getHexStoreAllowOnlyEngramTradeOption(), v -> g.get().setHexStoreAllowOnlyEngramTradeOption(v));
        genesisFlags.checkbox("Disable Default Map Item Sets", () -> g.get().getDisableDefaultMapItemSets(), v -> g.get().setDisableDefaultMapItemSets(v));
        genesisFlags.checkbox("Disable Genesis Missions", () -> g.get().getDisableGenesisMissions(), v -> g.get().setDisableGenesisMissions(v));
        genesisFlags.checkbox("Disable World Buffs", () -> g.get().getDisableWorldBuffs(), v -> g.get().setDisableWorldBuffs(v));
        genesisFlags.checkbox("Enable World Buff Scaling", () -> g.get().getEnableWorldBuffScaling(), v -> g.get().setEnableWorldBuffScaling(v));
        genesisFlags.checkbox("Use Structure Prevention Volumes", () -> g.get().getGenesisUseStructuresPreventionVolumes(), v -> g.get().setGenesisUseStructuresPreventionVolumes(v));
        genesis.embed(genesisFlags);
        multiplier(genesis, "World Buff Scaling Efficacy", 10, 1.0, () -> g.get().getWorldBuffScalingEfficacy(), v -> g.get().setWorldBuffScalingEfficacy(v));
        multiplier(genesis, "Mutagen Spawn Delay", 10, 1.0, () -> g.get().getAdjustableMutagenSpawnDelayMultiplier(), v -> g.get().setAdjustableMutagenSpawnDelayMultiplier(v));
        multiplier(genesis, "Hexagon Reward", 10, 1.0, () -> g.get().getBaseHexagonRewardMultiplier(), v -> g.get().setBaseHexagonRewardMultiplier(v));
        multiplier(genesis, "Hexagon Cost", 10, 1.0, () -> g.get().getHexagonCostMultiplier(), v -> g.get().setHexagonCostMultiplier(v));
        genesis.slider("Max Hexagons per Character", "", 0, 2000000000, 1,
                () -> num(s.get().getMaxHexagonsPerCharacter(), 2000000000), v -> s.get().setMaxHexagonsPerCharacter(v.intValue()));
        root.section("Genesis", genesis);
        //endregion

        //region Ragnarok
        Supplier<dev.cele.asa_sm.dto.ini.game_user_settings.Ragnarok> r = () -> configDto.getGameUserSettingsINI().getRagnarok();
        var ragnarok = SettingsForm.labeled();
        var ragnarokFlags = SettingsForm.grid(2);
        ragnarokFlags.checkbox("Enable Volcano", () -> bool(r.get().getEnableVolcano(), true), v -> r.get().setEnableVolcano(v));
        ragnarokFlags.checkbox("Allow Multiple Tamed Unicorns", () -> bool(r.get().getAllowMultipleTamedUnicorns(), false), v -> r.get().setAllowMultipleTamedUnicorns(v));
        ragnarok.embed(ragnarokFlags);
        ragnarok.optionalNumber("Unicorn Spawn Interval (hours)", true, "24", () -> r.get().getUnicornSpawnInterval(), v -> r.get().setUnicornSpawnInterval(v == null ? null : v.intValue()));
        ragnarok.optionalNumber("Volcano Intensity (lower = stronger)", false, "1.0", () -> r.get().getVolcanoIntensity(), v -> r.get().setVolcanoIntensity(v == null ? null : v.doubleValue()));
        ragnarok.optionalNumber("Volcano Interval (seconds, 0 = random)", true, "0", () -> r.get().getVolcanoInterval(), v -> r.get().setVolcanoInterval(v == null ? null : v.intValue()));
        root.section("Ragnarok", ragnarok);
        //endregion

        setContent(root);
    }

    private static void multiplier(SettingsForm form, String label, double max, double defaultValue,
                                   Supplier<Double> getter, Consumer<Double> setter) {
        form.slider(label, "x", 0, max, 0.01, () -> num(getter.get(), defaultValue), setter);
    }
}
