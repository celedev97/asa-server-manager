package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game.ShooterGameMode;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import static dev.cele.asa_sm.ui.components.forms.SettingsForm.bool;
import static dev.cele.asa_sm.ui.components.forms.SettingsForm.num;

public class DinoSettingsAccordion extends AccordionPanel {

    private static final String[] STATS = {
            "Health", "Stamina", "Torpidity", "Oxygen", "Food", "Water",
            "Temperature", "Weight", "Damage", "Speed", "Fortitude", "Crafting"
    };

    //these DTO objects get replaced when the ini files are read, so they are always navigated from configDto
    private final Supplier<ServerSettings> s;
    private final Supplier<ShooterGameMode> g;

    public DinoSettingsAccordion(AsaServerConfigDto configDto) {
        super("Dino Settings", true);
        s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        g = () -> configDto.getGameINI().getShooterGameMode();

        var root = SettingsForm.stack();

        //region general
        var general = SettingsForm.grid(3);
        general.checkbox("Allow Unclaiming Dinos", () -> bool(g.get().getAllowUnclaimDinos(), true), v -> g.get().setAllowUnclaimDinos(v));
        general.checkbox("Disable Dino Taming", () -> g.get().getDisableDinoTaming(), v -> g.get().setDisableDinoTaming(v));
        general.checkbox("Disable Dino Riding", () -> g.get().getDisableDinoRiding(), v -> g.get().setDisableDinoRiding(v));
        general.checkbox("Force Can Ride Flyers", () -> s.get().getForceCanRideFliers(), v -> s.get().setForceCanRideFliers(v));
        general.checkbox("Allow Flying Stamina Recovery", () -> s.get().getAllowFlyingStaminaRecovery(), v -> s.get().setAllowFlyingStaminaRecovery(v));
        general.checkbox("Allow Raid Dino Feeding", () -> s.get().getAllowRaidDinoFeeding(), v -> s.get().setAllowRaidDinoFeeding(v));
        general.checkbox("Allow Speed Leveling", () -> g.get().getAllowSpeedLeveling(), v -> g.get().setAllowSpeedLeveling(v));
        general.checkbox("Allow Flyer Speed Leveling", () -> g.get().getAllowFlyerSpeedLeveling(), v -> {
            g.get().setAllowFlyerSpeedLeveling(v);
            configDto.setAllowFlyerSpeedLevelingFlag(v);
            //on ASA flyer speed leveling only works together with bAllowSpeedLeveling
            if (v) g.get().setAllowSpeedLeveling(true);
        });
        general.checkbox("Use Dino Level Up Animations", () -> bool(g.get().getUseDinoLevelUpAnimations(), true), v -> g.get().setUseDinoLevelUpAnimations(v));
        general.checkbox("No Wild Babies", configDto::getNoWildBabies, configDto::setNoWildBabies);
        general.checkbox("Force Allow Cave Flyers", configDto::getForceAllowCaveFlyers, configDto::setForceAllowCaveFlyers);
        general.checkbox("Use Tame Effectiveness Clamp", configDto::getUseTameEffectivenessClamp, configDto::setUseTameEffectivenessClamp);
        general.checkbox("Passive Defenses Damage Riderless Dinos", () -> g.get().getPassiveDefensesDamageRiderlessDinos(), v -> g.get().setPassiveDefensesDamageRiderlessDinos(v));
        general.checkbox("Flyer Platforms Allow Unaligned Dinos", () -> g.get().getFlyerPlatformAllowUnalignedDinoBasing(), v -> g.get().setFlyerPlatformAllowUnalignedDinoBasing(v));
        general.checkbox("Freeze Reaper Pregnancy", () -> s.get().getFreezeReaperPregnancy(), v -> s.get().setFreezeReaperPregnancy(v));
        root.embed(general);
        //endregion

        //region multipliers
        var multipliers = SettingsForm.labeledWithUnit();
        multiplier(multipliers, "Dino Count", 10, 1.0, () -> s.get().getDinoCountMultiplier(), v -> s.get().setDinoCountMultiplier(v));
        multiplier(multipliers, "Taming Speed", 100, 1.0, () -> s.get().getTamingSpeedMultiplier(), v -> s.get().setTamingSpeedMultiplier(v));
        multiplier(multipliers, "Wild Dino Damage", 10, 1.0, () -> s.get().getDinoDamageMultiplier(), v -> s.get().setDinoDamageMultiplier(v));
        multiplier(multipliers, "Wild Dino Resistance", 10, 1.0, () -> s.get().getDinoResistanceMultiplier(), v -> s.get().setDinoResistanceMultiplier(v));
        multiplier(multipliers, "Tamed Dino Damage", 10, 1.0, () -> s.get().getTamedDinoDamageMultiplier(), v -> s.get().setTamedDinoDamageMultiplier(v));
        multiplier(multipliers, "Tamed Dino Resistance", 10, 1.0, () -> s.get().getTamedDinoResistanceMultiplier(), v -> s.get().setTamedDinoResistanceMultiplier(v));
        multiplier(multipliers, "Food Drain", 10, 1.0, () -> s.get().getDinoCharacterFoodDrainMultiplier(), v -> s.get().setDinoCharacterFoodDrainMultiplier(v));
        multiplier(multipliers, "Stamina Drain", 10, 1.0, () -> s.get().getDinoCharacterStaminaDrainMultiplier(), v -> s.get().setDinoCharacterStaminaDrainMultiplier(v));
        multiplier(multipliers, "Health Recovery", 10, 1.0, () -> s.get().getDinoCharacterHealthRecoveryMultiplier(), v -> s.get().setDinoCharacterHealthRecoveryMultiplier(v));
        multiplier(multipliers, "Raid Dino Food Drain", 10, 1.0, () -> s.get().getRaidDinoCharacterFoodDrainMultiplier(), v -> s.get().setRaidDinoCharacterFoodDrainMultiplier(v));
        multiplier(multipliers, "Wild Dino Food Drain", 10, 1.0, () -> g.get().getWildDinoCharacterFoodDrainMultiplier(), v -> g.get().setWildDinoCharacterFoodDrainMultiplier(v));
        multiplier(multipliers, "Wild Dino Torpor Drain", 10, 1.0, () -> g.get().getWildDinoTorporDrainMultiplier(), v -> g.get().setWildDinoTorporDrainMultiplier(v));
        multiplier(multipliers, "Tamed Dino Food Drain", 10, 1.0, () -> g.get().getTamedDinoCharacterFoodDrainMultiplier(), v -> g.get().setTamedDinoCharacterFoodDrainMultiplier(v));
        multiplier(multipliers, "Tamed Dino Torpor Drain", 10, 1.0, () -> g.get().getTamedDinoTorporDrainMultiplier(), v -> g.get().setTamedDinoTorporDrainMultiplier(v));
        multiplier(multipliers, "Dino Harvesting Damage", 20, 3.2, () -> g.get().getDinoHarvestingDamageMultiplier(), v -> g.get().setDinoHarvestingDamageMultiplier(v));
        multiplier(multipliers, "Dino Turret Damage", 10, 1.0, () -> g.get().getDinoTurretDamageMultiplier(), v -> g.get().setDinoTurretDamageMultiplier(v));
        multiplier(multipliers, "Passive Tame Interval", 10, 1.0, () -> g.get().getPassiveTameIntervalMultiplier(), v -> g.get().setPassiveTameIntervalMultiplier(v));
        multiplier(multipliers, "Poop Interval", 10, 1.0, () -> g.get().getPoopIntervalMultiplier(), v -> g.get().setPoopIntervalMultiplier(v));
        multiplier(multipliers, "Hair Growth Speed", 10, 1.0, () -> g.get().getHairGrowthSpeedMultiplier(), v -> g.get().setHairGrowthSpeedMultiplier(v));
        root.section("Multipliers", multipliers);
        //endregion

        //region tame limits
        var limits = SettingsForm.labeledWithUnit();
        limits.slider("Max Tamed Dinos", "dinos", 0, 20000, 1,
                () -> num(s.get().getMaxTamedDinos(), 5000), v -> s.get().setMaxTamedDinos(v.intValue()));
        limits.slider("Max Personal Tamed Dinos", "dinos", 0, 1000, 1,
                () -> num(s.get().getMaxPersonalTamedDinos(), 0), v -> s.get().setMaxPersonalTamedDinos(v.intValue()));
        limits.slider("Personal Tamed Dinos Saddle Structure Cost", "", 0, 100, 1,
                () -> num(s.get().getPersonalTamedDinosSaddleStructureCost(), 0), v -> s.get().setPersonalTamedDinosSaddleStructureCost(v.intValue()));
        limits.checkbox("Use Tame Limit for Structures Only", () -> g.get().getUseTameLimitForStructuresOnly(),
                v -> g.get().setUseTameLimitForStructuresOnly(v), "span 3");
        limits.checkbox("Destroy Tames Over the Soft Tame Limit", () -> s.get().getDestroyTamesOverTheSoftTameLimit(),
                v -> s.get().setDestroyTamesOverTheSoftTameLimit(v), "span 3");
        limits.slider("Soft Tame Limit", "dinos", 0, 20000, 1,
                () -> num(s.get().getMaxTamedDinosSoftTameLimit(), 5000), v -> s.get().setMaxTamedDinosSoftTameLimit(v.intValue()));
        limits.slider("Soft Tame Limit Deletion Countdown", "hours", 0, 720, 1,
                () -> num(s.get().getMaxTamedDinosSoftTameLimitCountdownForDeletionDuration(), 604800) / 3600,
                v -> s.get().setMaxTamedDinosSoftTameLimitCountdownForDeletionDuration((int) Math.round(v * 3600)));
        root.section("Tame Limits", limits);
        //endregion

        //region breeding and imprinting
        var breeding = SettingsForm.labeledWithUnit();
        breeding.checkbox("Disable Dino Breeding", () -> g.get().getDisableDinoBreeding(), v -> g.get().setDisableDinoBreeding(v), "span 3");
        breeding.checkbox("Prevent Mate Boost", () -> s.get().getPreventMateBoost(), v -> s.get().setPreventMateBoost(v), "span 3");
        breeding.checkbox("Allow Anyone Baby Imprint Cuddle", () -> s.get().getAllowAnyoneBabyImprintCuddle(), v -> s.get().setAllowAnyoneBabyImprintCuddle(v), "span 3");
        breeding.checkbox("Disable Imprint Dino Buff", () -> s.get().getDisableImprintDinoBuff(), v -> s.get().setDisableImprintDinoBuff(v), "span 3");
        multiplier(breeding, "Mating Interval", 10, 1.0, () -> g.get().getMatingIntervalMultiplier(), v -> g.get().setMatingIntervalMultiplier(v));
        multiplier(breeding, "Mating Speed", 10, 1.0, () -> g.get().getMatingSpeedMultiplier(), v -> g.get().setMatingSpeedMultiplier(v));
        multiplier(breeding, "Egg Hatch Speed", 100, 1.0, () -> g.get().getEggHatchSpeedMultiplier(), v -> g.get().setEggHatchSpeedMultiplier(v));
        multiplier(breeding, "Lay Egg Interval", 10, 1.0, () -> g.get().getLayEggIntervalMultiplier(), v -> g.get().setLayEggIntervalMultiplier(v));
        multiplier(breeding, "Baby Mature Speed", 100, 1.0, () -> g.get().getBabyMatureSpeedMultiplier(), v -> g.get().setBabyMatureSpeedMultiplier(v));
        multiplier(breeding, "Baby Food Consumption Speed", 10, 1.0, () -> g.get().getBabyFoodConsumptionSpeedMultiplier(), v -> g.get().setBabyFoodConsumptionSpeedMultiplier(v));
        multiplier(breeding, "Baby Imprint Amount", 10, 1.0, () -> g.get().getBabyImprintAmountMultiplier(), v -> g.get().setBabyImprintAmountMultiplier(v));
        multiplier(breeding, "Baby Imprinting Stat Scale", 10, 1.0, () -> g.get().getBabyImprintingStatScaleMultiplier(), v -> g.get().setBabyImprintingStatScaleMultiplier(v));
        multiplier(breeding, "Baby Cuddle Interval", 10, 1.0, () -> g.get().getBabyCuddleIntervalMultiplier(), v -> g.get().setBabyCuddleIntervalMultiplier(v));
        multiplier(breeding, "Baby Cuddle Grace Period", 10, 1.0, () -> g.get().getBabyCuddleGracePeriodMultiplier(), v -> g.get().setBabyCuddleGracePeriodMultiplier(v));
        multiplier(breeding, "Baby Cuddle Lose Imprint Quality Speed", 10, 1.0, () -> g.get().getBabyCuddleLoseImprintQualitySpeedMultiplier(), v -> g.get().setBabyCuddleLoseImprintQualitySpeedMultiplier(v));
        breeding.slider("Imprint Limit", "%", 100, 200, 1,
                () -> num(configDto.getImprintLimit(), 100), v -> configDto.setImprintLimit(v.intValue()));
        root.section("Breeding and Imprinting", breeding);
        //endregion

        //region decay
        var decay = SettingsForm.labeledWithUnit();
        decay.checkbox("Disable PvE Dino Decay", () -> s.get().getDisableDinoDecayPvE(), v -> s.get().setDisableDinoDecayPvE(v), "span 3");
        decay.checkbox("Enable PvP Dino Decay", () -> s.get().getPvpDinoDecay(), v -> s.get().setPvpDinoDecay(v), "span 3");
        decay.checkbox("Auto Destroy Decayed Dinos", () -> s.get().getAutoDestroyDecayedDinos(), v -> s.get().setAutoDestroyDecayedDinos(v), "span 3");
        multiplier(decay, "PvE Dino Decay Period", 10, 1.0, () -> s.get().getPveDinoDecayPeriodMultiplier(), v -> s.get().setPveDinoDecayPeriodMultiplier(v));
        root.section("Dino Decay", decay);
        //endregion

        //region stats (Game.ini arrays, index table in ShooterGameMode)
        root.section("Wild Dino Stats Per Level", stats(this::wildStat, this::setWildStat));
        root.section("Tamed Dino Stats Per Level", stats(this::tamedStat, this::setTamedStat));
        root.section("Tamed Dino Stats Added Per Level", stats(this::tamedAddStat, this::setTamedAddStat));
        root.section("Tamed Dino Stats Affinity", stats(this::tamedAffinityStat, this::setTamedAffinityStat));
        root.section("Mutagen Level Boost (Wild)", mutagen(this::mutagenStat, this::setMutagenStat));
        root.section("Mutagen Level Boost (Bred)", mutagen(this::mutagenBredStat, this::setMutagenBredStat));
        //endregion

        setContent(root);
    }

