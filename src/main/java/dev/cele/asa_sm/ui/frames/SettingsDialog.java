package dev.cele.asa_sm.ui.frames;

import com.fasterxml.jackson.databind.ObjectMapper;
import dev.cele.asa_sm.Const;
import dev.cele.asa_sm.config.SpringApplicationContext;
import dev.cele.asa_sm.services.SettingsService;
import dev.cele.asa_sm.services.UpdateService;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import net.miginfocom.swing.MigLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SettingsDialog extends JDialog {
    private final JButton buttonSave = new JButton("Save");
    private final JButton buttonCancel = new JButton("Cancel");
    private final JComboBox<Theme> themeComboBox = new JComboBox<>();
    private final JButton buttonApply = new JButton("Apply");
    private final JCheckBox autoUpdateCheckBox = new JCheckBox("Automatically notify me of available updates");
    private final JButton checkUpdatesButton = new JButton("Check now");
    private final JPanel contentPane = buildContent();

    private final SettingsService settingsService = SpringApplicationContext.autoWire(SettingsService.class);
    private final ObjectMapper objectMapper = SpringApplicationContext.autoWire(ObjectMapper.class);

    @SneakyThrows
    public SettingsDialog(JFrame parent) {
        super(parent, "Settings", true);

        setContentPane(contentPane);
        getRootPane().setDefaultButton(buttonSave);

        buttonApply.addActionListener(e -> save());
        buttonSave.addActionListener(e -> {
            save();
            dispose();
        });
        buttonCancel.addActionListener(e -> cancel());

        autoUpdateCheckBox.setSelected(Boolean.TRUE.equals(settingsService.getSettings().getAutoUpdate()));
        checkUpdatesButton.addActionListener(e ->
                SpringApplicationContext.autoWire(UpdateService.class).checkForUpdatesManual(this));

        //getting themes from classpath in folder dev/cele/asa_sm/ui/themes

        var resolver = new PathMatchingResourcePatternResolver(getClass().getClassLoader());
        var resources = resolver.getResources("classpath:/dev/cele/asa_sm/themes/*.theme.json");

        for (var resource : resources) {
            //save path only as /dev/cele/asa_sm/themes/stuff.theme.json
            var path = resource.getURL().toString();
            path = "classpath:" + path.substring(path.indexOf("/dev/cele/asa_sm/themes/"));

            var theme = new Theme();

            theme.setPath(path);

            try {
                var themeJson = SpringApplicationContext.autoWire(ObjectMapper.class).readTree(
                        getClass().getClassLoader().getResourceAsStream(path)
                );
                theme.setName(themeJson.get("name").asText());
            } catch (Exception e) {
                theme.setName(
                        StringUtils.capitalize(
                                path.substring(path.lastIndexOf("/") + 1).replace(".theme.json", "")
                        )
                );
            }

            themeComboBox.addItem(theme);
        }

        //adding manual themes from the themes folder
        if (Const.THEME_DIR.toFile().exists() && Const.THEME_DIR.toFile().isDirectory()) {
            for (var file : Const.THEME_DIR.toFile().listFiles()) {
                if (file.getName().endsWith(".theme.json")) {
                    var theme = objectMapper.readValue(file, Theme.class);
                    theme.setPath(file.getAbsolutePath());
                    theme.setName(file.getName());
                    themeComboBox.addItem(theme);
                }
            }
        }

        //set selected theme
        var selectedTheme = settingsService.getSettings().getTheme();
        for (int i = 0; i < themeComboBox.getItemCount(); i++) {
            var theme = themeComboBox.getItemAt(i);
            if (theme.getPath().equals(selectedTheme)) {
                themeComboBox.setSelectedIndex(i);
                break;
            }
        }

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                cancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(
                e -> cancel(),
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT
        );


        setMinimumSize(new Dimension(350, 200));
        pack();
        setLocationRelativeTo(parent);
    }

    private void save() {
        settingsService.getSettings().setTheme(((Theme) themeComboBox.getSelectedItem()).getPath());
        settingsService.getSettings().setAutoUpdate(autoUpdateCheckBox.isSelected());

        settingsService.save();
    }

    private void cancel() {
        dispose();
    }

    private JPanel buildContent() {
        var content = new JPanel(new MigLayout("insets 10, fill, wrap 1", "[grow,fill]", "[grow,fill][]"));

        var themePanel = new JPanel(new MigLayout("insets 0, wrap 2", "[left][grow,fill]", "[]"));
        themePanel.add(new JLabel("Theme"));
        themePanel.add(themeComboBox, "growx");

        var updatesPanel = new JPanel(new MigLayout("insets 0, wrap 2", "[left][grow]", "[]"));
        updatesPanel.setBorder(BorderFactory.createTitledBorder("Updates"));
        updatesPanel.add(autoUpdateCheckBox);
        updatesPanel.add(checkUpdatesButton, "right");
        themePanel.add(updatesPanel, "span 2, growx, gaptop 10");

        content.add(new JScrollPane(themePanel));

        var buttons = new JPanel(new MigLayout("insets 0, align right", "[fill][fill][fill]"));
        buttons.add(buttonApply);
        buttons.add(buttonSave);
        buttons.add(buttonCancel);
        content.add(buttons);

        return content;
    }
}

@Data @NoArgsConstructor
class Theme{
    private String name;
    private String path;

    @Override
    public String toString() {
        return name;
    }

}
