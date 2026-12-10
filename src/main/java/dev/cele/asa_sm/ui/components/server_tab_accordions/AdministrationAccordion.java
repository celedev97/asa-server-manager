package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.Const;
import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.ini.game_user_settings.ServerSettings;
import dev.cele.asa_sm.ui.components.AccordionPanel;
import dev.cele.asa_sm.ui.components.forms.AutoCompleteField;
import dev.cele.asa_sm.ui.components.forms.NumberField;
import dev.cele.asa_sm.ui.components.forms.SettingsForm;
import dev.cele.asa_sm.ui.components.forms.SliderWithText;
import dev.cele.asa_sm.ui.frames.ModsDialog;
import dev.cele.asa_sm.ui.listeners.SimpleDocumentListener;
import net.miginfocom.swing.MigLayout;
import org.apache.commons.lang3.StringUtils;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class AdministrationAccordion extends AccordionPanel {
    private static final int SECONDS_TO_DAYS = 60 * 60 * 24;
    private static final int SECONDS_TO_HOURS = 60 * 60;

    //used by ModsDialog
    public JTextField modIDsField;

    private final AsaServerConfigDto configDto;

    private JCheckBox platformPCCheckbox;
    private JCheckBox platformPS5Checkbox;
    private JCheckBox platformXSXCheckbox;
    private JCheckBox platformWinGDKCheckbox;
    private JCheckBox enableAllPlatformsCheckBox;

    public AdministrationAccordion(AsaServerConfigDto configDto) {
        super("Administration", true);
        this.configDto = configDto;

        Supplier<ServerSettings> s = () -> configDto.getGameUserSettingsINI().getServerSettings();

        var main = new SettingsForm("wrap 1, fillx, insets 0", "[grow,fill]");
        main.section("Name and Passwords", namesAndPasswords());
        main.section("Networking", networking());
        main.section("RCON", rcon());
        main.section("Maps and Mods", mapsAndMods());
        main.section("Saves", saves(s));
        main.section("Message of The Day", motd());
        main.section("Extinction Event", extinctionEvent(s));
        main.section("Server Options", serverOptions(s));
        main.section("Bad Word Filter", badWordFilter(s));
        main.section("Server Log Options", serverLogOptions(s));
        main.section("Command Line", commandLine());

        setContent(main);
    }

    // region sections

    private SettingsForm namesAndPasswords() {
        var form = new SettingsForm("wrap 7, fillx, insets 0", "[left][grow,fill][left][grow,fill][left][grow,fill][left]");

        form.add(new JLabel("Server Name:"));
        var lengthLabel = new JLabel("0");
        var nameField = textField(form, configDto::getServerName, configDto::setServerName);
        nameField.getDocument().addDocumentListener(new SimpleDocumentListener(text -> lengthLabel.setText(String.valueOf(text.length()))));
        form.onReload(() -> lengthLabel.setText(String.valueOf(nameField.getText().length())));
        form.add(nameField, "span 4, growx");
        form.add(new JLabel("Length:"));
        form.add(lengthLabel);

        form.add(new JLabel("Server Password:"));
        form.add(passwordField(form, configDto::getServerPassword, text -> {
            configDto.setServerPassword(text);
            configDto.getGameUserSettingsINI().getServerSettings().setServerPassword(text);
        }), "growx");
        form.add(new JLabel("Admin Password:"));
        form.add(passwordField(form, configDto::getServerAdminPassword, text -> {
            configDto.setServerAdminPassword(text);
            configDto.getGameUserSettingsINI().getServerSettings().setServerAdminPassword(text);
        }), "growx");
        form.add(new JLabel("Spectator Password:"));
        form.add(passwordField(form, configDto::getServerSpectatorPassword, text -> {
            configDto.setServerSpectatorPassword(text);
            configDto.getGameUserSettingsINI().getServerSettings().setSpectatorPassword(text);
        }), "growx, span 2");
        return form;
    }

    private SettingsForm networking() {
        var form = new SettingsForm("wrap 6, fillx, insets 0", "[left][grow,fill][left][grow,fill][left][grow,fill]");

        var peerPortField = new NumberField();
        peerPortField.setEditable(false);

        form.number("Server Port:", true, configDto::getServerPort, val -> {
            configDto.setServerPort(val.intValue());
            peerPortField.setNumber(val.intValue() + 1);
        });
        form.addLabeled("Peer Port:", peerPortField);
        form.onReload(() -> peerPortField.setNumber(configDto.getServerPort() + 1));
        form.number("Query Port:", true, configDto::getServerQueryPort, val -> configDto.setServerQueryPort(val.intValue()));
        return form;
    }

    private SettingsForm rcon() {
        var form = new SettingsForm("wrap 4, fillx, insets 0", "[left][grow,fill][left][grow,fill]");
        form.checkbox("RCON Enabled", configDto::getRconEnabled, configDto::setRconEnabled, "span 4");
        form.number("RCON Port:", true, configDto::getRconPort, val -> configDto.setRconPort(val.intValue()));
        form.number("RCON Server Log Buffer:", true, configDto::getRconServerLogBuffer, val -> configDto.setRconServerLogBuffer(val.intValue()));
        return form;
    }

    private SettingsForm mapsAndMods() {
        var form = new SettingsForm("wrap 3, fillx, insets 0", "[left][grow,fill][]");

        form.add(new JLabel("Map Name or Mod Map Path:"));
        form.add(bindText(form, new AutoCompleteField(), configDto::getMap, configDto::setMap), "span 2, growx");

        form.add(new JLabel("Mod IDs:"));
        var write = form.binding(configDto::setModIds);
        modIDsField = new JTextField();
        form.onReload(() -> modIDsField.setText(String.join(",", configDto.getModIds())));
        modIDsField.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            //check if the text is all numbers and commas, if not replace all non numbers and commas with nothing
            if (!text.matches("[0-9,]*")) {
                var correctedText = text.replaceAll("[^0-9,]", "");
                SwingUtilities.invokeLater(() -> modIDsField.setText(correctedText));
                return;
            }
            write.accept(text);
        }));
        form.add(modIDsField, "growx");

        var modSearchButton = new JButton("🔍");
        modSearchButton.addActionListener(e -> {
            //get jframe ancestor
            JFrame frame = (JFrame) SwingUtilities.getAncestorOfClass(JFrame.class, this);
            //open mod search dialog
            ModsDialog modsDialog = new ModsDialog(frame, configDto, this);
            modsDialog.setVisible(true);
        });
        form.add(modSearchButton);
        return form;
    }

    private SettingsForm saves(Supplier<ServerSettings> s) {
        var form = new SettingsForm("wrap 5, fillx, insets 0", "[left][grow,fill][left][][]");

        form.add(new JLabel("Auto Save Period"));
        form.add(slider(form, 1, 720, 0.5, () -> s.get().getAutoSavePeriodMinutes(),
                mins -> s.get().setAutoSavePeriodMinutes(mins.doubleValue())), "growx");
        form.add(new JLabel("minutes"));
        var backupNowButton = new JButton("Backup Now");
        backupNowButton.setEnabled(false);
        form.add(backupNowButton, "growx");
        var restoreButton = new JButton("Restore");
        restoreButton.setEnabled(false);
        form.add(restoreButton, "growx");

        form.add(new JLabel("Backup Quantity"));
        form.add(slider(form, 0, 20, 1, configDto::getMaxBackupQuantity,
                val -> configDto.setMaxBackupQuantity(val.intValue())), "span 4, growx");
        return form;
    }

    private SettingsForm motd() {
        var form = new SettingsForm("wrap 3, fillx, insets 0", "[left][grow,fill][left]");

        var counters = new JPanel(new MigLayout("insets 0", "[]10[]"));
        var linesLabel = new JLabel("0");
        var lengthLabel = new JLabel("0");
        counters.add(new JLabel("Lines: "));
        counters.add(linesLabel);
        counters.add(new JLabel("Length: "));
        counters.add(lengthLabel);
        form.add(counters, "span, growx");

        var area = bindText(form, new JTextArea(),
                () -> configDto.getGameUserSettingsINI().getMessageOfTheDay().getMessage(),
                text -> configDto.getGameUserSettingsINI().getMessageOfTheDay().setMessage(text));
        Runnable updateCounters = () -> {
            linesLabel.setText(String.valueOf(area.getLineCount()));
            lengthLabel.setText(String.valueOf(area.getText().length()));
        };
        area.getDocument().addDocumentListener(new SimpleDocumentListener(text -> updateCounters.run()));
        form.onReload(updateCounters);
        form.add(area, "span, growx, hmin 50");

        form.add(new JLabel("Duration"));
        form.add(slider(form, 1, 60, 1, () -> configDto.getGameUserSettingsINI().getMessageOfTheDay().getDuration(),
                number -> configDto.getGameUserSettingsINI().getMessageOfTheDay().setDuration(number.intValue())), "growx");
        form.add(new JLabel("seconds"));
        return form;
    }

    private SettingsForm extinctionEvent(Supplier<ServerSettings> s) {
        var form = new SettingsForm("wrap 2, fillx, insets 0", "[left][grow,fill]");

        //interval in days; written only while the event is enabled (0 means disabled)
        var intervalSlider = slider(form, 1, 1000, 1,
                () -> s.get().getExtinctionEventTimeInterval() == 0 ? 1 : s.get().getExtinctionEventTimeInterval() / SECONDS_TO_DAYS,
                number -> {
                    if (s.get().getExtinctionEventTimeInterval() != 0L)
                        s.get().setExtinctionEventTimeInterval(number.longValue() * SECONDS_TO_DAYS);
                });
        form.checkbox("Enable Extinction Event",
                () -> s.get().getExtinctionEventTimeInterval() != 0L,
                selected -> s.get().setExtinctionEventTimeInterval(
                        selected ? intervalSlider.getValue().longValue() * SECONDS_TO_DAYS : 0L),
                "span 2");
        form.addLabeled("Time Interval", intervalSlider);
        return form;
    }

    private SettingsForm serverOptions(Supplier<ServerSettings> s) {
        var options = new SettingsForm("wrap 1, fillx, insets 0", "[grow,fill]");
        options.embed(playersAndIdle());
        options.embed(urlsAndPlatforms(s));
        options.embed(checkboxes(s));
        options.embed(clusterDirectory());
        return options;
    }

    private SettingsForm playersAndIdle() {
        var form = new SettingsForm("wrap 4, fillx, insets 0", "[left][grow,fill][left][grow,fill]");
        form.add(new JLabel("Max Players"));
        form.add(slider(form, 1, 250, 1, configDto::getServerMaxPlayers, number -> configDto.setServerMaxPlayers(number.intValue())), "growx");
        form.checkbox("Enable Idle Timeout", configDto::getEnableIdlePlayerKick, configDto::setEnableIdlePlayerKick);
        form.add(slider(form, 1, 7200, 1,
                () -> configDto.getGameUserSettingsINI().getServerSettings().getKickIdlePlayersPeriod(),
                number -> configDto.getGameUserSettingsINI().getServerSettings().setKickIdlePlayersPeriod(number.doubleValue())), "growx");
        return form;
    }

    private SettingsForm urlsAndPlatforms(Supplier<ServerSettings> s) {
        var form = new SettingsForm("wrap 2, fillx, insets 0", "[left][grow,fill]");

        urlRow(form, "Use Ban List URL", "http://arkdedicated.com/banlist.txt",
                () -> s.get().getBanListURL(), url -> s.get().setBanListURL(url));
        urlRow(form, "Use Dynamic Config URL", "http://arkdedicated.com/DynamicConfig.json",
                () -> s.get().getCustomDynamicConfigUrl(), url -> s.get().setCustomDynamicConfigUrl(url));
        urlRow(form, "Use Custom Live Tuning URL", "http://arkdedicated.com/DefaultOverloads.json",
                () -> s.get().getCustomLiveTuningUrl(), url -> s.get().setCustomLiveTuningUrl(url));

        //List of currently supported language codes: ca, cs, da, de, en, es, eu, fi, fr, hu, it, ja, ka, ko, nl, pl, pt_BR, ru, sv, th, tr, zh, zh-Hans-CN, zh-TW
        var langs = List.of("", "en", "ca", "cs", "da", "de", "es", "eu", "fi", "fr", "hu", "it", "ja", "ka", "ko", "nl", "pl", "pt_BR", "ru", "sv", "th", "tr", "zh", "zh-Hans-CN", "zh-TW");
        form.combo("Server Language", langs.toArray(new String[0]),
                () -> langs.stream().filter(it -> it.equals(configDto.getCulture())).findFirst().orElse(""),
                lang -> configDto.setCulture(lang));

        form.add(new JLabel("Server Platforms"));
        form.add(platforms(form), "growx");

        form.text("Public IP for Epic (crossplay)", configDto::getPublicIPForEpic,
                text -> configDto.setPublicIPForEpic(StringUtils.isBlank(text) ? null : text.trim()));
        return form;
    }

    /** A checkbox that enables an URL (with a default value) followed by the text field holding it. */
    private void urlRow(SettingsForm form, String text, String defaultUrl, Supplier<String> getter, Consumer<String> setter) {
        form.checkbox(text, () -> !StringUtils.isEmpty(getter.get()), selected -> setter.accept(selected ? defaultUrl : null));
        form.add(textField(form, getter, url -> setter.accept(StringUtils.isEmpty(url) ? null : url)), "growx");
    }

    private JPanel platforms(SettingsForm form) {
        var panel = SettingsForm.grid(5);
        enableAllPlatformsCheckBox = new JCheckBox("Enable All");
        platformPCCheckbox = new JCheckBox("PC ");
        platformPS5Checkbox = new JCheckBox("PS5");
        platformXSXCheckbox = new JCheckBox("XSX");
        platformWinGDKCheckbox = new JCheckBox("WINGDK");
        panel.add(enableAllPlatformsCheckBox);
        panel.add(platformPCCheckbox);
        panel.add(platformPS5Checkbox);
        panel.add(platformXSXCheckbox);
        panel.add(platformWinGDKCheckbox);

        form.onReload(() -> {
            String platform = configDto.getServerPlatform() == null ? "ALL" : configDto.getServerPlatform();
            boolean all = platform.equals("ALL");
            var initialPlatforms = Arrays.asList(platform.split("\\+"));
            platformPCCheckbox.setSelected(all || initialPlatforms.contains("PC"));
            platformPS5Checkbox.setSelected(all || initialPlatforms.contains("PS5"));
            platformXSXCheckbox.setSelected(all || initialPlatforms.contains("XSX"));
            platformWinGDKCheckbox.setSelected(all || initialPlatforms.contains("WINGDK"));
            enableAllPlatformsCheckBox.setSelected(all);
        });

        for (var checkBox : List.of(platformPCCheckbox, platformPS5Checkbox, platformXSXCheckbox, platformWinGDKCheckbox)) {
            checkBox.addActionListener(e -> {
                // at least one platform must stay enabled
                if (!platformPCCheckbox.isSelected() && !platformPS5Checkbox.isSelected()
                        && !platformXSXCheckbox.isSelected() && !platformWinGDKCheckbox.isSelected()) {
                    checkBox.setSelected(true);
                }
                updateServerPlatform();
            });
        }

        enableAllPlatformsCheckBox.addActionListener(e -> {
            if (enableAllPlatformsCheckBox.isSelected()) {
                platformPCCheckbox.setSelected(true);
                platformPS5Checkbox.setSelected(true);
                platformXSXCheckbox.setSelected(true);
                platformWinGDKCheckbox.setSelected(true);
            } else {
                // "Enable All" can only be turned off by unchecking a single platform
                enableAllPlatformsCheckBox.setSelected(true);
            }
            updateServerPlatform();
        });
        return panel;
    }

    private void updateServerPlatform() {
        var platforms = new ArrayList<String>();
        if (platformPCCheckbox.isSelected()) platforms.add("PC");
        if (platformPS5Checkbox.isSelected()) platforms.add("PS5");
        if (platformXSXCheckbox.isSelected()) platforms.add("XSX");
        if (platformWinGDKCheckbox.isSelected()) platforms.add("WINGDK");

        boolean all = platforms.size() == 4;
        enableAllPlatformsCheckBox.setSelected(all);
        configDto.setServerPlatform(all ? "ALL" : String.join("+", platforms));
    }

    private SettingsForm checkboxes(Supplier<ServerSettings> s) {
        var form = SettingsForm.grid(2);

        // left column
        form.checkbox("Disable Valve Anti-Cheat System (VAC)", configDto::getVacDisabled, configDto::setVacDisabled, "cell 0 0");
        form.checkbox("Enable BattleEye Anti-Cheat System", configDto::getBattlEye, configDto::setBattlEye, "cell 0 1");
        form.checkbox("Disable Player-Move-Physics Optimization", configDto::getDisablePlayerMovePhysicsOptimization,
                configDto::setDisablePlayerMovePhysicsOptimization, "cell 0 2");
        //not bound in the original form (the binding was commented out)
        form.add(new JCheckBox("Output Server Log to Server Console"), "cell 0 3");
        form.checkbox("No Hang Detection", configDto::getDisableHangDetection, configDto::setDisableHangDetection, "cell 0 4");
        form.checkbox("No Dinos", configDto::getDisableDinos, configDto::setDisableDinos, "cell 0 5");
        form.checkbox("Allow Shared Connections", () -> s.get().getAllowSharedConnections(),
                v -> s.get().setAllowSharedConnections(v), "cell 0 6");
        form.checkbox("Creature Upload Issue Protection", configDto::getCreatureUploadIssueProtection,
                configDto::setCreatureUploadIssueProtection, "cell 0 7");
        form.checkbox("Additional Dupe Protection", configDto::getAdditionalDupeProtection,
                configDto::setAdditionalDupeProtection, "cell 0 8");
        form.checkbox("Secure Item/Dino Spawning Rules", configDto::getSecureItemDinoSpawnRules,
                configDto::setSecureItemDinoSpawnRules, "cell 0 9");
        form.checkbox("Force Respawn Dinos on Startup (Cause Lag after Ready when repopulating)", configDto::getForceRespawnDinos,
                configDto::setForceRespawnDinos, "cell 0 10");

        // right column
        form.checkbox("Disable Anti-SpeedHack Detection", configDto::getAntiSpeedHackDisabled,
                configDto::setAntiSpeedHackDisabled, "cell 1 0");
        form.checkbox("No Under Mesh Checking", configDto::getNoUnderMeshChecking, configDto::setNoUnderMeshChecking, "cell 1 2");
        form.checkbox("No Under Mesh Killing", configDto::getNoUnderMeshKilling, configDto::setNoUnderMeshKilling, "cell 1 3");
        form.checkbox("Stasis Keep Controller", configDto::getStasisKeepControllers, configDto::setStasisKeepControllers, "cell 1 5");
        form.checkbox("Structure Memory Optimization", configDto::getStructureMemoryOptimizations,
                configDto::setStructureMemoryOptimizations, "cell 1 6");
        form.checkbox("Structure Stasis Grid", configDto::getUseStructureStasisGrid, configDto::setUseStructureStasisGrid, "cell 1 7");

        // auto force respawn, full width
        //interval in hours; written only while the auto respawn is enabled (0 means disabled)
        var respawnSlider = slider(form, 1, 720, 1,
                () -> s.get().getServerAutoForceRespawnWildDinosInterval() == 0f
                        ? 24
                        : s.get().getServerAutoForceRespawnWildDinosInterval() / SECONDS_TO_HOURS,
                number -> {
                    if (s.get().getServerAutoForceRespawnWildDinosInterval() != 0f)
                        s.get().setServerAutoForceRespawnWildDinosInterval(number.floatValue() * SECONDS_TO_HOURS);
                });
        form.checkbox("Enable Auto Force Respawn Dinos",
                () -> s.get().getServerAutoForceRespawnWildDinosInterval() != 0L,
                selected -> s.get().setServerAutoForceRespawnWildDinosInterval(
                        selected ? respawnSlider.getValue().floatValue() * SECONDS_TO_HOURS : 0f),
                "cell 0 11 2 1");
        form.add(respawnSlider, "cell 0 12 2 1, growx");
        return form;
    }

    private SettingsForm clusterDirectory() {
        var form = new SettingsForm("wrap 3, fillx, insets 0", "[left][grow,fill][left]");

        form.add(new JLabel("Alternate Directory Save Name"));
        //not bound in the original form
        form.add(new JTextField(), "growx");
        form.add(new JLabel("(Optional)"));

        form.add(new JLabel("NOTE: Alternate Directory is usually used for advanced cluster setup, don't use it unless you know what you're doing"), "span 3");

        form.add(new JLabel("Cross-Ark Data Cluster ID:"));
        form.add(textField(form, configDto::getClusterId, text -> configDto.setClusterId(StringUtils.isBlank(text) ? null : text.trim())), "growx");
        //the override directory is shared between all the servers managed by this app
        form.checkbox("Cluster Directory Override",
                () -> !StringUtils.isEmpty(configDto.getClusterDirOverride()),
                selected -> configDto.setClusterDirOverride(
                        selected ? Const.DATA_DIR.resolve("cluster").toAbsolutePath().toString() : null));
        return form;
    }

    private SettingsForm badWordFilter(Supplier<ServerSettings> s) {
        var form = SettingsForm.labeled();
        form.text("Bad Word Filter URL:", () -> s.get().getBadWordListURL(),
                url -> s.get().setBadWordListURL(StringUtils.isEmpty(url) ? null : url));
        form.text("Bad Word Whitelist URL:", () -> s.get().getBadWordWhiteListURL(),
                url -> s.get().setBadWordWhiteListURL(StringUtils.isEmpty(url) ? null : url));

        var filters = SettingsForm.grid(3);
        filters.checkbox("Filter Tribe Names", () -> s.get().getFilterTribeNames(), v -> s.get().setFilterTribeNames(v));
        filters.checkbox("Filter Character Names", () -> s.get().getFilterCharacterNames(), v -> s.get().setFilterCharacterNames(v));
        filters.checkbox("Filter Chat", () -> s.get().getFilterChat(), v -> s.get().setFilterChat(v));
        form.embed(filters);
        return form;
    }

    private SettingsForm serverLogOptions(Supplier<ServerSettings> s) {
        var form = SettingsForm.grid(2);
        // left column
        form.checkbox("Enable Server Admin Logs", configDto::getServerGameLog, configDto::setServerGameLog, "cell 0 0");
        form.checkbox("Server Admin Logs Include Tribe Logs", configDto::getServerGameLogIncludeTribeLogs,
                configDto::setServerGameLogIncludeTribeLogs, "cell 0 1");
        form.checkbox("Server RCON Output Tribe Logs", configDto::getServerRCONOutputTribeLogs,
                configDto::setServerRCONOutputTribeLogs, "cell 0 2");
        form.checkbox("Allow Hide Damage Source From Logs", () -> s.get().getAllowHideDamageSourceFromLogs(),
                v -> s.get().setAllowHideDamageSourceFromLogs(v), "cell 0 3");
        // right column
        form.checkbox("Log Admin Commands To Chat (public)", () -> s.get().getAdminLogging(),
                v -> s.get().setAdminLogging(v), "cell 1 1");
        form.checkbox("Log Admin Commands To Chat (administrators only)", configDto::getAdminLogsToAdminChat,
                configDto::setAdminLogsToAdminChat, "cell 1 2");
        form.checkbox("Tribe Logs Destroyed Enemy Structure", () -> s.get().getTribeLogDestroyedEnemyStructures(),
                v -> s.get().setTribeLogDestroyedEnemyStructures(v), "cell 1 3");
        return form;
    }

    private SettingsForm commandLine() {
        var form = SettingsForm.labeled();
        form.text("Additional Server Args:", configDto::getAdditionalServerArgs, configDto::setAdditionalServerArgs);

        var previewCommandButton = new JButton("Preview Command");
        previewCommandButton.addActionListener(e -> {
            //get jframe ancestor
            JFrame frame = (JFrame) SwingUtilities.getAncestorOfClass(JFrame.class, this);
            //get command
            var command = configDto.getCommand();
            //show dialog
            JOptionPane.showMessageDialog(frame,
                    String.join("\r\n", command) + "\r\n" + configDto.getAdditionalServerArgs(),
                    "Command",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
        form.add(previewCommandButton, "span, growx");
        return form;
    }

    // endregion

    // region unlabeled bound fields (SettingsForm only offers labeled ones)

    private static String nz(String value) {
        return value == null ? "" : value;
    }

    private static <T extends JTextComponent> T bindText(SettingsForm form, T field, Supplier<String> getter, Consumer<String> setter) {
        var write = form.binding(setter);
        form.onReload(() -> field.setText(nz(getter.get())));
        field.getDocument().addDocumentListener(new SimpleDocumentListener(write::accept));
        return field;
    }

    private static JTextField textField(SettingsForm form, Supplier<String> getter, Consumer<String> setter) {
        return bindText(form, new JTextField(), getter, setter);
    }

    private static JPasswordField passwordField(SettingsForm form, Supplier<String> getter, Consumer<String> setter) {
        var field = bindText(form, new JPasswordField(), getter, setter);
        field.putClientProperty("PasswordField.showRevealButton", true);
        return field;
    }

    /** A slider with its number field; {@code setter} may be null when the value is not written back. */
    private static SliderWithText slider(SettingsForm form, Number min, Number max, Number step,
                                         Supplier<? extends Number> getter, Consumer<Number> setter) {
        var slider = new SliderWithText();
        slider.set(min, max, step);
        form.onReload(() -> {
            var value = getter.get();
            slider.setValue(value == null ? min : value);
        });
        if (setter != null) {
            slider.addChangeListener(form.binding(setter));
        }
        return slider;
    }

    // endregion
}
