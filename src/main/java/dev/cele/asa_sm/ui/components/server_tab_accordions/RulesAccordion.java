package dev.cele.asa_sm.ui.components.server_tab_accordions;

import com.intellij.uiDesigner.core.GridConstraints;
import com.intellij.uiDesigner.core.GridLayoutManager;
import com.intellij.uiDesigner.core.Spacer;
import dev.cele.asa_sm.config.SpringApplicationContext;
import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.ui.components.AccordionTopBar;
import dev.cele.asa_sm.ui.components.forms.SliderWithText;
import dev.cele.asa_sm.ui.components.forms.TimeField;
import dev.cele.asa_sm.ui.listeners.SimpleDocumentListener;
import org.springframework.core.env.Environment;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Arrays;
import java.util.function.Consumer;

public class RulesAccordion {
    private JCheckBox enableHardcoreModeCheckBox;
    private JCheckBox enablePvPCheckBox;
    private JCheckBox enableCreativeModeCheckBox;
    public JPanel contentPane;
    private JCheckBox disablePvEFriendlyFireCheckBox;
    private JCheckBox disablePvPFriendlyFireCheckBox;
    private JCheckBox preventBuildingInResourceCheckBox;
    private JCheckBox enableSignlePlayerSettingsCheckBox;
    private JCheckBox enablePvPCaveBuildingCheckBox;
    private JCheckBox disableCustomTributeFoldersCheckBox;
    private JCheckBox disablePvPRailgunCheckBox;
    private JCheckBox enablePveCryoSicknessCheckBox;
    private JCheckBox disableSupllyCratesCheckBox;
    private JCheckBox allowCratesSpawnOnCheckBox;
    private JCheckBox randomSupplyCratesPointsCheckBox;
    private JCheckBox useCorpseLocatorCheckBox;
    private JCheckBox preventSpawnAnimationsCheckBox;
    private JCheckBox allowUnlimitedRespecsCheckBox;
    private JCheckBox allowPlatformSaddleMultiCheckBox;
    private JCheckBox enableDifficultyOverrideCheckBox;
    private JCheckBox enablePvECaveBuildingCheckBox;
    private JCheckBox enableTributeDownloadsCheckBox;
    private JCheckBox noSurvivorDownloadsCheckBox;
    private JCheckBox noItemDownloadsCheckBox;
    private JCheckBox noDinoDownloadsCheckBox;
    private JCheckBox allowForeignsDinoDownloadsCheckBox;
    private JCheckBox noSurvivorUploadsCheckBox;
    private JCheckBox noItemUploadsCheckBox;
    private JCheckBox noDinoUploadsCheckBox;
    private JCheckBox noTransferFromFilteringCheckBox;
    private JCheckBox increasePvPRespawnIntervalCheckBox;
    private JCheckBox preventOfflinePvPCheckBox;
    private JCheckBox enablePvEScheduleCheckBox;
    private JCheckBox useServerTimeCheckBox;
    private JCheckBox allowTribeAlliancesCheckBox;
    private JCheckBox allowTribeWarfareCheckBox;
    private JCheckBox allowCancellingTribeWarfareCheckBox;
    private JCheckBox allowCustomRecipesCheckBox;
    private JCheckBox enableDiseasesCheckBox;
    private JCheckBox overrideNPCNetworkStasisCheckBox;
    private JCheckBox enableCryopodNerfCheckBox;
    private JLabel warningClampLabel;
    private JCheckBox genericQualityCheckBox;
    private JCheckBox weightCheckBox;
    private JCheckBox armorCheckBox;
    private JCheckBox maxDurabilityCheckBox;
    private JCheckBox weaponDamagePercentCheckBox;
    private JCheckBox weaponClipAmmoCheckBox;
    private JCheckBox hypoInsulationCheckBox;
    private JCheckBox hyperInsulationCheckBox;
    private SliderWithText supplyCrateLootQualitySlider;
    private SliderWithText fishingLootQualitySlider;
    private SliderWithText platformSaddleBuildAreaBoundsSlider;
    private SliderWithText maxGatewaysOnSaddlesSlider;
    private SliderWithText destroyTamesOverLevelSlider;
    private SliderWithText maxDinoLevelSlider;
    private SliderWithText difficultyOffsetSlider;
    private SliderWithText maxTributeDinosSlider;
    private SliderWithText maxTributeItemsSlider;
    private SliderWithText survivorUploadExpirationSlider;
    private SliderWithText itemUploadExpirationSlider;
    private SliderWithText dinoUploadExpirationSlider;
    private SliderWithText minDinoReuploadIntervalSlider;
    private SliderWithText pvpRespawnIntervalCheckPeriodSlider;
    private SliderWithText pvpRespawnIntervalMultiplierSlider;
    private SliderWithText pvpRespawnIntervalBaseAmountSlider;
    private SliderWithText pvpLogoutIntervalSlider;
    private SliderWithText pvpConnectionInvincibleIntervalSlider;
    private SliderWithText maxPlayersInTribeSlider;
    private SliderWithText tribeNameChangeCooldownSlider;
    private SliderWithText tribeSlotReuseCooldownSlider;
    private SliderWithText maxAlliancesPerTribeSlider;
    private SliderWithText maxTribesPerAllianceSlider;
    private SliderWithText customRecipeEffectivenessSlider;
    private SliderWithText customRecipeSkillSlider;
    private SliderWithText npcStasisPlayerCountStartSlider;
    private SliderWithText npcStasisPlayerCountEndSlider;
    private SliderWithText npcStasisScaleMaximumSlider;
    private SliderWithText oxygenSwimSpeedSlider;
    private SliderWithText corpseLifeSpanSlider;
    private SliderWithText poweredBatteryDurabilitySlider;
    private SliderWithText fuelConsumptionIntervalSlider;
    private SliderWithText limitDroppedItemRangeSlider;
    private SliderWithText limitDroppedItemsCountSlider;
    private SliderWithText cryopodNerfDurationSlider;
    private SliderWithText cryopodNerfOutgoingDamageSlider;
    private SliderWithText cryopodNerfIncomingDamageSlider;
    private SliderWithText clampGenericQualitySlider;
    private SliderWithText clampWeightSlider;
    private SliderWithText clampArmorSlider;
    private SliderWithText clampMaxDurabilitySlider;
    private SliderWithText clampWeaponDamageSlider;
    private SliderWithText clampWeaponClipAmmoSlider;
    private SliderWithText clampHypoInsulationSlider;
    private SliderWithText clampHyperInsulationSlider;
    private TimeField pveStartTimeField;
    private TimeField pveStopTimeField;
    private JCheckBox nonPermanentDiseasesCheckBox;


    private AsaServerConfigDto configDto;

    public RulesAccordion(AsaServerConfigDto configDto) {
        this.configDto = configDto;
        $$$setupUI$$$();
        SwingUtilities.invokeLater(this::afterInit);
    }

    Environment environment = SpringApplicationContext.autoWire(Environment.class);

