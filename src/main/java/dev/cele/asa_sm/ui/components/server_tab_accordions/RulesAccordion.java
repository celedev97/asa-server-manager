package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game.ShooterGameMode;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;
import dev.cele.asa_sm.ui.components.forms.SliderWithText;
import dev.cele.asa_sm.ui.components.forms.TimeField;
import dev.cele.asa_sm.ui.listeners.SimpleDocumentListener;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class RulesAccordion extends AccordionPanel {
    private static final Pattern TIME_PATTERN = Pattern.compile("^(\\d{1,2}):(\\d{2})$");

    //these DTO objects get replaced when the ini files are read, so they are always navigated from configDto
    private final Supplier<ServerSettings> s;
    private final Supplier<ShooterGameMode> g;

    //NPC network stasis: unchecked = values removed from the ini (null)
    private JCheckBox overrideNPCNetworkStasisCheckBox;
    private SliderWithText npcStasisPlayerCountStartSlider;
    private SliderWithText npcStasisPlayerCountEndSlider;
    private SliderWithText npcStasisScaleMaximumSlider;

    public RulesAccordion(AsaServerConfigDto configDto) {
        super("Rules", true);
        s = () -> configDto.getGameUserSettingsINI().getServerSettings();
        g = () -> configDto.getGameINI().getShooterGameMode();

        var root = new SettingsForm("wrap 1, fillx, insets 0", "[grow,fill]");

        //region general checkboxes
        var general = SettingsForm.grid(3);
        general.checkbox("Enable Hardcore Mode", () -> s.get().getServerHardcore(), v -> s.get().setServerHardcore(v));
        general.checkboxInverted("Enable PvP", () -> s.get().getServerPVE(), v -> s.get().setServerPVE(v));
        general.checkbox("Enable Creative Mode", () -> g.get().getShowCreativeMode(), v -> g.get().setShowCreativeMode(v));
        general.checkbox("Disable Pve Friendly Fire", () -> g.get().getPveDisableFriendlyFire(), v -> g.get().setPveDisableFriendlyFire(v));
        general.checkbox("Enable PvE Cave Building", () -> s.get().getAllowCaveBuildingPvE(), v -> s.get().setAllowCaveBuildingPvE(v));
        general.checkbox("Enable Pve Cryo Sickness", () -> s.get().getEnableCryoSicknessPVE(), v -> s.get().setEnableCryoSicknessPVE(v));
        general.checkbox("Disable PvP Friendly Fire", () -> g.get().getDisableFriendlyFire(), v -> g.get().setDisableFriendlyFire(v));
        general.checkbox("Enable PvP Cave Building", () -> s.get().getAllowCaveBuildingPvP(), v -> s.get().setAllowCaveBuildingPvP(v));
        general.checkbox("Disable PvP Railgun", () -> configDto.getDisableRailgunPVP(), v -> configDto.setDisableRailgunPVP(v));
        general.checkbox("Prevent Building in Resource Rich Areas", () -> s.get().getEnableExtraStructurePreventionVolumes(), v -> s.get().setEnableExtraStructurePreventionVolumes(v));
        general.checkbox("Enable Signle Player Settings", () -> g.get().getUseSingleplayerSettings(), v -> g.get().setUseSingleplayerSettings(v));
        general.checkbox("Disable Custom Tribute Folders", () -> configDto.getDisableCustomFoldersInTributeInventories(), v -> configDto.setDisableCustomFoldersInTributeInventories(v));
        general.checkbox("Disable Suplly Crates", () -> g.get().getDisableLootCrates(), v -> g.get().setDisableLootCrates(v));
        general.checkbox("Allow Crates Spawn on top of Structures", () -> s.get().getAllowCrateSpawnsOnTopOfStructures(), v -> s.get().setAllowCrateSpawnsOnTopOfStructures(v));
        general.checkbox("Random Supply Crates Points", () -> s.get().getRandomSupplyCratePoints(), v -> s.get().setRandomSupplyCratePoints(v));
        root.embed(general);

        var crates = sliders();
        slider(crates, "Supply Crate Loot Quality Multiplier", "x", 0, 10, 0.01,
                () -> num(g.get().getSupplyCrateLootQualityMultiplier(), 1.0), v -> g.get().setSupplyCrateLootQualityMultiplier(v));
        slider(crates, "Fishing Loot Quality Multiplier", "x", 0, 5, 0.01,
                () -> num(g.get().getFishingLootQualityMultiplier(), 1.0), v -> g.get().setFishingLootQualityMultiplier(v));
        root.embed(crates);

        var corpses = SettingsForm.grid(3);
        corpses.checkbox("Use Corpse Locator", () -> g.get().getUseCorpseLocator(), v -> g.get().setUseCorpseLocator(v));
        corpses.checkbox("Prevent Spawn Animations", () -> s.get().getPreventSpawnAnimations(), v -> s.get().setPreventSpawnAnimations(v));
        corpses.checkbox("Allow Unlimited Respecs", () -> g.get().getAllowUnlimitedRespecs(), v -> g.get().setAllowUnlimitedRespecs(v));
        corpses.checkbox("Allow Platform Saddle Multi Floors", () -> g.get().getAllowPlatformSaddleMultiFloors(), v -> g.get().setAllowPlatformSaddleMultiFloors(v));
        root.embed(corpses);

        var saddles = sliders();
        slider(saddles, "Platform Saddle Build Area Bounds Multiplier", "x", 0, 10, 0.01,
                () -> num(s.get().getPlatformSaddleBuildAreaBoundsMultiplier(), 1.0), v -> s.get().setPlatformSaddleBuildAreaBoundsMultiplier(v));
        slider(saddles, "Max Gateways on Saddles", "", 0, 100, 1,
                () -> num(s.get().getMaxGateFrameOnSaddles(), 0), v -> s.get().setMaxGateFrameOnSaddles(v.intValue()));
        root.embed(saddles);
        //endregion

        //region difficulty override: OverrideOfficialDifficulty * 30 = max dino level, 0 disables the override
        var difficulty = sliders();
        var enableDifficultyOverride = new JCheckBox("Enable Difficulty Override");
        difficulty.add(enableDifficultyOverride, "span 3");
        var maxDinoLevelSlider = difficulty.slider("Max Dino Level:", 30, 1000, 1,
                () -> num(s.get().getOverrideOfficialDifficulty(), 0) > 0 ? Math.round(s.get().getOverrideOfficialDifficulty() * 30) : 150,
                v -> { if (enableDifficultyOverride.isSelected()) s.get().setOverrideOfficialDifficulty(v / 30.0); });
        difficulty.add(new JLabel("levels"));
        difficulty.onReload(() -> enableDifficultyOverride.setSelected(num(s.get().getOverrideOfficialDifficulty(), 0) > 0));
        Consumer<Boolean> writeDifficulty = difficulty.binding(selected -> s.get().setOverrideOfficialDifficulty(
                selected ? maxDinoLevelSlider.getValue().doubleValue() / 30.0 : 0.0));
        enableDifficultyOverride.addActionListener(e -> writeDifficulty.accept(enableDifficultyOverride.isSelected()));
        difficulty.slider("Difficulty Offset:", 0, 1, 0.01,
                () -> num(s.get().getDifficultyOffset(), 1.0), v -> s.get().setDifficultyOffset(v));
        root.section("Difficulty Ovveride", difficulty);

        var destroyTames = sliders();
        slider(destroyTames, "Destroy Tames Over Level:", "levels", 0, 1000, 1,
                () -> num(g.get().getDestroyTamesOverLevelClamp(), 0), v -> g.get().setDestroyTamesOverLevelClamp(v.intValue()));
        root.embed(destroyTames);
        //endregion

        //region tribute downloads / uploads
        var downloads = stack();
        var downloadsGrid = SettingsForm.grid(3);
        downloadsGrid.checkbox("Enable Tribute Downloads", () -> !Boolean.TRUE.equals(s.get().getNoTributeDownloads()),
                v -> s.get().setNoTributeDownloads(!v), "span 3");
        downloadsGrid.checkbox("No Survivor Downloads", () -> s.get().getPreventDownloadSurvivors(), v -> s.get().setPreventDownloadSurvivors(v));
        downloadsGrid.checkbox("No Item Downloads", () -> s.get().getPreventDownloadItems(), v -> s.get().setPreventDownloadItems(v));
        downloadsGrid.checkbox("No Dino Downloads", () -> s.get().getPreventDownloadDinos(), v -> s.get().setPreventDownloadDinos(v));
        downloadsGrid.checkbox("Allow Foreigns Dino Downloads", () -> s.get().getCrossARKAllowForeignDinoDownloads(),
                v -> s.get().setCrossARKAllowForeignDinoDownloads(v), "skip 2");
        downloads.embed(downloadsGrid);
        root.section("Tribute Downloads Options", downloads);

        var uploads = stack();
        var uploadsGrid = SettingsForm.grid(3);
        uploadsGrid.checkbox("No Survivor Uploads", () -> s.get().getPreventUploadSurvivors(), v -> s.get().setPreventUploadSurvivors(v));
        uploadsGrid.checkbox("No Item Uploads", () -> s.get().getPreventUploadItems(), v -> s.get().setPreventUploadItems(v));
        uploadsGrid.checkbox("No Dino Uploads", () -> s.get().getPreventUploadDinos(), v -> s.get().setPreventUploadDinos(v));
        uploads.embed(uploadsGrid);
        var uploadSliders = sliders();
        slider(uploadSliders, "Max Tribute Dinos", "dinos", 0, 1000, 1,
                () -> num(s.get().getMaxTributeDinos(), 20), v -> s.get().setMaxTributeDinos(v.intValue()));
        slider(uploadSliders, "Max Tribute Items", "items", 0, 1000, 1,
                () -> num(s.get().getMaxTributeItems(), 50), v -> s.get().setMaxTributeItems(v.intValue()));
        uploads.embed(uploadSliders);
        root.section("Tribute Uploads Options", uploads);

        //cluster tribute options (sliders are in minutes, the ini is in seconds)
        var cluster = sliders();
        cluster.checkbox("No Transfer from Filtering", () -> configDto.getNoTransferFromFiltering(), v -> configDto.setNoTransferFromFiltering(v), "span 3");
        slider(cluster, "Override Survivor Upload Expiration", "minutes", 0, 43200, 1,
                () -> num(s.get().getTributeCharacterExpirationSeconds(), 0) / 60,
                v -> s.get().setTributeCharacterExpirationSeconds((int) Math.round(v * 60)));
        slider(cluster, "Override Item Upload Expiration", "minutes", 0, 43200, 1,
                () -> num(s.get().getTributeItemExpirationSeconds(), 86400) / 60,
                v -> s.get().setTributeItemExpirationSeconds((int) Math.round(v * 60)));
        slider(cluster, "Override Dino Upload Expiration", "minutes", 0, 43200, 1,
                () -> num(s.get().getTributeDinoExpirationSeconds(), 86400) / 60,
                v -> s.get().setTributeDinoExpirationSeconds((int) Math.round(v * 60)));
        slider(cluster, "Override Minimum Dino Re-upload Interval", "minutes", 0, 43200, 1,
                () -> num(s.get().getMinimumDinoReuploadInterval(), 0.0), v -> s.get().setMinimumDinoReuploadInterval(v));
        root.section("Cluster Tribute Options", cluster);
        //endregion

        //region PvP
        var pvpRespawn = sliders();
        pvpRespawn.checkbox("Increase PvP Respawn Interval", () -> g.get().getIncreasePvPRespawnInterval(),
                v -> g.get().setIncreasePvPRespawnInterval(v), "span 3");
        slider(pvpRespawn, "Interval Check Period", "seconds", 0, 3600, 1,
                () -> num(g.get().getIncreasePvPRespawnIntervalCheckPeriod(), 300.0), v -> g.get().setIncreasePvPRespawnIntervalCheckPeriod(v));
        slider(pvpRespawn, "Interval Multiplier:", "x", 0, 10, 0.01,
                () -> num(g.get().getIncreasePvPRespawnIntervalMultiplier(), 2.0), v -> g.get().setIncreasePvPRespawnIntervalMultiplier(v));
        slider(pvpRespawn, "Interval Base Amount:", "seconds", 0, 3600, 1,
                () -> num(g.get().getIncreasePvPRespawnIntervalBaseAmount(), 60.0), v -> g.get().setIncreasePvPRespawnIntervalBaseAmount(v));
        root.section("PvP Respawn Options", pvpRespawn);

        var pvpOffline = sliders();
        pvpOffline.checkbox("Prevent Offline PvP", () -> s.get().getPreventOfflinePvP(), v -> s.get().setPreventOfflinePvP(v), "span 3");
        slider(pvpOffline, "Logout Interval", "seconds", 0, 7200, 1,
                () -> num(s.get().getPreventOfflinePvPInterval(), 0.0), v -> s.get().setPreventOfflinePvPInterval(v));
        slider(pvpOffline, "Connection Invincible Interval", "seconds", 0, 300, 1,
                () -> num(g.get().getPreventOfflinePvPConnectionInvincibleInterval(), 5.0), v -> g.get().setPreventOfflinePvPConnectionInvincibleInterval(v));
        root.section("PvP Offline Options", pvpOffline);
        //endregion

        //region PvE schedule
        var schedule = new SettingsForm("wrap 5, fillx, insets 0", "[left]20[]rel[]30[]rel[grow]");
        schedule.checkbox("Enable PvE Schedule", () -> g.get().getAutoPvETimer(), v -> g.get().setAutoPvETimer(v), "span 5");
        schedule.checkbox("Use Server Time", () -> g.get().getAutoPvEUseSystemTime(), v -> g.get().setAutoPvEUseSystemTime(v));
        schedule.add(new JLabel("Start Time"));
        timeField(schedule, () -> g.get().getPveStartTimeHour(), v -> g.get().setPveStartTimeHour(v));
        schedule.add(new JLabel("Stop Time"));
        timeField(schedule, () -> g.get().getPveStopTimeHour(), v -> g.get().setPveStopTimeHour(v));
        root.section("PvE Schedule", schedule);
        //endregion

        //region tribes
        var tribes = sliders();
        slider(tribes, "Max Players in Tribe:", "players", 0, 500, 1,
                () -> num(g.get().getMaxNumberOfPlayersInTribe(), 0), v -> g.get().setMaxNumberOfPlayersInTribe(v.intValue()));
        slider(tribes, "Tribe Name Change Cooldown", "minutes", 0, 10080, 1,
                () -> num(s.get().getTribeNameChangeCooldown(), 15.0), v -> s.get().setTribeNameChangeCooldown(v));
        slider(tribes, "Tribe Slot Reuse Cooldown", "minutes", 0, 10080, 1,
                () -> num(g.get().getTribeSlotReuseCooldown(), 0.0), v -> g.get().setTribeSlotReuseCooldown(v));
        tribes.checkbox("Allow Tribe Alliances", () -> !Boolean.TRUE.equals(s.get().getPreventTribeAlliances()),
                v -> s.get().setPreventTribeAlliances(!v), "span 3");
        slider(tribes, "Max Alliances Per Tribe", "", 0, 100, 1,
                () -> num(g.get().getMaxAlliancesPerTribe(), 10), v -> g.get().setMaxAlliancesPerTribe(v.intValue()));
        slider(tribes, "Max Tribes Per Alliance", "", 0, 100, 1,
                () -> num(g.get().getMaxTribesPerAlliance(), 10), v -> g.get().setMaxTribesPerAlliance(v.intValue()));
        root.embed(tribes);

        var tribeWar = SettingsForm.grid(2);
        tribeWar.checkbox("Allow Tribe Warfare", () -> g.get().getPveAllowTribeWar(), v -> g.get().setPveAllowTribeWar(v));
        tribeWar.checkbox("Allow Cancelling Tribe Warfare", () -> g.get().getPveAllowTribeWarCancel(), v -> g.get().setPveAllowTribeWarCancel(v));
        root.section("PvE \"Tribe Warfare\" Options", tribeWar);
        //endregion

        //region custom recipes, diseases
        var recipes = sliders();
        recipes.checkbox("Allow Custom Recipes", () -> g.get().getAllowCustomRecipes(), v -> g.get().setAllowCustomRecipes(v), "span 3");
        slider(recipes, "Effectiveness Multiplier", "x", 0, 10, 0.01,
                () -> num(g.get().getCustomRecipeEffectivenessMultiplier(), 1.0), v -> g.get().setCustomRecipeEffectivenessMultiplier(v));
        slider(recipes, "Skill Multiplier", "x", 0, 10, 0.01,
                () -> num(g.get().getCustomRecipeSkillMultiplier(), 1.0), v -> g.get().setCustomRecipeSkillMultiplier(v));
        root.section("Custom Recipes Options", recipes);

        var diseases = SettingsForm.grid(2);
        diseases.checkboxInverted("Enable Diseases", () -> s.get().getPreventDiseases(), v -> s.get().setPreventDiseases(v));
        diseases.checkbox("Non Permanent Diseases", () -> s.get().getNonPermanentDiseases(), v -> s.get().setNonPermanentDiseases(v));
        root.section("Diseases", diseases);
        //endregion

        //region NPC network stasis: unchecked = values removed from the ini (null)
        var stasis = sliders();
        overrideNPCNetworkStasisCheckBox = new JCheckBox("Override NPC Network Stasis Range Scale");
        stasis.add(overrideNPCNetworkStasisCheckBox, "span 3");
        stasis.onReload(() -> overrideNPCNetworkStasisCheckBox.setSelected(s.get().getNPCNetworkStasisRangeScalePercentEnd() != null));
        Consumer<Object> writeStasis = stasis.binding(ignored -> updateNpcStasis());
        overrideNPCNetworkStasisCheckBox.addActionListener(e -> writeStasis.accept(null));
        npcStasisPlayerCountStartSlider = stasis.slider("Online Player Count Start", 0, 250, 1,
                () -> num(s.get().getNPCNetworkStasisRangeScalePlayerCountStart(), 0), v -> updateNpcStasis());
        stasis.add(new JLabel("players"));
        npcStasisPlayerCountEndSlider = stasis.slider("Online Player Count End", 0, 250, 1,
                () -> num(s.get().getNPCNetworkStasisRangeScalePlayerCountEnd(), 0), v -> updateNpcStasis());
        stasis.add(new JLabel("players"));
        npcStasisScaleMaximumSlider = stasis.slider("Scale Maximum", 0, 100, 1,
                () -> Math.round(num(s.get().getNPCNetworkStasisRangeScalePercentEnd(), 0.55) * 100), v -> updateNpcStasis());
        stasis.add(new JLabel("%"));
        root.section("NPC Network Stasis", stasis);
        //endregion

        //region misc
        var misc = sliders();
        slider(misc, "Oxygen Swim Speed Stat Multiplier", "x", 0, 10, 0.01,
                () -> num(s.get().getOxygenSwimSpeedStatMultiplier(), 1.0), v -> s.get().setOxygenSwimSpeedStatMultiplier(v));
        slider(misc, "Use Corpse Life Span Multiplier", "x", 0, 10, 0.01,
                () -> num(s.get().getUseCorpseLifeSpanMultiplier(), 1.0), v -> s.get().setUseCorpseLifeSpanMultiplier(v));
        slider(misc, "Global Powered Battery Durability", "x", 0, 100, 0.1,
                () -> num(g.get().getGlobalPoweredBatteryDurabilityDecreasePerSecond(), 3.0), v -> g.get().setGlobalPoweredBatteryDurabilityDecreasePerSecond(v));
        slider(misc, "Fuel Consumption Interval Multiplier", "x", 0, 10, 0.01,
                () -> num(g.get().getFuelConsumptionIntervalMultiplier(), 1.0), v -> g.get().setFuelConsumptionIntervalMultiplier(v));
        slider(misc, "Limit Non Player Dropped Item Range", "units", 0, 10000, 1,
                () -> num(g.get().getLimitNonPlayerDroppedItemsRange(), 0), v -> g.get().setLimitNonPlayerDroppedItemsRange(v.intValue()));
        slider(misc, "Limit Non Player Dropped Items Count", "items", 0, 10000, 1,
                () -> num(g.get().getLimitNonPlayerDroppedItemsCount(), 0), v -> g.get().setLimitNonPlayerDroppedItemsCount(v.intValue()));
        root.embed(misc);
        //endregion

        //region cryopod nerf
        var cryopod = sliders();
        cryopod.checkbox("Enable Cryopod Nerf", () -> s.get().getEnableCryopodNerf(), v -> s.get().setEnableCryopodNerf(v), "span 3");
        slider(cryopod, "Duration", "seconds", 0, 3600, 1,
                () -> num(s.get().getCryopodNerfDuration(), 0.0), v -> s.get().setCryopodNerfDuration(v));
        slider(cryopod, "Outgoing Damage Multiplier", "x", 0, 10, 0.01,
                () -> num(s.get().getCryopodNerfDamageMult(), 0.01), v -> s.get().setCryopodNerfDamageMult(v));
        slider(cryopod, "Incoming Damage Multipier Percent", "0%", 0, 100, 1,
                () -> num(s.get().getCryopodNerfIncomingDamageMultPercent(), 0.0) * 100, v -> s.get().setCryopodNerfIncomingDamageMultPercent(v / 100));
        root.section("Cryopod Options", cryopod);
        //endregion

        //region item stat clamps (unchecked = null = not written)
        var clamps = new SettingsForm("wrap 4, fillx, insets 0", "[left][grow,fill][left][grow,fill]");
        var warning = new JLabel("WARNING: This will permanently change the stats of any existing items so make sure to backup your current save before modifying and playing with the clamping values.");
        warning.setFont(warning.getFont().deriveFont(warning.getFont().getStyle() | Font.BOLD));
        clamps.add(warning, "span 4");
        clamp(clamps, "Generic Quality", () -> g.get().getItemStatClampsGenericQuality(), v -> g.get().setItemStatClampsGenericQuality(v));
        clamp(clamps, "Weight", () -> g.get().getItemStatClampsWeight(), v -> g.get().setItemStatClampsWeight(v));
        clamp(clamps, "Armor", () -> g.get().getItemStatClampsArmor(), v -> g.get().setItemStatClampsArmor(v));
        clamp(clamps, "Max Durability", () -> g.get().getItemStatClampsMaxDurability(), v -> g.get().setItemStatClampsMaxDurability(v));
        clamp(clamps, "Weapon Damage Percent", () -> g.get().getItemStatClampsWeaponDamagePercent(), v -> g.get().setItemStatClampsWeaponDamagePercent(v));
        clamp(clamps, "Weapon Clip Ammo", () -> g.get().getItemStatClampsWeaponClipAmmo(), v -> g.get().setItemStatClampsWeaponClipAmmo(v));
        clamp(clamps, "Hypo Insulation", () -> g.get().getItemStatClampsHypoInsulation(), v -> g.get().setItemStatClampsHypoInsulation(v));
        clamp(clamps, "Hyper Insulation", () -> g.get().getItemStatClampsHyperInsulation(), v -> g.get().setItemStatClampsHyperInsulation(v));
        root.section("Item Stat Clamps", clamps);
        //endregion

        setContent(root);
    }

    //region helpers
    private static double num(Number value, double defaultValue) {
        return value == null ? defaultValue : value.doubleValue();
    }

    /** "Label | slider | unit" rows. */
    private static SettingsForm sliders() {
        return new SettingsForm("wrap 3, fillx, insets 0", "[left][grow,fill][left]");
    }

    /** Vertical stack of nested forms, used inside a titled section. */
    private static SettingsForm stack() {
        return new SettingsForm("wrap 1, fillx, insets 0", "[grow,fill]");
    }

    private static void slider(SettingsForm form, String label, String unit, Number min, Number max, Number step,
                               Supplier<? extends Number> getter, Consumer<Double> setter) {
        form.slider(label, min, max, step, getter, setter);
        form.add(new JLabel(unit));
    }

    /** the time fields show HH:mm, the ini stores the hour of the day as a decimal number */
    private static void timeField(SettingsForm form, Supplier<Double> getter, Consumer<Double> setter) {
        var field = new TimeField();
        form.onReload(() -> {
            var totalMinutes = (int) Math.round(num(getter.get(), 0) * 60);
            field.setText(String.format("%02d:%02d", totalMinutes / 60, totalMinutes % 60));
        });
        Consumer<Double> write = form.binding(setter);
        field.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            var match = TIME_PATTERN.matcher(text.trim());
            if (match.matches()) {
                write.accept(Integer.parseInt(match.group(1)) + Integer.parseInt(match.group(2)) / 60.0);
            }
        }));
        form.add(field);
    }

    private void clamp(SettingsForm form, String text, Supplier<Integer> getter, Consumer<Integer> setter) {
        var checkBox = new JCheckBox(text);
        var slider = new SliderWithText();
        slider.set(0, 65535, 1);
        form.onReload(() -> {
            var value = getter.get();
            checkBox.setSelected(value != null);
            slider.setValue(value == null ? 0 : value);
        });
        Consumer<Integer> write = form.binding(setter);
        slider.addChangeListener(v -> {
            if (checkBox.isSelected()) write.accept(v.intValue());
        });
        Consumer<Boolean> writeChecked = form.binding(checked -> {
            setter.accept(checked ? slider.getValue().intValue() : null);
            //ClampItemStats is required by the game for the ItemStatClamps to be applied
            var game = g.get();
            s.get().setClampItemStats(
                    Stream.of(
                            game.getItemStatClampsGenericQuality(), game.getItemStatClampsWeight(),
                            game.getItemStatClampsArmor(), game.getItemStatClampsMaxDurability(),
                            game.getItemStatClampsWeaponDamagePercent(), game.getItemStatClampsWeaponClipAmmo(),
                            game.getItemStatClampsHypoInsulation(), game.getItemStatClampsHyperInsulation()
                    ).anyMatch(Objects::nonNull)
            );
        });
        checkBox.addActionListener(e -> writeChecked.accept(checkBox.isSelected()));
        form.add(checkBox);
        form.add(slider, "growx");
    }

    private void updateNpcStasis() {
        var server = s.get();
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
}
