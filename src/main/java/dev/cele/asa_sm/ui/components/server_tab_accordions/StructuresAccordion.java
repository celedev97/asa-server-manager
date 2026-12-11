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

public class StructuresAccordion extends AccordionPanel {

    public StructuresAccordion(AsaServerConfigDto configDto) {
        super("Structures", true);
        //these DTO objects get replaced when the ini files are read, so they are always navigated from configDto
        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        Supplier<ShooterGameMode> g = () -> configDto.getGameINI().getShooterGameMode();

        var root = SettingsForm.stack();

        //region general
        var general = SettingsForm.grid(2);
        general.checkbox("Always Allow Structure Pickup", () -> s.get().getAlwaysAllowStructurePickup(), v -> s.get().setAlwaysAllowStructurePickup(v));
        general.checkbox("Force All Structure Locking", () -> s.get().getForceAllStructureLocking(), v -> s.get().setForceAllStructureLocking(v));
        general.checkbox("Allow Integrated S+ Structures", () -> s.get().getAllowIntegratedSPlusStructures(), v -> s.get().setAllowIntegratedSPlusStructures(v));
        general.checkbox("Allow Multiple Attached C4", () -> s.get().getAllowMultipleAttachedC4(), v -> s.get().setAllowMultipleAttachedC4(v));
        general.checkbox("Destroy Unconnected Water Pipes", () -> s.get().getDestroyUnconnectedWaterPipes(), v -> s.get().setDestroyUnconnectedWaterPipes(v));
        general.checkbox("Allow Structures at Supply Drops (PvE)", () -> s.get().getPveAllowStructuresAtSupplyDrops(), v -> s.get().setPveAllowStructuresAtSupplyDrops(v));
        general.checkbox("Override Structure Platform Prevention", () -> s.get().getOverrideStructurePlatformPrevention(), v -> s.get().setOverrideStructurePlatformPrevention(v));
        general.checkbox("Ignore Max Structures In Range Type Flag", () -> s.get().getIgnoreLimitMaxStructuresInRangeTypeFlag(), v -> s.get().setIgnoreLimitMaxStructuresInRangeTypeFlag(v));
        general.checkbox("Disable Structure Placement Collision", () -> g.get().getDisableStructurePlacementCollision(), v -> g.get().setDisableStructurePlacementCollision(v));
        general.checkbox("Ignore Structure Prevention Volumes", () -> g.get().getIgnoreStructuresPreventionVolumes(), v -> g.get().setIgnoreStructuresPreventionVolumes(v));
        general.checkbox("Disable Wireless Crafting", () -> g.get().getDisableWirelessCrafting(), v -> g.get().setDisableWirelessCrafting(v));
        general.checkbox("Disable Wireless Crafting (Dinos)", () -> g.get().getDisableWirelessCraftingForDinos(), v -> g.get().setDisableWirelessCraftingForDinos(v));
        general.checkbox("Disable Wireless Crafting (Players)", () -> g.get().getDisableWirelessCraftingForPlayers(), v -> g.get().setDisableWirelessCraftingForPlayers(v));
        general.checkbox("Disable Wireless Crafting (Structures)", () -> g.get().getDisableWirelessCraftingForStructures(), v -> g.get().setDisableWirelessCraftingForStructures(v));
        general.checkbox("Ignore PvP Mounted Weaponry Restrictions", () -> s.get().getIgnorePVPMountedWeaponryRestrictions(), v -> s.get().setIgnorePVPMountedWeaponryRestrictions(v));
        root.embed(general);

        var values = SettingsForm.labeledWithUnit();
        multiplier(values, "Structure Damage", 10, 1.0, () -> s.get().getStructureDamageMultiplier(), v -> s.get().setStructureDamageMultiplier(v));
        multiplier(values, "Structure Resistance", 10, 1.0, () -> s.get().getStructureResistanceMultiplier(), v -> s.get().setStructureResistanceMultiplier(v));
        multiplier(values, "PvP Zone Structure Damage", 20, 6.0, () -> g.get().getPvpZoneStructureDamageMultiplier(), v -> g.get().setPvpZoneStructureDamageMultiplier(v));
        multiplier(values, "Tribe Tower Bonus", 10, 2.0, () -> g.get().getTribeTowerBonusMultiplier(), v -> g.get().setTribeTowerBonusMultiplier(v));
        multiplier(values, "Structure Prevent Resource Radius", 10, 1.0, () -> s.get().getStructurePreventResourceRadiusMultiplier(), v -> s.get().setStructurePreventResourceRadiusMultiplier(v));
        multiplier(values, "Per Platform Max Structures", 10, 1.0, () -> s.get().getPerPlatformMaxStructuresMultiplier(), v -> s.get().setPerPlatformMaxStructuresMultiplier(v));
        values.slider("Max Structures in Range", "structures", 0, 100000, 1,
                () -> num(s.get().getTheMaxStructuresInRange(), 10500), v -> s.get().setTheMaxStructuresInRange(v.intValue()));
        values.slider("Max Platform Saddle Structures", "structures", 0, 1000, 1,
                () -> num(s.get().getMaxPlatformSaddleStructureLimit(), 75), v -> s.get().setMaxPlatformSaddleStructureLimit(v.intValue()));
        values.slider("Structure Pickup Hold Duration", "seconds", 0, 10, 0.1,
                () -> num(s.get().getStructurePickupHoldDuration(), 0.5), v -> s.get().setStructurePickupHoldDuration(v));
        values.slider("Structure Pickup Time After Placement", "seconds", 0, 3600, 1,
                () -> num(s.get().getStructurePickupTimeAfterPlacement(), 30), v -> s.get().setStructurePickupTimeAfterPlacement(v));
        values.slider("Structure Damage Repair Cooldown", "seconds", 0, 3600, 1,
                () -> num(g.get().getStructureDamageRepairCooldown(), 180), v -> g.get().setStructureDamageRepairCooldown(v.intValue()));
        values.slider("Wireless Crafting Range", "units", 0, 100000, 1,
                () -> num(g.get().getWirelessCraftingRangeOverride(), 3000), v -> g.get().setWirelessCraftingRangeOverride(v));
        values.slider("Max Train Cars", "cars", 0, 100, 1,
                () -> num(s.get().getMaxTrainCars(), 8), v -> s.get().setMaxTrainCars(v.intValue()));
        root.embed(values);
        //endregion

        //region decay
        var decay = SettingsForm.labeledWithUnit();
        var decayFlags = SettingsForm.grid(2);
        decayFlags.checkbox("Disable PvE Structure Decay", () -> s.get().getDisableStructureDecayPvE(), v -> s.get().setDisableStructureDecayPvE(v));
        decayFlags.checkbox("Enable PvP Structure Decay", () -> s.get().getPvpStructureDecay(), v -> s.get().setPvpStructureDecay(v));
        decayFlags.checkbox("Fast Decay Unsnapped Core Structures", () -> s.get().getFastDecayUnsnappedCoreStructures(), v -> s.get().setFastDecayUnsnappedCoreStructures(v));
        decayFlags.checkbox("Only Decay Unsnapped Core Structures", () -> s.get().getOnlyDecayUnsnappedCoreStructures(), v -> s.get().setOnlyDecayUnsnappedCoreStructures(v));
        decayFlags.checkbox("Only Auto Destroy Core Structures", () -> s.get().getOnlyAutoDestroyCoreStructures(), v -> s.get().setOnlyAutoDestroyCoreStructures(v));
        decayFlags.checkbox("Disable Burrow Decay Timers", () -> s.get().getDisableBurrowDecayTimers(), v -> s.get().setDisableBurrowDecayTimers(v));
        decay.embed(decayFlags);
        multiplier(decay, "PvE Structure Decay Period", 10, 1.0, () -> s.get().getPveStructureDecayPeriodMultiplier(), v -> s.get().setPveStructureDecayPeriodMultiplier(v));
        //a value > 0 also adds -AutoDestroyStructures to the command line
        multiplier(decay, "Auto Destroy Old Structures (0 = off)", 10, 0.0, () -> s.get().getAutoDestroyOldStructuresMultiplier(), v -> s.get().setAutoDestroyOldStructuresMultiplier(v));
        decay.slider("Fast Decay Interval", "seconds", 0, 604800, 1,
                () -> num(g.get().getFastDecayInterval(), 43200), v -> g.get().setFastDecayInterval(v.intValue()));
        root.section("Structure Decay", decay);
        //endregion

        //region turrets and generators
        var turrets = SettingsForm.labeledWithUnit();
        turrets.checkbox("Limit Turrets in Range", () -> bool(g.get().getLimitTurretsInRange(), true), v -> g.get().setLimitTurretsInRange(v), "span 3");
        turrets.checkbox("Hard Limit Turrets in Range", () -> g.get().getHardLimitTurretsInRange(), v -> g.get().setHardLimitTurretsInRange(v), "span 3");
        turrets.slider("Max Turrets", "turrets", 0, 1000, 1,
                () -> num(g.get().getLimitTurretsNum(), 100), v -> g.get().setLimitTurretsNum(v.intValue()));
        turrets.slider("Turrets Range", "units", 0, 100000, 1,
                () -> num(g.get().getLimitTurretsRange(), 10000), v -> g.get().setLimitTurretsRange(v));
        turrets.slider("Max Generators", "generators", 0, 100, 1,
                () -> num(g.get().getLimitGeneratorsNum(), 3), v -> g.get().setLimitGeneratorsNum(v.intValue()));
        turrets.slider("Generators Range", "units", 0, 100000, 1,
                () -> num(g.get().getLimitGeneratorsRange(), 15000), v -> g.get().setLimitGeneratorsRange(v));
        root.section("Turrets and Generators", turrets);
        //endregion

        //region Tek Bunker
        var bunker = SettingsForm.labeledWithUnit();
        var bunkerFlags = SettingsForm.grid(2);
        bunkerFlags.checkbox("Limit Bunkers per Tribe", () -> bool(s.get().getLimitBunkersPerTribe(), true), v -> s.get().setLimitBunkersPerTribe(v));
        bunkerFlags.checkbox("Allow Bunkers in Prevention Zones", () -> s.get().getAllowBunkersInPreventionZones(), v -> s.get().setAllowBunkersInPreventionZones(v));
        bunkerFlags.checkbox("Allow Riding Dinos Inside Bunkers", () -> bool(s.get().getAllowRidingDinosInsideBunkers(), true), v -> s.get().setAllowRidingDinosInsideBunkers(v));
        bunkerFlags.checkbox("Allow Dino AI Inside Bunkers", () -> bool(s.get().getAllowDinoAIInsideBunkers(), true), v -> s.get().setAllowDinoAIInsideBunkers(v));
        bunkerFlags.checkbox("Allow Bunker Modules Above Ground", () -> s.get().getAllowBunkerModulesAboveGround(), v -> s.get().setAllowBunkerModulesAboveGround(v));
        bunkerFlags.checkbox("Allow Bunker Modules in Prevention Zones", () -> s.get().getAllowBunkerModulesInPreventionZones(), v -> s.get().setAllowBunkerModulesInPreventionZones(v));
        bunker.embed(bunkerFlags);
        bunker.slider("Bunkers per Tribe", "bunkers", 0, 100, 1,
                () -> num(s.get().getLimitBunkersPerTribeNum(), 3), v -> s.get().setLimitBunkersPerTribeNum(v.intValue()));
        bunker.slider("Min Distance Between Bunkers", "units", 0, 100000, 1,
                () -> num(s.get().getMinDistanceBetweenBunkers(), 3000), v -> s.get().setMinDistanceBetweenBunkers(v));
        bunker.slider("Enemy Access HP Threshold", "x", 0, 1, 0.01,
                () -> num(s.get().getEnemyAccessBunkerHPThreshold(), 0.25), v -> s.get().setEnemyAccessBunkerHPThreshold(v));
        bunker.slider("Damage Under HP Threshold", "x", 0, 1, 0.01,
                () -> num(s.get().getBunkerUnderHPThresholdDmgMultiplier(), 0.05), v -> s.get().setBunkerUnderHPThresholdDmgMultiplier(v));
        root.section("Tek Bunker", bunker);
        //endregion

        //region CryoHospital and Bloodforge
        var cryoHospital = SettingsForm.labeledWithUnit();
        cryoHospital.slider("Hours to Regen HP", "hours", 0, 48, 0.1,
                () -> num(s.get().getCryoHospitalHoursToRegenHP(), 1), v -> s.get().setCryoHospitalHoursToRegenHP(v));
        cryoHospital.slider("Hours to Regen Food", "hours", 0, 168, 0.1,
                () -> num(s.get().getCryoHospitalHoursToRegenFood(), 24), v -> s.get().setCryoHospitalHoursToRegenFood(v));
        cryoHospital.slider("Hours to Drain Torpor", "hours", 0, 48, 0.1,
                () -> num(s.get().getCryoHospitalHoursToDrainTorpor(), 1), v -> s.get().setCryoHospitalHoursToDrainTorpor(v));
        multiplier(cryoHospital, "Mating Cooldown Reduction", 10, 2.0, () -> s.get().getCryoHospitalMatingCooldownReduction(), v -> s.get().setCryoHospitalMatingCooldownReduction(v));
        root.section("CryoHospital", cryoHospital);

        var bloodforge = SettingsForm.labeledWithUnit();
        multiplier(bloodforge, "Reinforce Extra Durability", 10, 0.3, () -> s.get().getBloodforgeReinforceExtraDurability(), v -> s.get().setBloodforgeReinforceExtraDurability(v));
        multiplier(bloodforge, "Reinforce Resource Cost", 10, 3.0, () -> s.get().getBloodforgeReinforceResourceCostMultiplier(), v -> s.get().setBloodforgeReinforceResourceCostMultiplier(v));
        multiplier(bloodforge, "Reinforce Speed", 10, 0.1, () -> s.get().getBloodforgeReinforceSpeedMultiplier(), v -> s.get().setBloodforgeReinforceSpeedMultiplier(v));
        root.section("Bloodforge", bloodforge);
        //endregion

        //region outposts (game defaults are not documented: empty = not written)
        var outposts = SettingsForm.labeled();
        outposts.optionalNumber("Max Active Outposts", true, "game default", () -> s.get().getMaxActiveOutposts(),
                v -> s.get().setMaxActiveOutposts(v == null ? null : v.intValue()));
        outposts.optionalNumber("Max Active Resource Caches", true, "game default", () -> s.get().getMaxActiveResourceCaches(),
                v -> s.get().setMaxActiveResourceCaches(v == null ? null : v.intValue()));
        outposts.optionalNumber("Max Active City Outposts", true, "game default", () -> s.get().getMaxActiveCityOutposts(),
                v -> s.get().setMaxActiveCityOutposts(v == null ? null : v.intValue()));
        outposts.optionalNumber("Outpost Sigil Reward Multiplier", false, "1.0", () -> s.get().getOutpostSigilRewardMultiplier(),
                v -> s.get().setOutpostSigilRewardMultiplier(v == null ? null : v.doubleValue()));
        root.section("Outposts", outposts);
        //endregion

        setContent(root);
    }

    private static void multiplier(SettingsForm form, String label, double max, double defaultValue,
                                   Supplier<Double> getter, Consumer<Double> setter) {
        form.slider(label, "x", 0, max, 0.01, () -> num(getter.get(), defaultValue), setter);
    }
}