    private void afterInit() {
        noTransferFromFilteringCheckBox.setSelected(Boolean.TRUE.equals(configDto.getNoTransferFromFiltering()));
        noTransferFromFilteringCheckBox.addActionListener(e -> configDto.setNoTransferFromFiltering(noTransferFromFilteringCheckBox.isSelected()));
        disableCustomTributeFoldersCheckBox.setSelected(Boolean.TRUE.equals(configDto.getDisableCustomFoldersInTributeInventories()));
        disableCustomTributeFoldersCheckBox.addActionListener(e -> configDto.setDisableCustomFoldersInTributeInventories(disableCustomTributeFoldersCheckBox.isSelected()));
        disablePvPRailgunCheckBox.setSelected(Boolean.TRUE.equals(configDto.getDisableRailgunPVP()));
        disablePvPRailgunCheckBox.addActionListener(e -> configDto.setDisableRailgunPVP(disablePvPRailgunCheckBox.isSelected()));

        enableHardcoreModeCheckBox.setSelected(configDto.getGameUserSettingsINI().getServerSettings().getServerHardcore());
        enableHardcoreModeCheckBox.addActionListener(e ->
                configDto.getGameUserSettingsINI().getServerSettings().setServerHardcore(enableHardcoreModeCheckBox.isSelected())
        );

        enablePvPCheckBox.setSelected(!configDto.getGameUserSettingsINI().getServerSettings().getServerPVE());
        enablePvPCheckBox.addActionListener(e ->
                configDto.getGameUserSettingsINI().getServerSettings().setServerPVE(!enablePvPCheckBox.isSelected())
        );

        var server = configDto.getGameUserSettingsINI().getServerSettings();
        var game = configDto.getGameINI().getShooterGameMode();

        //region GameUserSettings.ini / Game.ini
        checkbox(enableCreativeModeCheckBox, flag(game.getShowCreativeMode()), game::setShowCreativeMode);
        checkbox(disablePvEFriendlyFireCheckBox, flag(game.getPveDisableFriendlyFire()), game::setPveDisableFriendlyFire);
        checkbox(disablePvPFriendlyFireCheckBox, flag(game.getDisableFriendlyFire()), game::setDisableFriendlyFire);
        checkbox(preventBuildingInResourceCheckBox, flag(server.getEnableExtraStructurePreventionVolumes()), server::setEnableExtraStructurePreventionVolumes);
        checkbox(enableSignlePlayerSettingsCheckBox, flag(game.getUseSingleplayerSettings()), game::setUseSingleplayerSettings);
        checkbox(enablePvPCaveBuildingCheckBox, flag(server.getAllowCaveBuildingPvP()), server::setAllowCaveBuildingPvP);
        checkbox(enablePvECaveBuildingCheckBox, flag(server.getAllowCaveBuildingPvE()), server::setAllowCaveBuildingPvE);
        checkbox(enablePveCryoSicknessCheckBox, flag(server.getEnableCryoSicknessPVE()), server::setEnableCryoSicknessPVE);
        checkbox(disableSupllyCratesCheckBox, flag(game.getDisableLootCrates()), game::setDisableLootCrates);
        checkbox(allowCratesSpawnOnCheckBox, flag(server.getAllowCrateSpawnsOnTopOfStructures()), server::setAllowCrateSpawnsOnTopOfStructures);
        checkbox(randomSupplyCratesPointsCheckBox, flag(server.getRandomSupplyCratePoints()), server::setRandomSupplyCratePoints);
        checkbox(useCorpseLocatorCheckBox, flag(game.getUseCorpseLocator()), game::setUseCorpseLocator);
        checkbox(preventSpawnAnimationsCheckBox, flag(server.getPreventSpawnAnimations()), server::setPreventSpawnAnimations);
        checkbox(allowUnlimitedRespecsCheckBox, flag(game.getAllowUnlimitedRespecs()), game::setAllowUnlimitedRespecs);
        checkbox(allowPlatformSaddleMultiCheckBox, flag(game.getAllowPlatformSaddleMultiFloors()), game::setAllowPlatformSaddleMultiFloors);
        slider(supplyCrateLootQualitySlider, 0, 10, 0.01, num(game.getSupplyCrateLootQualityMultiplier(), 1.0), v -> game.setSupplyCrateLootQualityMultiplier(v.doubleValue()));
        slider(fishingLootQualitySlider, 0, 5, 0.01, num(game.getFishingLootQualityMultiplier(), 1.0), v -> game.setFishingLootQualityMultiplier(v.doubleValue()));
        slider(platformSaddleBuildAreaBoundsSlider, 0, 10, 0.01, num(server.getPlatformSaddleBuildAreaBoundsMultiplier(), 1.0), v -> server.setPlatformSaddleBuildAreaBoundsMultiplier(v.doubleValue()));
        slider(maxGatewaysOnSaddlesSlider, 0, 100, 1, num(server.getMaxGateFrameOnSaddles(), 0), v -> server.setMaxGateFrameOnSaddles(v.intValue()));
        slider(destroyTamesOverLevelSlider, 0, 1000, 1, num(game.getDestroyTamesOverLevelClamp(), 0), v -> game.setDestroyTamesOverLevelClamp(v.intValue()));
        //difficulty override: OverrideOfficialDifficulty * 30 = max dino level, 0 disables the override
        enableDifficultyOverrideCheckBox.setSelected(num(server.getOverrideOfficialDifficulty(), 0) > 0);
        slider(maxDinoLevelSlider, 30, 1000, 1, num(server.getOverrideOfficialDifficulty(), 0) > 0 ? Math.round(server.getOverrideOfficialDifficulty() * 30) : 150,
                v -> { if (enableDifficultyOverrideCheckBox.isSelected()) server.setOverrideOfficialDifficulty(v.doubleValue() / 30.0); });
        enableDifficultyOverrideCheckBox.addActionListener(e -> server.setOverrideOfficialDifficulty(
                enableDifficultyOverrideCheckBox.isSelected() ? maxDinoLevelSlider.getValue().doubleValue() / 30.0 : 0.0
        ));
        slider(difficultyOffsetSlider, 0, 1, 0.01, num(server.getDifficultyOffset(), 1.0), v -> server.setDifficultyOffset(v.doubleValue()));
        //tribute downloads/uploads
        checkbox(enableTributeDownloadsCheckBox, !flag(server.getNoTributeDownloads()), v -> server.setNoTributeDownloads(!v));
        checkbox(noSurvivorDownloadsCheckBox, flag(server.getPreventDownloadSurvivors()), server::setPreventDownloadSurvivors);
        checkbox(noItemDownloadsCheckBox, flag(server.getPreventDownloadItems()), server::setPreventDownloadItems);
        checkbox(noDinoDownloadsCheckBox, flag(server.getPreventDownloadDinos()), server::setPreventDownloadDinos);
        checkbox(allowForeignsDinoDownloadsCheckBox, flag(server.getCrossARKAllowForeignDinoDownloads()), server::setCrossARKAllowForeignDinoDownloads);
        checkbox(noSurvivorUploadsCheckBox, flag(server.getPreventUploadSurvivors()), server::setPreventUploadSurvivors);
        checkbox(noItemUploadsCheckBox, flag(server.getPreventUploadItems()), server::setPreventUploadItems);
        checkbox(noDinoUploadsCheckBox, flag(server.getPreventUploadDinos()), server::setPreventUploadDinos);
        slider(maxTributeDinosSlider, 0, 1000, 1, num(server.getMaxTributeDinos(), 20), v -> server.setMaxTributeDinos(v.intValue()));
        slider(maxTributeItemsSlider, 0, 1000, 1, num(server.getMaxTributeItems(), 50), v -> server.setMaxTributeItems(v.intValue()));
        //cluster tribute options (sliders are in minutes, the ini is in seconds)
        slider(survivorUploadExpirationSlider, 0, 43200, 1, num(server.getTributeCharacterExpirationSeconds(), 0) / 60, v -> server.setTributeCharacterExpirationSeconds((int) Math.round(v.doubleValue() * 60)));
        slider(itemUploadExpirationSlider, 0, 43200, 1, num(server.getTributeItemExpirationSeconds(), 86400) / 60, v -> server.setTributeItemExpirationSeconds((int) Math.round(v.doubleValue() * 60)));
        slider(dinoUploadExpirationSlider, 0, 43200, 1, num(server.getTributeDinoExpirationSeconds(), 86400) / 60, v -> server.setTributeDinoExpirationSeconds((int) Math.round(v.doubleValue() * 60)));
        slider(minDinoReuploadIntervalSlider, 0, 43200, 1, num(server.getMinimumDinoReuploadInterval(), 0.0), v -> server.setMinimumDinoReuploadInterval(v.doubleValue()));
        //PvP respawn interval
        checkbox(increasePvPRespawnIntervalCheckBox, flag(game.getIncreasePvPRespawnInterval()), game::setIncreasePvPRespawnInterval);
        slider(pvpRespawnIntervalCheckPeriodSlider, 0, 3600, 1, num(game.getIncreasePvPRespawnIntervalCheckPeriod(), 300.0), v -> game.setIncreasePvPRespawnIntervalCheckPeriod(v.doubleValue()));
        slider(pvpRespawnIntervalMultiplierSlider, 0, 10, 0.01, num(game.getIncreasePvPRespawnIntervalMultiplier(), 2.0), v -> game.setIncreasePvPRespawnIntervalMultiplier(v.doubleValue()));
        slider(pvpRespawnIntervalBaseAmountSlider, 0, 3600, 1, num(game.getIncreasePvPRespawnIntervalBaseAmount(), 60.0), v -> game.setIncreasePvPRespawnIntervalBaseAmount(v.doubleValue()));
        //PvP offline
        checkbox(preventOfflinePvPCheckBox, flag(server.getPreventOfflinePvP()), server::setPreventOfflinePvP);
        slider(pvpLogoutIntervalSlider, 0, 7200, 1, num(server.getPreventOfflinePvPInterval(), 0.0), v -> server.setPreventOfflinePvPInterval(v.doubleValue()));
        slider(pvpConnectionInvincibleIntervalSlider, 0, 300, 1, num(game.getPreventOfflinePvPConnectionInvincibleInterval(), 5.0), v -> game.setPreventOfflinePvPConnectionInvincibleInterval(v.doubleValue()));
        //PvE schedule
        checkbox(enablePvEScheduleCheckBox, flag(game.getAutoPvETimer()), game::setAutoPvETimer);
        checkbox(useServerTimeCheckBox, flag(game.getAutoPvEUseSystemTime()), game::setAutoPvEUseSystemTime);
        timeField(pveStartTimeField, game.getPveStartTimeHour(), game::setPveStartTimeHour);
        timeField(pveStopTimeField, game.getPveStopTimeHour(), game::setPveStopTimeHour);
        //tribes
        slider(maxPlayersInTribeSlider, 0, 500, 1, num(game.getMaxNumberOfPlayersInTribe(), 0), v -> game.setMaxNumberOfPlayersInTribe(v.intValue()));
        slider(tribeNameChangeCooldownSlider, 0, 10080, 1, num(server.getTribeNameChangeCooldown(), 15.0), v -> server.setTribeNameChangeCooldown(v.doubleValue()));
        slider(tribeSlotReuseCooldownSlider, 0, 10080, 1, num(game.getTribeSlotReuseCooldown(), 0.0), v -> game.setTribeSlotReuseCooldown(v.doubleValue()));
        checkbox(allowTribeAlliancesCheckBox, !flag(server.getPreventTribeAlliances()), v -> server.setPreventTribeAlliances(!v));
        slider(maxAlliancesPerTribeSlider, 0, 100, 1, num(game.getMaxAlliancesPerTribe(), 10), v -> game.setMaxAlliancesPerTribe(v.intValue()));
        slider(maxTribesPerAllianceSlider, 0, 100, 1, num(game.getMaxTribesPerAlliance(), 10), v -> game.setMaxTribesPerAlliance(v.intValue()));
        checkbox(allowTribeWarfareCheckBox, flag(game.getPveAllowTribeWar()), game::setPveAllowTribeWar);
        checkbox(allowCancellingTribeWarfareCheckBox, flag(game.getPveAllowTribeWarCancel()), game::setPveAllowTribeWarCancel);
        //custom recipes
        checkbox(allowCustomRecipesCheckBox, flag(game.getAllowCustomRecipes()), game::setAllowCustomRecipes);
        slider(customRecipeEffectivenessSlider, 0, 10, 0.01, num(game.getCustomRecipeEffectivenessMultiplier(), 1.0), v -> game.setCustomRecipeEffectivenessMultiplier(v.doubleValue()));
        slider(customRecipeSkillSlider, 0, 10, 0.01, num(game.getCustomRecipeSkillMultiplier(), 1.0), v -> game.setCustomRecipeSkillMultiplier(v.doubleValue()));
        //diseases
        checkbox(enableDiseasesCheckBox, !flag(server.getPreventDiseases()), v -> server.setPreventDiseases(!v));
        checkbox(nonPermanentDiseasesCheckBox, flag(server.getNonPermanentDiseases()), server::setNonPermanentDiseases);
        //NPC network stasis: unchecked = values removed from the ini (null)
        overrideNPCNetworkStasisCheckBox.setSelected(server.getNPCNetworkStasisRangeScalePercentEnd() != null);
        slider(npcStasisPlayerCountStartSlider, 0, 250, 1, num(server.getNPCNetworkStasisRangeScalePlayerCountStart(), 0), v -> updateNpcStasis());
        slider(npcStasisPlayerCountEndSlider, 0, 250, 1, num(server.getNPCNetworkStasisRangeScalePlayerCountEnd(), 0), v -> updateNpcStasis());
        slider(npcStasisScaleMaximumSlider, 0, 100, 1, Math.round(num(server.getNPCNetworkStasisRangeScalePercentEnd(), 0.55) * 100), v -> updateNpcStasis());
        overrideNPCNetworkStasisCheckBox.addActionListener(e -> updateNpcStasis());
        //misc
        slider(oxygenSwimSpeedSlider, 0, 10, 0.01, num(server.getOxygenSwimSpeedStatMultiplier(), 1.0), v -> server.setOxygenSwimSpeedStatMultiplier(v.doubleValue()));
        slider(corpseLifeSpanSlider, 0, 10, 0.01, num(server.getUseCorpseLifeSpanMultiplier(), 1.0), v -> server.setUseCorpseLifeSpanMultiplier(v.doubleValue()));
        slider(poweredBatteryDurabilitySlider, 0, 100, 0.1, num(game.getGlobalPoweredBatteryDurabilityDecreasePerSecond(), 3.0), v -> game.setGlobalPoweredBatteryDurabilityDecreasePerSecond(v.doubleValue()));
        slider(fuelConsumptionIntervalSlider, 0, 10, 0.01, num(game.getFuelConsumptionIntervalMultiplier(), 1.0), v -> game.setFuelConsumptionIntervalMultiplier(v.doubleValue()));
        slider(limitDroppedItemRangeSlider, 0, 10000, 1, num(game.getLimitNonPlayerDroppedItemsRange(), 0), v -> game.setLimitNonPlayerDroppedItemsRange(v.intValue()));
        slider(limitDroppedItemsCountSlider, 0, 10000, 1, num(game.getLimitNonPlayerDroppedItemsCount(), 0), v -> game.setLimitNonPlayerDroppedItemsCount(v.intValue()));
        //cryopod nerf
        checkbox(enableCryopodNerfCheckBox, flag(server.getEnableCryopodNerf()), server::setEnableCryopodNerf);
        slider(cryopodNerfDurationSlider, 0, 3600, 1, num(server.getCryopodNerfDuration(), 0.0), v -> server.setCryopodNerfDuration(v.doubleValue()));
        slider(cryopodNerfOutgoingDamageSlider, 0, 10, 0.01, num(server.getCryopodNerfDamageMult(), 0.01), v -> server.setCryopodNerfDamageMult(v.doubleValue()));
        slider(cryopodNerfIncomingDamageSlider, 0, 100, 1, num(server.getCryopodNerfIncomingDamageMultPercent(), 0.0) * 100, v -> server.setCryopodNerfIncomingDamageMultPercent(v.doubleValue() / 100));
        //item stat clamps (unchecked = null = not written)
        clamp(genericQualityCheckBox, clampGenericQualitySlider, game.getItemStatClampsGenericQuality(), game::setItemStatClampsGenericQuality);
        clamp(weightCheckBox, clampWeightSlider, game.getItemStatClampsWeight(), game::setItemStatClampsWeight);
        clamp(armorCheckBox, clampArmorSlider, game.getItemStatClampsArmor(), game::setItemStatClampsArmor);
        clamp(maxDurabilityCheckBox, clampMaxDurabilitySlider, game.getItemStatClampsMaxDurability(), game::setItemStatClampsMaxDurability);
        clamp(weaponDamagePercentCheckBox, clampWeaponDamageSlider, game.getItemStatClampsWeaponDamagePercent(), game::setItemStatClampsWeaponDamagePercent);
        clamp(weaponClipAmmoCheckBox, clampWeaponClipAmmoSlider, game.getItemStatClampsWeaponClipAmmo(), game::setItemStatClampsWeaponClipAmmo);
        clamp(hypoInsulationCheckBox, clampHypoInsulationSlider, game.getItemStatClampsHypoInsulation(), game::setItemStatClampsHypoInsulation);
        clamp(hyperInsulationCheckBox, clampHyperInsulationSlider, game.getItemStatClampsHyperInsulation(), game::setItemStatClampsHyperInsulation);
        //endregion
    }