    //region helpers
    private static void multiplier(SettingsForm form, String label, double max, double defaultValue,
                                   Supplier<Double> getter, Consumer<Double> setter) {
        form.slider(label, "x", 0, max, 0.01, () -> num(getter.get(), defaultValue), setter);
    }

    private SettingsForm stats(Function<Integer, Double> getter, BiConsumer<Integer, Double> setter) {
        var form = SettingsForm.columns(2);
        for (int i = 0; i < STATS.length; i++) {
            final int index = i;
            form.slider(STATS[i], 0, 10, 0.01, () -> num(getter.apply(index), 1.0), v -> setter.accept(index, v));
        }
        return form;
    }

    private SettingsForm mutagen(Function<Integer, Integer> getter, BiConsumer<Integer, Integer> setter) {
        var form = SettingsForm.columns(2);
        for (int i = 0; i < STATS.length; i++) {
            final int index = i;
            form.slider(STATS[i], 0, 100, 1, () -> num(getter.apply(index), 0), v -> setter.accept(index, v.intValue()));
        }
        return form;
    }
    //endregion

    //region stat accessors, by index (0 Health ... 11 Crafting Speed)
    private Double wildStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getPerLevelStatsMultiplierDinoWildHealth();
            case 1 -> x.getPerLevelStatsMultiplierDinoWildStamina();
            case 2 -> x.getPerLevelStatsMultiplierDinoWildTorpidity();
            case 3 -> x.getPerLevelStatsMultiplierDinoWildOxygen();
            case 4 -> x.getPerLevelStatsMultiplierDinoWildFood();
            case 5 -> x.getPerLevelStatsMultiplierDinoWildWater();
            case 6 -> x.getPerLevelStatsMultiplierDinoWildTemperature();
            case 7 -> x.getPerLevelStatsMultiplierDinoWildWeight();
            case 8 -> x.getPerLevelStatsMultiplierDinoWildMeleeDamage();
            case 9 -> x.getPerLevelStatsMultiplierDinoWildMovementSpeed();
            case 10 -> x.getPerLevelStatsMultiplierDinoWildFortitude();
            default -> x.getPerLevelStatsMultiplierDinoWildCraftingSpeed();
        };
    }

    private void setWildStat(int i, Double v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setPerLevelStatsMultiplierDinoWildHealth(v);
            case 1 -> x.setPerLevelStatsMultiplierDinoWildStamina(v);
            case 2 -> x.setPerLevelStatsMultiplierDinoWildTorpidity(v);
            case 3 -> x.setPerLevelStatsMultiplierDinoWildOxygen(v);
            case 4 -> x.setPerLevelStatsMultiplierDinoWildFood(v);
            case 5 -> x.setPerLevelStatsMultiplierDinoWildWater(v);
            case 6 -> x.setPerLevelStatsMultiplierDinoWildTemperature(v);
            case 7 -> x.setPerLevelStatsMultiplierDinoWildWeight(v);
            case 8 -> x.setPerLevelStatsMultiplierDinoWildMeleeDamage(v);
            case 9 -> x.setPerLevelStatsMultiplierDinoWildMovementSpeed(v);
            case 10 -> x.setPerLevelStatsMultiplierDinoWildFortitude(v);
            default -> x.setPerLevelStatsMultiplierDinoWildCraftingSpeed(v);
        }
    }

    private Double tamedStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getPerLevelStatsMultiplierDinoTamedHealth();
            case 1 -> x.getPerLevelStatsMultiplierDinoTamedStamina();
            case 2 -> x.getPerLevelStatsMultiplierDinoTamedTorpidity();
            case 3 -> x.getPerLevelStatsMultiplierDinoTamedOxygen();
            case 4 -> x.getPerLevelStatsMultiplierDinoTamedFood();
            case 5 -> x.getPerLevelStatsMultiplierDinoTamedWater();
            case 6 -> x.getPerLevelStatsMultiplierDinoTamedTemperature();
            case 7 -> x.getPerLevelStatsMultiplierDinoTamedWeight();
            case 8 -> x.getPerLevelStatsMultiplierDinoTamedMeleeDamage();
            case 9 -> x.getPerLevelStatsMultiplierDinoTamedMovementSpeed();
            case 10 -> x.getPerLevelStatsMultiplierDinoTamedFortitude();
            default -> x.getPerLevelStatsMultiplierDinoTamedCraftingSpeed();
        };
    }

    private void setTamedStat(int i, Double v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setPerLevelStatsMultiplierDinoTamedHealth(v);
            case 1 -> x.setPerLevelStatsMultiplierDinoTamedStamina(v);
            case 2 -> x.setPerLevelStatsMultiplierDinoTamedTorpidity(v);
            case 3 -> x.setPerLevelStatsMultiplierDinoTamedOxygen(v);
            case 4 -> x.setPerLevelStatsMultiplierDinoTamedFood(v);
            case 5 -> x.setPerLevelStatsMultiplierDinoTamedWater(v);
            case 6 -> x.setPerLevelStatsMultiplierDinoTamedTemperature(v);
            case 7 -> x.setPerLevelStatsMultiplierDinoTamedWeight(v);
            case 8 -> x.setPerLevelStatsMultiplierDinoTamedMeleeDamage(v);
            case 9 -> x.setPerLevelStatsMultiplierDinoTamedMovementSpeed(v);
            case 10 -> x.setPerLevelStatsMultiplierDinoTamedFortitude(v);
            default -> x.setPerLevelStatsMultiplierDinoTamedCraftingSpeed(v);
        }
    }

    private Double tamedAddStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getPerLevelStatsMultiplierDinoTamedAddHealth();
            case 1 -> x.getPerLevelStatsMultiplierDinoTamedAddStamina();
            case 2 -> x.getPerLevelStatsMultiplierDinoTamedAddTorpidity();
            case 3 -> x.getPerLevelStatsMultiplierDinoTamedAddOxygen();
            case 4 -> x.getPerLevelStatsMultiplierDinoTamedAddFood();
            case 5 -> x.getPerLevelStatsMultiplierDinoTamedAddWater();
            case 6 -> x.getPerLevelStatsMultiplierDinoTamedAddTemperature();
            case 7 -> x.getPerLevelStatsMultiplierDinoTamedAddWeight();
            case 8 -> x.getPerLevelStatsMultiplierDinoTamedAddMeleeDamage();
            case 9 -> x.getPerLevelStatsMultiplierDinoTamedAddMovementSpeed();
            case 10 -> x.getPerLevelStatsMultiplierDinoTamedAddFortitude();
            default -> x.getPerLevelStatsMultiplierDinoTamedAddCraftingSpeed();
        };
    }

    private void setTamedAddStat(int i, Double v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setPerLevelStatsMultiplierDinoTamedAddHealth(v);
            case 1 -> x.setPerLevelStatsMultiplierDinoTamedAddStamina(v);
            case 2 -> x.setPerLevelStatsMultiplierDinoTamedAddTorpidity(v);
            case 3 -> x.setPerLevelStatsMultiplierDinoTamedAddOxygen(v);
            case 4 -> x.setPerLevelStatsMultiplierDinoTamedAddFood(v);
            case 5 -> x.setPerLevelStatsMultiplierDinoTamedAddWater(v);
            case 6 -> x.setPerLevelStatsMultiplierDinoTamedAddTemperature(v);
            case 7 -> x.setPerLevelStatsMultiplierDinoTamedAddWeight(v);
            case 8 -> x.setPerLevelStatsMultiplierDinoTamedAddMeleeDamage(v);
            case 9 -> x.setPerLevelStatsMultiplierDinoTamedAddMovementSpeed(v);
            case 10 -> x.setPerLevelStatsMultiplierDinoTamedAddFortitude(v);
            default -> x.setPerLevelStatsMultiplierDinoTamedAddCraftingSpeed(v);
        }
    }

    private Double tamedAffinityStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getPerLevelStatsMultiplierDinoTamedAffinityHealth();
            case 1 -> x.getPerLevelStatsMultiplierDinoTamedAffinityStamina();
            case 2 -> x.getPerLevelStatsMultiplierDinoTamedAffinityTorpidity();
            case 3 -> x.getPerLevelStatsMultiplierDinoTamedAffinityOxygen();
            case 4 -> x.getPerLevelStatsMultiplierDinoTamedAffinityFood();
            case 5 -> x.getPerLevelStatsMultiplierDinoTamedAffinityWater();
            case 6 -> x.getPerLevelStatsMultiplierDinoTamedAffinityTemperature();
            case 7 -> x.getPerLevelStatsMultiplierDinoTamedAffinityWeight();
            case 8 -> x.getPerLevelStatsMultiplierDinoTamedAffinityMeleeDamage();
            case 9 -> x.getPerLevelStatsMultiplierDinoTamedAffinityMovementSpeed();
            case 10 -> x.getPerLevelStatsMultiplierDinoTamedAffinityFortitude();
            default -> x.getPerLevelStatsMultiplierDinoTamedAffinityCraftingSpeed();
        };
    }

    private void setTamedAffinityStat(int i, Double v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setPerLevelStatsMultiplierDinoTamedAffinityHealth(v);
            case 1 -> x.setPerLevelStatsMultiplierDinoTamedAffinityStamina(v);
            case 2 -> x.setPerLevelStatsMultiplierDinoTamedAffinityTorpidity(v);
            case 3 -> x.setPerLevelStatsMultiplierDinoTamedAffinityOxygen(v);
            case 4 -> x.setPerLevelStatsMultiplierDinoTamedAffinityFood(v);
            case 5 -> x.setPerLevelStatsMultiplierDinoTamedAffinityWater(v);
            case 6 -> x.setPerLevelStatsMultiplierDinoTamedAffinityTemperature(v);
            case 7 -> x.setPerLevelStatsMultiplierDinoTamedAffinityWeight(v);
            case 8 -> x.setPerLevelStatsMultiplierDinoTamedAffinityMeleeDamage(v);
            case 9 -> x.setPerLevelStatsMultiplierDinoTamedAffinityMovementSpeed(v);
            case 10 -> x.setPerLevelStatsMultiplierDinoTamedAffinityFortitude(v);
            default -> x.setPerLevelStatsMultiplierDinoTamedAffinityCraftingSpeed(v);
        }
    }

    private Integer mutagenStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getMutagenLevelBoostHealth();
            case 1 -> x.getMutagenLevelBoostStamina();
            case 2 -> x.getMutagenLevelBoostTorpidity();
            case 3 -> x.getMutagenLevelBoostOxygen();
            case 4 -> x.getMutagenLevelBoostFood();
            case 5 -> x.getMutagenLevelBoostWater();
            case 6 -> x.getMutagenLevelBoostTemperature();
            case 7 -> x.getMutagenLevelBoostWeight();
            case 8 -> x.getMutagenLevelBoostMeleeDamage();
            case 9 -> x.getMutagenLevelBoostMovementSpeed();
            case 10 -> x.getMutagenLevelBoostFortitude();
            default -> x.getMutagenLevelBoostCraftingSpeed();
        };
    }

    private void setMutagenStat(int i, Integer v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setMutagenLevelBoostHealth(v);
            case 1 -> x.setMutagenLevelBoostStamina(v);
            case 2 -> x.setMutagenLevelBoostTorpidity(v);
            case 3 -> x.setMutagenLevelBoostOxygen(v);
            case 4 -> x.setMutagenLevelBoostFood(v);
            case 5 -> x.setMutagenLevelBoostWater(v);
            case 6 -> x.setMutagenLevelBoostTemperature(v);
            case 7 -> x.setMutagenLevelBoostWeight(v);
            case 8 -> x.setMutagenLevelBoostMeleeDamage(v);
            case 9 -> x.setMutagenLevelBoostMovementSpeed(v);
            case 10 -> x.setMutagenLevelBoostFortitude(v);
            default -> x.setMutagenLevelBoostCraftingSpeed(v);
        }
    }

    private Integer mutagenBredStat(int i) {
        var x = g.get();
        return switch (i) {
            case 0 -> x.getMutagenLevelBoostBredHealth();
            case 1 -> x.getMutagenLevelBoostBredStamina();
            case 2 -> x.getMutagenLevelBoostBredTorpidity();
            case 3 -> x.getMutagenLevelBoostBredOxygen();
            case 4 -> x.getMutagenLevelBoostBredFood();
            case 5 -> x.getMutagenLevelBoostBredWater();
            case 6 -> x.getMutagenLevelBoostBredTemperature();
            case 7 -> x.getMutagenLevelBoostBredWeight();
            case 8 -> x.getMutagenLevelBoostBredMeleeDamage();
            case 9 -> x.getMutagenLevelBoostBredMovementSpeed();
            case 10 -> x.getMutagenLevelBoostBredFortitude();
            default -> x.getMutagenLevelBoostBredCraftingSpeed();
        };
    }

    private void setMutagenBredStat(int i, Integer v) {
        var x = g.get();
        switch (i) {
            case 0 -> x.setMutagenLevelBoostBredHealth(v);
            case 1 -> x.setMutagenLevelBoostBredStamina(v);
            case 2 -> x.setMutagenLevelBoostBredTorpidity(v);
            case 3 -> x.setMutagenLevelBoostBredOxygen(v);
            case 4 -> x.setMutagenLevelBoostBredFood(v);
            case 5 -> x.setMutagenLevelBoostBredWater(v);
            case 6 -> x.setMutagenLevelBoostBredTemperature(v);
            case 7 -> x.setMutagenLevelBoostBredWeight(v);
            case 8 -> x.setMutagenLevelBoostBredMeleeDamage(v);
            case 9 -> x.setMutagenLevelBoostBredMovementSpeed(v);
            case 10 -> x.setMutagenLevelBoostBredFortitude(v);
            default -> x.setMutagenLevelBoostBredCraftingSpeed(v);
        }
    }
    //endregion
}
