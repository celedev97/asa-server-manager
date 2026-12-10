package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game.ShooterGameMode;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class PlayerSettingsAccordion extends AccordionPanel {

    public PlayerSettingsAccordion(AsaServerConfigDto configDto) {
        super("Player Settings", true);

        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        Supplier<ShooterGameMode> g = () -> configDto.getGameINI().getShooterGameMode();

        var form = SettingsForm.labeled();

        //GameUserSettings.ini [ServerSettings]
        form.checkbox("Enable Flyer-Carry", () -> s.get().getAllowFlyerCarryPvE(), v -> s.get().setAllowFlyerCarryPvE(v), "span");

        multiplier(form, "XP Multiplier", 100, () -> s.get().getXPMultiplier(), v -> s.get().setXPMultiplier(v));
        multiplier(form, "Damage", 10, () -> s.get().getPlayerDamageMultiplier(), v -> s.get().setPlayerDamageMultiplier(v));
        multiplier(form, "Resistance", 10, () -> s.get().getPlayerResistanceMultiplier(), v -> s.get().setPlayerResistanceMultiplier(v));
        multiplier(form, "Water Drain", 10, () -> s.get().getPlayerCharacterWaterDrainMultiplier(), v -> s.get().setPlayerCharacterWaterDrainMultiplier(v));
        multiplier(form, "Food Drain", 10, () -> s.get().getPlayerCharacterFoodDrainMultiplier(), v -> s.get().setPlayerCharacterFoodDrainMultiplier(v));
        multiplier(form, "Stamina Drain", 10, () -> s.get().getPlayerCharacterStaminaDrainMultiplier(), v -> s.get().setPlayerCharacterStaminaDrainMultiplier(v));
        multiplier(form, "Health Recovery", 10, () -> s.get().getPlayerCharacterHealthRecoveryMultiplier(), v -> s.get().setPlayerCharacterHealthRecoveryMultiplier(v));

        //Game.ini [/Script/ShooterGame.ShooterGameMode]
        multiplier(form, "Harvesting Damage", 10, () -> g.get().getPlayerHarvestingDamageMultiplier(), v -> g.get().setPlayerHarvestingDamageMultiplier(v));
        multiplier(form, "Crafting Skill Bonus Multiplier", 10, () -> g.get().getCraftingSkillBonusMultiplier(), v -> g.get().setCraftingSkillBonusMultiplier(v));
        multiplier(form, "Max Fall Speed Multiplier", 10, () -> g.get().getMaxFallSpeedMultiplier(), v -> g.get().setMaxFallSpeedMultiplier(v));

        //PlayerBaseStatMultipliers[0-11]
        var base = stats();
        multiplier(base, "Health", 10, () -> g.get().getPlayerBaseStatMultipliersHealth(), v -> g.get().setPlayerBaseStatMultipliersHealth(v));
        multiplier(base, "Temperature", 10, () -> g.get().getPlayerBaseStatMultipliersTemperature(), v -> g.get().setPlayerBaseStatMultipliersTemperature(v));
        multiplier(base, "Stamina", 10, () -> g.get().getPlayerBaseStatMultipliersStamina(), v -> g.get().setPlayerBaseStatMultipliersStamina(v));
        multiplier(base, "Weight", 10, () -> g.get().getPlayerBaseStatMultipliersWeight(), v -> g.get().setPlayerBaseStatMultipliersWeight(v));
        multiplier(base, "Torpidity", 10, () -> g.get().getPlayerBaseStatMultipliersTorpidity(), v -> g.get().setPlayerBaseStatMultipliersTorpidity(v));
        multiplier(base, "Damage", 10, () -> g.get().getPlayerBaseStatMultipliersMeleeDamage(), v -> g.get().setPlayerBaseStatMultipliersMeleeDamage(v));
        multiplier(base, "Oxygen", 10, () -> g.get().getPlayerBaseStatMultipliersOxygen(), v -> g.get().setPlayerBaseStatMultipliersOxygen(v));
        multiplier(base, "Speed", 10, () -> g.get().getPlayerBaseStatMultipliersMovementSpeed(), v -> g.get().setPlayerBaseStatMultipliersMovementSpeed(v));
        multiplier(base, "Food", 10, () -> g.get().getPlayerBaseStatMultipliersFood(), v -> g.get().setPlayerBaseStatMultipliersFood(v));
        multiplier(base, "Fortitude", 10, () -> g.get().getPlayerBaseStatMultipliersFortitude(), v -> g.get().setPlayerBaseStatMultipliersFortitude(v));
        multiplier(base, "Water", 10, () -> g.get().getPlayerBaseStatMultipliersWater(), v -> g.get().setPlayerBaseStatMultipliersWater(v));
        multiplier(base, "Crafting", 10, () -> g.get().getPlayerBaseStatMultipliersCraftingSpeed(), v -> g.get().setPlayerBaseStatMultipliersCraftingSpeed(v));
        form.section("Base Stats", base);

        //PerLevelStatsMultiplier_Player[0-11]
        var perLevel = stats();
        multiplier(perLevel, "Health", 10, () -> g.get().getPerLevelStatsMultiplierPlayerHealth(), v -> g.get().setPerLevelStatsMultiplierPlayerHealth(v));
        multiplier(perLevel, "Temperature", 10, () -> g.get().getPerLevelStatsMultiplierPlayerTemperature(), v -> g.get().setPerLevelStatsMultiplierPlayerTemperature(v));
        multiplier(perLevel, "Stamina", 10, () -> g.get().getPerLevelStatsMultiplierPlayerStamina(), v -> g.get().setPerLevelStatsMultiplierPlayerStamina(v));
        multiplier(perLevel, "Weight", 10, () -> g.get().getPerLevelStatsMultiplierPlayerWeight(), v -> g.get().setPerLevelStatsMultiplierPlayerWeight(v));
        multiplier(perLevel, "Torpidity", 10, () -> g.get().getPerLevelStatsMultiplierPlayerTorpidity(), v -> g.get().setPerLevelStatsMultiplierPlayerTorpidity(v));
        multiplier(perLevel, "Damage", 10, () -> g.get().getPerLevelStatsMultiplierPlayerMeleeDamage(), v -> g.get().setPerLevelStatsMultiplierPlayerMeleeDamage(v));
        multiplier(perLevel, "Oxygen", 10, () -> g.get().getPerLevelStatsMultiplierPlayerOxygen(), v -> g.get().setPerLevelStatsMultiplierPlayerOxygen(v));
        multiplier(perLevel, "Speed", 10, () -> g.get().getPerLevelStatsMultiplierPlayerMovementSpeed(), v -> g.get().setPerLevelStatsMultiplierPlayerMovementSpeed(v));
        multiplier(perLevel, "Food", 10, () -> g.get().getPerLevelStatsMultiplierPlayerFood(), v -> g.get().setPerLevelStatsMultiplierPlayerFood(v));
        multiplier(perLevel, "Fortitude", 10, () -> g.get().getPerLevelStatsMultiplierPlayerFortitude(), v -> g.get().setPerLevelStatsMultiplierPlayerFortitude(v));
        multiplier(perLevel, "Water", 10, () -> g.get().getPerLevelStatsMultiplierPlayerWater(), v -> g.get().setPerLevelStatsMultiplierPlayerWater(v));
        multiplier(perLevel, "Crafting", 10, () -> g.get().getPerLevelStatsMultiplierPlayerCraftingSpeed(), v -> g.get().setPerLevelStatsMultiplierPlayerCraftingSpeed(v));
        form.section("Stats Per Level", perLevel);

        setContent(form);
    }

    /** two columns of "label | slider", filled row by row */
    private static SettingsForm stats() {
        return new SettingsForm("wrap 4, fillx, insets 0", "[left][grow,fill][left][grow,fill]");
    }

    /** a 0..max slider (1.0 if the value is missing) bound to a Double */
    private static void multiplier(SettingsForm form, String label, double max,
                                   Supplier<Double> getter, Consumer<Double> setter) {
        form.slider(label, 0, max, 0.01, () -> getter.get() == null ? 1.0 : getter.get(), setter);
    }
}