    //region binding helpers
    private static boolean flag(Boolean value) {
        return Boolean.TRUE.equals(value);
    }

    private static double num(Number value, double defaultValue) {
        return value == null ? defaultValue : value.doubleValue();
    }

    private void checkbox(JCheckBox checkBox, boolean value, Consumer<Boolean> setter) {
        checkBox.setSelected(value);
        checkBox.addActionListener(e -> setter.accept(checkBox.isSelected()));
    }

    private void slider(SliderWithText slider, Number min, Number max, Number step, Number value, Consumer<Number> setter) {
        slider.init(min, max, step, value, setter);
    }

    /** the time fields show HH:mm, the ini stores the hour of the day as a decimal number */
    private void timeField(TimeField field, Double hours, Consumer<Double> setter) {
        var totalMinutes = (int) Math.round(num(hours, 0) * 60);
        field.setText(String.format("%02d:%02d", totalMinutes / 60, totalMinutes % 60));
        field.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            var match = java.util.regex.Pattern.compile("^(\\d{1,2}):(\\d{2})$").matcher(text.trim());
            if (match.matches()) {
                setter.accept(Integer.parseInt(match.group(1)) + Integer.parseInt(match.group(2)) / 60.0);
            }
        }));
    }

    private void clamp(JCheckBox checkBox, SliderWithText slider, Integer value, Consumer<Integer> setter) {
        checkBox.setSelected(value != null);
        slider.init(0, 65535, 1, value == null ? 0 : value, v -> {
            if (checkBox.isSelected()) setter.accept(v.intValue());
        });
        checkBox.addActionListener(e -> {
            setter.accept(checkBox.isSelected() ? slider.getValue().intValue() : null);
            //ClampItemStats is required by the game for the ItemStatClamps to be applied
            var game = configDto.getGameINI().getShooterGameMode();
            configDto.getGameUserSettingsINI().getServerSettings().setClampItemStats(
                    java.util.stream.Stream.of(
                            game.getItemStatClampsGenericQuality(), game.getItemStatClampsWeight(),
                            game.getItemStatClampsArmor(), game.getItemStatClampsMaxDurability(),
                            game.getItemStatClampsWeaponDamagePercent(), game.getItemStatClampsWeaponClipAmmo(),
                            game.getItemStatClampsHypoInsulation(), game.getItemStatClampsHyperInsulation()
                    ).anyMatch(java.util.Objects::nonNull)
            );
        });
    }

    private void updateNpcStasis() {
        var server = configDto.getGameUserSettingsINI().getServerSettings();
        if (overrideNPCNetworkStasisCheckBox.isSelected()) {
            server.setNPCNetworkStasisRangeScalePlayerCountStart(npcStasisPlayerCountStartSlider.getValue().doubleValue());
            server.setNPCNetworkStasisRangeScalePlayerCountEnd(npcStasisPlayerCountEndSlider.getValue().doubleValue());
            server.setNPCNetworkStasisRangeScalePercentEnd(npcStasisScaleMaximumSlider.getValue().doubleValue() / 100.0);
        } else {
            server.setNPCNetworkStasisRangeScalePlayerCountStart(null);
            server.setNPCNetworkStasisRangeScalePlayerCountEnd(null);
            server.setNPCNetworkStasisRangeScalePercentEnd(null);
        }
    }
    //endregion

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        createUIComponents();
        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout(0, 0));
        contentPane.setVisible(true);
        final JPanel panel1 = new JPanel();
        panel1.setLayout(new GridLayoutManager(27, 4, new Insets(0, 0, 0, 0), -1, -1));
        contentPane.add(panel1, BorderLayout.CENTER);
        enableHardcoreModeCheckBox = new JCheckBox();
        enableHardcoreModeCheckBox.setText("Enable Hardcore Mode");
        panel1.add(enableHardcoreModeCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        disablePvEFriendlyFireCheckBox = new JCheckBox();
        disablePvEFriendlyFireCheckBox.setText("Disable Pve Friendly Fire");
        panel1.add(disablePvEFriendlyFireCheckBox, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        disablePvPFriendlyFireCheckBox = new JCheckBox();
        disablePvPFriendlyFireCheckBox.setText("Disable PvP Friendly Fire");
        panel1.add(disablePvPFriendlyFireCheckBox, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        preventBuildingInResourceCheckBox = new JCheckBox();
        preventBuildingInResourceCheckBox.setText("Prevent Building in Resource Rich Areas");
        panel1.add(preventBuildingInResourceCheckBox, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        disableCustomTributeFoldersCheckBox = new JCheckBox();
        disableCustomTributeFoldersCheckBox.setText("Disable Custom Tribute Folders");
        panel1.add(disableCustomTributeFoldersCheckBox, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enablePvPCheckBox = new JCheckBox();
        enablePvPCheckBox.setText("Enable PvP");
        panel1.add(enablePvPCheckBox, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enableCreativeModeCheckBox = new JCheckBox();
        enableCreativeModeCheckBox.setText("Enable Creative Mode");
        panel1.add(enableCreativeModeCheckBox, new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enablePvPCaveBuildingCheckBox = new JCheckBox();
        enablePvPCaveBuildingCheckBox.setText("Enable PvP Cave Building");
        panel1.add(enablePvPCaveBuildingCheckBox, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enableSignlePlayerSettingsCheckBox = new JCheckBox();
        enableSignlePlayerSettingsCheckBox.setText("Enable Signle Player Settings");
        panel1.add(enableSignlePlayerSettingsCheckBox, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        disablePvPRailgunCheckBox = new JCheckBox();
        disablePvPRailgunCheckBox.setText("Disable PvP Railgun");
        panel1.add(disablePvPRailgunCheckBox, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enablePveCryoSicknessCheckBox = new JCheckBox();
        enablePveCryoSicknessCheckBox.setText("Enable Pve Cryo Sickness");
        panel1.add(enablePveCryoSicknessCheckBox, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        disableSupllyCratesCheckBox = new JCheckBox();
        disableSupllyCratesCheckBox.setText("Disable Suplly Crates");
        panel1.add(disableSupllyCratesCheckBox, new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowCratesSpawnOnCheckBox = new JCheckBox();
        allowCratesSpawnOnCheckBox.setText("Allow Crates Spawn on top of Structures");
        panel1.add(allowCratesSpawnOnCheckBox, new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        randomSupplyCratesPointsCheckBox = new JCheckBox();
        randomSupplyCratesPointsCheckBox.setText("Random Supply Crates Points");
        panel1.add(randomSupplyCratesPointsCheckBox, new GridConstraints(4, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        supplyCrateLootQualitySlider = new SliderWithText();
        panel1.add(supplyCrateLootQualitySlider, new GridConstraints(5, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        fishingLootQualitySlider = new SliderWithText();
        panel1.add(fishingLootQualitySlider, new GridConstraints(6, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        useCorpseLocatorCheckBox = new JCheckBox();
        useCorpseLocatorCheckBox.setText("Use Corpse Locator");
        panel1.add(useCorpseLocatorCheckBox, new GridConstraints(7, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        preventSpawnAnimationsCheckBox = new JCheckBox();
        preventSpawnAnimationsCheckBox.setText("Prevent Spawn Animations");
        panel1.add(preventSpawnAnimationsCheckBox, new GridConstraints(7, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowUnlimitedRespecsCheckBox = new JCheckBox();
        allowUnlimitedRespecsCheckBox.setText("Allow Unlimited Respecs");
        panel1.add(allowUnlimitedRespecsCheckBox, new GridConstraints(7, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowPlatformSaddleMultiCheckBox = new JCheckBox();
        allowPlatformSaddleMultiCheckBox.setText("Allow Platform Saddle Multi Floors");
        panel1.add(allowPlatformSaddleMultiCheckBox, new GridConstraints(8, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        platformSaddleBuildAreaBoundsSlider = new SliderWithText();
        panel1.add(platformSaddleBuildAreaBoundsSlider, new GridConstraints(9, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        maxGatewaysOnSaddlesSlider = new SliderWithText();
        panel1.add(maxGatewaysOnSaddlesSlider, new GridConstraints(10, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        destroyTamesOverLevelSlider = new SliderWithText();
        panel1.add(destroyTamesOverLevelSlider, new GridConstraints(12, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label1 = new JLabel();
        label1.setText("Fishing Loot Quality Multiplier");
        panel1.add(label1, new GridConstraints(6, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label2 = new JLabel();
        label2.setText("Supply Crate Loot Quality Multiplier");
        panel1.add(label2, new GridConstraints(5, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label3 = new JLabel();
        label3.setText("Platform Saddle Build Area Bounds Multiplier");
        panel1.add(label3, new GridConstraints(9, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label4 = new JLabel();
        label4.setText("Max Gateways on Saddles");
        panel1.add(label4, new GridConstraints(10, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label5 = new JLabel();
        label5.setText("Destroy Tames Over Level:");
        panel1.add(label5, new GridConstraints(12, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel2 = new JPanel();
        panel2.setLayout(new GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel2, new GridConstraints(11, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel2.setBorder(BorderFactory.createTitledBorder(null, "Difficulty Ovveride", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        enableDifficultyOverrideCheckBox = new JCheckBox();
        enableDifficultyOverrideCheckBox.setText("Enable Difficulty Override");
        panel2.add(enableDifficultyOverrideCheckBox, new GridConstraints(0, 0, 1, 2, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label6 = new JLabel();
        label6.setText("Max Dino Level:");
        panel2.add(label6, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxDinoLevelSlider = new SliderWithText();
        panel2.add(maxDinoLevelSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label7 = new JLabel();
        label7.setText("levels");
        panel2.add(label7, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label8 = new JLabel();
        label8.setText("Difficulty Offset:");
        panel2.add(label8, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        difficultyOffsetSlider = new SliderWithText();
        panel2.add(difficultyOffsetSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label9 = new JLabel();
        label9.setText("x");
        panel1.add(label9, new GridConstraints(5, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label10 = new JLabel();
        label10.setText("x");
        panel1.add(label10, new GridConstraints(6, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label11 = new JLabel();
        label11.setText("x");
        panel1.add(label11, new GridConstraints(9, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label12 = new JLabel();
        label12.setText("levels");
        panel1.add(label12, new GridConstraints(12, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        enablePvECaveBuildingCheckBox = new JCheckBox();
        enablePvECaveBuildingCheckBox.setText("Enable PvE Cave Building");
        panel1.add(enablePvECaveBuildingCheckBox, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel3 = new JPanel();
        panel3.setLayout(new GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel3, new GridConstraints(13, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel3.setBorder(BorderFactory.createTitledBorder(null, "Tribute Downloads Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        enableTributeDownloadsCheckBox = new JCheckBox();
        enableTributeDownloadsCheckBox.setText("Enable Tribute Downloads");
        panel3.add(enableTributeDownloadsCheckBox, new GridConstraints(0, 0, 1, 3, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        noSurvivorDownloadsCheckBox = new JCheckBox();
        noSurvivorDownloadsCheckBox.setText("No Survivor Downloads");
        panel3.add(noSurvivorDownloadsCheckBox, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        noItemDownloadsCheckBox = new JCheckBox();
        noItemDownloadsCheckBox.setText("No Item Downloads");
        panel3.add(noItemDownloadsCheckBox, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 1, false));
        noDinoDownloadsCheckBox = new JCheckBox();
        noDinoDownloadsCheckBox.setText("No Dino Downloads");
        panel3.add(noDinoDownloadsCheckBox, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowForeignsDinoDownloadsCheckBox = new JCheckBox();
        allowForeignsDinoDownloadsCheckBox.setText("Allow Foreigns Dino Downloads");
        panel3.add(allowForeignsDinoDownloadsCheckBox, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel4 = new JPanel();
        panel4.setLayout(new GridLayoutManager(3, 4, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel4, new GridConstraints(14, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel4.setBorder(BorderFactory.createTitledBorder(null, "Tribute Uploads Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        noSurvivorUploadsCheckBox = new JCheckBox();
        noSurvivorUploadsCheckBox.setText("No Survivor Uploads");
        panel4.add(noSurvivorUploadsCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        noItemUploadsCheckBox = new JCheckBox();
        noItemUploadsCheckBox.setText("No Item Uploads");
        panel4.add(noItemUploadsCheckBox, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        noDinoUploadsCheckBox = new JCheckBox();
        noDinoUploadsCheckBox.setText("No Dino Uploads");
        panel4.add(noDinoUploadsCheckBox, new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label13 = new JLabel();
        label13.setText("Max Tribute Dinos");
        panel4.add(label13, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxTributeDinosSlider = new SliderWithText();
        panel4.add(maxTributeDinosSlider, new GridConstraints(1, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label14 = new JLabel();
        label14.setText("Max Tribute Items");
        panel4.add(label14, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxTributeItemsSlider = new SliderWithText();
        panel4.add(maxTributeItemsSlider, new GridConstraints(2, 1, 1, 2, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label15 = new JLabel();
        label15.setText("dinos");
        panel4.add(label15, new GridConstraints(1, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label16 = new JLabel();
        label16.setText("items");
        panel4.add(label16, new GridConstraints(2, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel5 = new JPanel();
        panel5.setLayout(new GridLayoutManager(5, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel5, new GridConstraints(15, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel5.setBorder(BorderFactory.createTitledBorder(null, "Cluster Tribute Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        noTransferFromFilteringCheckBox = new JCheckBox();
        noTransferFromFilteringCheckBox.setText("No Transfer from Filtering");
        panel5.add(noTransferFromFilteringCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final Spacer spacer1 = new Spacer();
        panel5.add(spacer1, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label17 = new JLabel();
        label17.setText("Override Survivor Upload Expiration");
        panel5.add(label17, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        survivorUploadExpirationSlider = new SliderWithText();
        panel5.add(survivorUploadExpirationSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label18 = new JLabel();
        label18.setText("minutes");
        panel5.add(label18, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label19 = new JLabel();
        label19.setText("Override Item Upload Expiration");
        panel5.add(label19, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        itemUploadExpirationSlider = new SliderWithText();
        panel5.add(itemUploadExpirationSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label20 = new JLabel();
        label20.setText("minutes");
        panel5.add(label20, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label21 = new JLabel();
        label21.setText("Override Dino Upload Expiration");
        panel5.add(label21, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        dinoUploadExpirationSlider = new SliderWithText();
        panel5.add(dinoUploadExpirationSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label22 = new JLabel();
        label22.setText("minutes");
        panel5.add(label22, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label23 = new JLabel();
        label23.setText("Override Minimum Dino Re-upload Interval");
        panel5.add(label23, new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        minDinoReuploadIntervalSlider = new SliderWithText();
        panel5.add(minDinoReuploadIntervalSlider, new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label24 = new JLabel();
        label24.setText("minutes");
        panel5.add(label24, new GridConstraints(4, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel6 = new JPanel();
        panel6.setLayout(new GridLayoutManager(4, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel6, new GridConstraints(16, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel6.setBorder(BorderFactory.createTitledBorder(null, "PvP Respawn Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        final JLabel label25 = new JLabel();
        label25.setText("Interval Check Period");
        panel6.add(label25, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pvpRespawnIntervalCheckPeriodSlider = new SliderWithText();
        panel6.add(pvpRespawnIntervalCheckPeriodSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label26 = new JLabel();
        label26.setText("seconds");
        panel6.add(label26, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label27 = new JLabel();
        label27.setText("Interval Multiplier:");
        panel6.add(label27, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pvpRespawnIntervalMultiplierSlider = new SliderWithText();
        panel6.add(pvpRespawnIntervalMultiplierSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label28 = new JLabel();
        label28.setText("x");
        panel6.add(label28, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label29 = new JLabel();
        label29.setText("Interval Base Amount:");
        panel6.add(label29, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pvpRespawnIntervalBaseAmountSlider = new SliderWithText();
        panel6.add(pvpRespawnIntervalBaseAmountSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label30 = new JLabel();
        label30.setText("seconds");
        panel6.add(label30, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        increasePvPRespawnIntervalCheckBox = new JCheckBox();
        increasePvPRespawnIntervalCheckBox.setText("Increase PvP Respawn Interval");
        panel6.add(increasePvPRespawnIntervalCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel7 = new JPanel();
        panel7.setLayout(new GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel7, new GridConstraints(17, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel7.setBorder(BorderFactory.createTitledBorder(null, "PvP Offline Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        preventOfflinePvPCheckBox = new JCheckBox();
        preventOfflinePvPCheckBox.setText("Prevent Offline PvP");
        panel7.add(preventOfflinePvPCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final Spacer spacer2 = new Spacer();
        panel7.add(spacer2, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label31 = new JLabel();
        label31.setText("Logout Interval");
        panel7.add(label31, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pvpLogoutIntervalSlider = new SliderWithText();
        panel7.add(pvpLogoutIntervalSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label32 = new JLabel();
        label32.setText("seconds");
        panel7.add(label32, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label33 = new JLabel();
        label33.setText("Connection Invincible Interval");
        panel7.add(label33, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        pvpConnectionInvincibleIntervalSlider = new SliderWithText();
        panel7.add(pvpConnectionInvincibleIntervalSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label34 = new JLabel();
        label34.setText("seconds");
        panel7.add(label34, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel8 = new JPanel();
        panel8.setLayout(new GridLayoutManager(2, 5, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel8, new GridConstraints(18, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel8.setBorder(BorderFactory.createTitledBorder(null, "PvE Schedule", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        enablePvEScheduleCheckBox = new JCheckBox();
        enablePvEScheduleCheckBox.setText("Enable PvE Schedule");
        panel8.add(enablePvEScheduleCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        useServerTimeCheckBox = new JCheckBox();
        useServerTimeCheckBox.setText("Use Server Time");
        panel8.add(useServerTimeCheckBox, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label35 = new JLabel();
        label35.setText("Start Time");
        panel8.add(label35, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label36 = new JLabel();
        label36.setText("Stop Time");
        panel8.add(label36, new GridConstraints(1, 3, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel9 = new JPanel();
        panel9.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        panel8.add(panel9, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        pveStartTimeField = new TimeField();
        panel9.add(pveStartTimeField, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final Spacer spacer3 = new Spacer();
        panel9.add(spacer3, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JPanel panel10 = new JPanel();
        panel10.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        panel8.add(panel10, new GridConstraints(1, 4, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        pveStopTimeField = new TimeField();
        panel10.add(pveStopTimeField, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final Spacer spacer4 = new Spacer();
        panel10.add(spacer4, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JPanel panel11 = new JPanel();
        panel11.setLayout(new GridLayoutManager(6, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel11, new GridConstraints(19, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label37 = new JLabel();
        label37.setText("Max Players in Tribe:");
        panel11.add(label37, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxPlayersInTribeSlider = new SliderWithText();
        panel11.add(maxPlayersInTribeSlider, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label38 = new JLabel();
        label38.setText("players");
        panel11.add(label38, new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label39 = new JLabel();
        label39.setText("Tribe Name Change Cooldown");
        panel11.add(label39, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        tribeNameChangeCooldownSlider = new SliderWithText();
        panel11.add(tribeNameChangeCooldownSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label40 = new JLabel();
        label40.setText("minutes");
        panel11.add(label40, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label41 = new JLabel();
        label41.setText("Tribe Slot Reuse Cooldown");
        panel11.add(label41, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        tribeSlotReuseCooldownSlider = new SliderWithText();
        panel11.add(tribeSlotReuseCooldownSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label42 = new JLabel();
        label42.setText("minutes");
        panel11.add(label42, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowTribeAlliancesCheckBox = new JCheckBox();
        allowTribeAlliancesCheckBox.setText("Allow Tribe Alliances");
        panel11.add(allowTribeAlliancesCheckBox, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label43 = new JLabel();
        label43.setText("Max Alliances Per Tribe");
        panel11.add(label43, new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxAlliancesPerTribeSlider = new SliderWithText();
        panel11.add(maxAlliancesPerTribeSlider, new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label44 = new JLabel();
        label44.setText("Max Tribes Per Alliance");
        panel11.add(label44, new GridConstraints(5, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        maxTribesPerAllianceSlider = new SliderWithText();
        panel11.add(maxTribesPerAllianceSlider, new GridConstraints(5, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JPanel panel12 = new JPanel();
        panel12.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel12, new GridConstraints(20, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel12.setBorder(BorderFactory.createTitledBorder(null, "PvE \"Tribe Warfare\" Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        allowTribeWarfareCheckBox = new JCheckBox();
        allowTribeWarfareCheckBox.setText("Allow Tribe Warfare");
        panel12.add(allowTribeWarfareCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        allowCancellingTribeWarfareCheckBox = new JCheckBox();
        allowCancellingTribeWarfareCheckBox.setText("Allow Cancelling Tribe Warfare");
        panel12.add(allowCancellingTribeWarfareCheckBox, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel13 = new JPanel();
        panel13.setLayout(new GridLayoutManager(3, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel13, new GridConstraints(21, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel13.setBorder(BorderFactory.createTitledBorder(null, "Custom Recipes Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        allowCustomRecipesCheckBox = new JCheckBox();
        allowCustomRecipesCheckBox.setText("Allow Custom Recipes");
        panel13.add(allowCustomRecipesCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final Spacer spacer5 = new Spacer();
        panel13.add(spacer5, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label45 = new JLabel();
        label45.setText("Effectiveness Multiplier");
        panel13.add(label45, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        customRecipeEffectivenessSlider = new SliderWithText();
        panel13.add(customRecipeEffectivenessSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label46 = new JLabel();
        label46.setText("x");
        panel13.add(label46, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label47 = new JLabel();
        label47.setText("Skill Multiplier");
        panel13.add(label47, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        customRecipeSkillSlider = new SliderWithText();
        panel13.add(customRecipeSkillSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label48 = new JLabel();
        label48.setText("x");
        panel13.add(label48, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel14 = new JPanel();
        panel14.setLayout(new GridLayoutManager(1, 2, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel14, new GridConstraints(22, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel14.setBorder(BorderFactory.createTitledBorder(null, "Diseases", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        enableDiseasesCheckBox = new JCheckBox();
        enableDiseasesCheckBox.setText("Enable Diseases");
        panel14.add(enableDiseasesCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        nonPermanentDiseasesCheckBox = new JCheckBox();
        nonPermanentDiseasesCheckBox.setText("Non Permanent Diseases");
        panel14.add(nonPermanentDiseasesCheckBox, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel15 = new JPanel();
        panel15.setLayout(new GridLayoutManager(4, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel15, new GridConstraints(23, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel15.setBorder(BorderFactory.createTitledBorder(null, "NPC Network Stasis", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        overrideNPCNetworkStasisCheckBox = new JCheckBox();
        overrideNPCNetworkStasisCheckBox.setText("Override NPC Network Stasis Range Scale");
        panel15.add(overrideNPCNetworkStasisCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final Spacer spacer6 = new Spacer();
        panel15.add(spacer6, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label49 = new JLabel();
        label49.setText("Online Player Count Start");
        panel15.add(label49, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        npcStasisPlayerCountStartSlider = new SliderWithText();
        panel15.add(npcStasisPlayerCountStartSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label50 = new JLabel();
        label50.setText("players");
        panel15.add(label50, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label51 = new JLabel();
        label51.setText("Online Player Count End");
        panel15.add(label51, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        npcStasisPlayerCountEndSlider = new SliderWithText();
        panel15.add(npcStasisPlayerCountEndSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label52 = new JLabel();
        label52.setText("players");
        panel15.add(label52, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label53 = new JLabel();
        label53.setText("Scale Maximum");
        panel15.add(label53, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        npcStasisScaleMaximumSlider = new SliderWithText();
        panel15.add(npcStasisScaleMaximumSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label54 = new JLabel();
        label54.setText("%");
        panel15.add(label54, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel16 = new JPanel();
        panel16.setLayout(new GridLayoutManager(6, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel16, new GridConstraints(24, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label55 = new JLabel();
        label55.setText("Oxygen Swim Speed Stat Multiplier");
        panel16.add(label55, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        oxygenSwimSpeedSlider = new SliderWithText();
        panel16.add(oxygenSwimSpeedSlider, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label56 = new JLabel();
        label56.setText("x");
        panel16.add(label56, new GridConstraints(0, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label57 = new JLabel();
        label57.setText("Use Corpse Life Span Multiplier");
        panel16.add(label57, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        corpseLifeSpanSlider = new SliderWithText();
        panel16.add(corpseLifeSpanSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label58 = new JLabel();
        label58.setText("x");
        panel16.add(label58, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label59 = new JLabel();
        label59.setText("Global Powered Battery Durability");
        panel16.add(label59, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        poweredBatteryDurabilitySlider = new SliderWithText();
        panel16.add(poweredBatteryDurabilitySlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label60 = new JLabel();
        label60.setText("x");
        panel16.add(label60, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label61 = new JLabel();
        label61.setText("Fuel Consumption Interval Multiplier");
        panel16.add(label61, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        fuelConsumptionIntervalSlider = new SliderWithText();
        panel16.add(fuelConsumptionIntervalSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label62 = new JLabel();
        label62.setText("x");
        panel16.add(label62, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label63 = new JLabel();
        label63.setText("Limit Non Player Dropped Item Range");
        panel16.add(label63, new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        limitDroppedItemRangeSlider = new SliderWithText();
        panel16.add(limitDroppedItemRangeSlider, new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label64 = new JLabel();
        label64.setText("units");
        panel16.add(label64, new GridConstraints(4, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label65 = new JLabel();
        label65.setText("Limit Non Player Dropped Items Count");
        panel16.add(label65, new GridConstraints(5, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        limitDroppedItemsCountSlider = new SliderWithText();
        panel16.add(limitDroppedItemsCountSlider, new GridConstraints(5, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label66 = new JLabel();
        label66.setText("items");
        panel16.add(label66, new GridConstraints(5, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel17 = new JPanel();
        panel17.setLayout(new GridLayoutManager(4, 3, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel17, new GridConstraints(25, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel17.setBorder(BorderFactory.createTitledBorder(null, "Cryopod Options", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        enableCryopodNerfCheckBox = new JCheckBox();
        enableCryopodNerfCheckBox.setText("Enable Cryopod Nerf");
        panel17.add(enableCryopodNerfCheckBox, new GridConstraints(0, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final Spacer spacer7 = new Spacer();
        panel17.add(spacer7, new GridConstraints(0, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_WANT_GROW, 1, null, null, null, 0, false));
        final JLabel label67 = new JLabel();
        label67.setText("Duration");
        panel17.add(label67, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        cryopodNerfDurationSlider = new SliderWithText();
        panel17.add(cryopodNerfDurationSlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label68 = new JLabel();
        label68.setText("seconds");
        panel17.add(label68, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label69 = new JLabel();
        label69.setText("Outgoing Damage Multiplier");
        panel17.add(label69, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        cryopodNerfOutgoingDamageSlider = new SliderWithText();
        panel17.add(cryopodNerfOutgoingDamageSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label70 = new JLabel();
        label70.setText("x");
        panel17.add(label70, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JLabel label71 = new JLabel();
        label71.setText("Incoming Damage Multipier Percent");
        panel17.add(label71, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        cryopodNerfIncomingDamageSlider = new SliderWithText();
        panel17.add(cryopodNerfIncomingDamageSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final JLabel label72 = new JLabel();
        label72.setText("0%");
        panel17.add(label72, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        final JPanel panel18 = new JPanel();
        panel18.setLayout(new GridLayoutManager(5, 4, new Insets(0, 0, 0, 0), -1, -1));
        panel1.add(panel18, new GridConstraints(26, 0, 1, 4, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_BOTH, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        panel18.setBorder(BorderFactory.createTitledBorder(null, "Item Stat Clamps", TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, null));
        warningClampLabel.setText("WARNING: This will permanently change the stats of any existing items so make sure to backup your current save before modifying and playing with the clamping values.");
        panel18.add(warningClampLabel, new GridConstraints(0, 0, 1, 4, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_FIXED, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        genericQualityCheckBox = new JCheckBox();
        genericQualityCheckBox.setText("Generic Quality");
        panel18.add(genericQualityCheckBox, new GridConstraints(1, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampGenericQualitySlider = new SliderWithText();
        panel18.add(clampGenericQualitySlider, new GridConstraints(1, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        weightCheckBox = new JCheckBox();
        weightCheckBox.setText("Weight");
        panel18.add(weightCheckBox, new GridConstraints(1, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampWeightSlider = new SliderWithText();
        panel18.add(clampWeightSlider, new GridConstraints(1, 3, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        armorCheckBox = new JCheckBox();
        armorCheckBox.setText("Armor");
        panel18.add(armorCheckBox, new GridConstraints(2, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampArmorSlider = new SliderWithText();
        panel18.add(clampArmorSlider, new GridConstraints(2, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        maxDurabilityCheckBox = new JCheckBox();
        maxDurabilityCheckBox.setText("Max Durability");
        panel18.add(maxDurabilityCheckBox, new GridConstraints(2, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampMaxDurabilitySlider = new SliderWithText();
        panel18.add(clampMaxDurabilitySlider, new GridConstraints(2, 3, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        weaponDamagePercentCheckBox = new JCheckBox();
        weaponDamagePercentCheckBox.setText("Weapon Damage Percent");
        panel18.add(weaponDamagePercentCheckBox, new GridConstraints(3, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampWeaponDamageSlider = new SliderWithText();
        panel18.add(clampWeaponDamageSlider, new GridConstraints(3, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        weaponClipAmmoCheckBox = new JCheckBox();
        weaponClipAmmoCheckBox.setText("Weapon Clip Ammo");
        panel18.add(weaponClipAmmoCheckBox, new GridConstraints(3, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampWeaponClipAmmoSlider = new SliderWithText();
        panel18.add(clampWeaponClipAmmoSlider, new GridConstraints(3, 3, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        hypoInsulationCheckBox = new JCheckBox();
        hypoInsulationCheckBox.setText("Hypo Insulation");
        panel18.add(hypoInsulationCheckBox, new GridConstraints(4, 0, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampHypoInsulationSlider = new SliderWithText();
        panel18.add(clampHypoInsulationSlider, new GridConstraints(4, 1, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        hyperInsulationCheckBox = new JCheckBox();
        hyperInsulationCheckBox.setText("Hyper Insulation");
        panel18.add(hyperInsulationCheckBox, new GridConstraints(4, 2, 1, 1, GridConstraints.ANCHOR_WEST, GridConstraints.FILL_NONE, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, GridConstraints.SIZEPOLICY_FIXED, null, null, null, 0, false));
        clampHyperInsulationSlider = new SliderWithText();
        panel18.add(clampHyperInsulationSlider, new GridConstraints(4, 3, 1, 1, GridConstraints.ANCHOR_CENTER, GridConstraints.FILL_HORIZONTAL, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_WANT_GROW, GridConstraints.SIZEPOLICY_CAN_SHRINK | GridConstraints.SIZEPOLICY_CAN_GROW, null, null, null, 0, false));
        final AccordionTopBar accordionTopBar1 = new AccordionTopBar();
        accordionTopBar1.setExpanded(true);
        accordionTopBar1.setTitle("Rules");
        contentPane.add(accordionTopBar1, BorderLayout.NORTH);
    }

    /**
     * @noinspection ALL
     */
    public JComponent $$$getRootComponent$$$() {
        return contentPane;
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        warningClampLabel = new JLabel();
        // get the font from the label and set it bold
        Font font = warningClampLabel.getFont();
        warningClampLabel.setFont(font.deriveFont(font.getStyle() | Font.BOLD));
    }
}
