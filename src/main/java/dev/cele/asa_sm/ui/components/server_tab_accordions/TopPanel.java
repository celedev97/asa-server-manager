package dev.cele.asa_sm.ui.components.server_tab_accordions;

import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.ui.components.ServerTab;
import dev.cele.asa_sm.ui.listeners.SimpleDocumentListener;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class TopPanel extends JPanel {
    private final JLabel guidLabel = new JLabel("{GUID-GUID-GUID}");
    private final JButton findButton = new JButton("Find");
    private final JButton importExportButton = new JButton("Import/Export");
    private final JTextField profileNameField = new JTextField();
    public final JButton saveButton = new JButton("Save");
    public final JButton openInstallLocationButton = new JButton("Open Install Location");
    public final JLabel installedVersionLabel = new JLabel("00.0");

    public final JButton startButton = new JButton("Start");
    private final JButton rconButton = new JButton("RCON");

    public final JButton installVerifyButton = new JButton("Install");
    public final JLabel installedLocationLabel = new JLabel("servers/{GUID}");

    private final AsaServerConfigDto configDto;

    public TopPanel(AsaServerConfigDto configDto) {
        super(new MigLayout("insets 5, gap 5", "[left][grow,fill][fill][fill][fill]"));
        this.configDto = configDto;

        findButton.setEnabled(false);
        importExportButton.setEnabled(false);
        rconButton.setEnabled(false);

        add(new JLabel("Profile ID:"));
        add(guidLabel, "span 2");
        add(findButton);
        add(importExportButton, "wrap");

        add(new JLabel("Profile Name:"));
        add(profileNameField, "span 2, growx");
        add(saveButton, "span 2, wrap");

        add(new JLabel("Installed Location:"));
        add(installedLocationLabel, "span 2");
        add(openInstallLocationButton, "span 2, wrap");

        add(new JLabel("Installed Version:"));
        add(installedVersionLabel);
        add(installVerifyButton);
        add(startButton);
        add(rconButton);

        SwingUtilities.invokeLater(this::initAfter);
    }

    public void initAfter() {
        var serverTab = ((ServerTab) SwingUtilities.getAncestorOfClass(ServerTab.class, this));

        guidLabel.setText(configDto.getGuid());

        profileNameField.setText(configDto.getProfileName());
        profileNameField.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            configDto.setProfileName(text);
        }));

        saveButton.addActionListener(e -> {
            serverTab.save();
        });

        startButton.addActionListener(e -> {
            serverTab.startServer();
        });

        installVerifyButton.addActionListener(e -> {
            serverTab.install();
        });

        openInstallLocationButton.addActionListener(e -> {
            try {
                Desktop.getDesktop().open(configDto.getServerPath().toFile());
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

    }
}
