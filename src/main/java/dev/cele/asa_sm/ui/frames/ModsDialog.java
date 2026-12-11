package dev.cele.asa_sm.ui.frames;

import com.formdev.flatlaf.FlatClientProperties;
import dev.cele.asa_sm.config.SpringApplicationContext;
import dev.cele.asa_sm.dto.AsaServerConfigDto;
import dev.cele.asa_sm.dto.curseforge.ModDto;
import dev.cele.asa_sm.services.ModCacheService;
import dev.cele.asa_sm.ui.components.ScrollablePanel;
import dev.cele.asa_sm.ui.components.server_tab_accordions.AdministrationAccordion;
import lombok.extern.slf4j.Slf4j;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.URI;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Mod browser: search CurseForge on the left, installed mods (load order) on the right.
 */
@Slf4j
public class ModsDialog extends JDialog {

    private static final int PAGE_SIZE = 20;

    private final ModCacheService modCacheService = SpringApplicationContext.autoWire(ModCacheService.class);
    private final AsaServerConfigDto configDto;
    private final AdministrationAccordion accordion;

    /** installed mods, in load order */
    private final List<ModDto> installed = new ArrayList<>();

    private final JTextField searchField = new JTextField();
    private final JComboBox<ModCacheService.SortField> sortCombo = new JComboBox<>(ModCacheService.SortField.values());
    private final ScrollablePanel resultsPanel = listPanel();
    private final ScrollablePanel installedPanel = listPanel();
    private final JLabel resultsStatus = new JLabel(" ");
    private final JLabel installedStatus = new JLabel(" ");
    private final JButton moreButton = new JButton("Load more");

    private final List<ModDto> results = new ArrayList<>();
    private int nextIndex = 0;
    private int totalResults = 0;
    private int searchGeneration = 0;

    public ModsDialog(JFrame mainFrame, AsaServerConfigDto configDto, AdministrationAccordion accordion) {
        super(mainFrame, "Mods", true);
        this.configDto = configDto;
        this.accordion = accordion;

        setLayout(new MigLayout("fill, insets 10", "[grow 55,fill,sg a][grow 45,fill,sg a]", "[][grow,fill]"));

        // left: search
        add(title("Search on CurseForge"));
        add(title("Installed mods (load order)"), "wrap");

        var left = new JPanel(new MigLayout("fill, insets 0", "[grow,fill]", "[][grow,fill][]"));
        var searchBar = new JPanel(new MigLayout("fillx, insets 0", "[grow,fill][][]"));
        searchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search mods by name (empty = browse all)");
        searchBar.add(searchField);
        searchBar.add(sortCombo);
        var searchButton = new JButton("Search");
        searchBar.add(searchButton);
        left.add(searchBar, "wrap");
        left.add(scroll(resultsPanel), "wrap");
        var leftBottom = new JPanel(new MigLayout("fillx, insets 0", "[grow][]"));
        leftBottom.add(resultsStatus);
        leftBottom.add(moreButton);
        left.add(leftBottom);
        add(left, "wmin 0");

        var right = new JPanel(new MigLayout("fill, insets 0", "[grow,fill]", "[grow,fill][]"));
        right.add(scroll(installedPanel), "wrap");
        right.add(installedStatus);
        add(right, "wmin 0");

        searchButton.addActionListener(e -> search(true));
        searchField.addActionListener(e -> search(true));
        sortCombo.addActionListener(e -> search(true));
        moreButton.addActionListener(e -> search(false));
        moreButton.setEnabled(false);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (!currentIds().equals(configDto.getModIds())) {
                    int result = JOptionPane.showConfirmDialog(ModsDialog.this, "Save the changes to the mod list?", "Mods", JOptionPane.YES_NO_CANCEL_OPTION);
                    if (result == JOptionPane.CANCEL_OPTION || result == JOptionPane.CLOSED_OPTION) return;
                    if (result == JOptionPane.YES_OPTION) apply();
                }
                dispose();
            }
        });

        setSize(1100, 650);
        setMinimumSize(new Dimension(900, 500));
        setLocationRelativeTo(mainFrame);

        loadInstalled();
        search(true);
    }

    // ------------------------------------------------------------------ data

    private String currentIds() {
        return installed.stream().map(it -> it.getId().toString()).collect(Collectors.joining(","));
    }

    private void apply() {
        var ids = currentIds();
        configDto.setModIds(ids);
        accordion.modIDsField.setText(ids);
    }

    private void loadInstalled() {
        installedStatus.setText("Loading installed mods...");
        var ids = configDto.getModIds();
        new Thread(() -> {
            try {
                var mods = modCacheService.getMods(ids);
                SwingUtilities.invokeLater(() -> {
                    installed.clear();
                    installed.addAll(mods);
                    refreshInstalled();
                });
            } catch (Exception ex) {
                log.error("Can't load the installed mods", ex);
                SwingUtilities.invokeLater(() -> {
                    // keep the ids editable even without CurseForge: show them as unknown mods
                    installed.clear();
                    for (var id : ModCacheService.parseIds(ids)) {
                        var mod = new ModDto();
                        mod.setId(id);
                        mod.setName("Mod " + id);
                        installed.add(mod);
                    }
                    refreshInstalled();
                    installedStatus.setText("<html><font color='#d9534f'>" + escape(describe(ex)) + "</font></html>");
                });
            }
        }, "mods-installed").start();
    }

    private void search(boolean fromStart) {
        if (fromStart) {
            nextIndex = 0;
            results.clear();
            resultsPanel.removeAll();
            resultsPanel.revalidate();
            resultsPanel.repaint();
        }
        var generation = ++searchGeneration;
        var text = searchField.getText();
        var sort = (ModCacheService.SortField) sortCombo.getSelectedItem();
        var index = nextIndex;
        resultsStatus.setText("Searching...");
        moreButton.setEnabled(false);
        new Thread(() -> {
            try {
                var response = modCacheService.search(text, sort, PAGE_SIZE, index);
                SwingUtilities.invokeLater(() -> {
                    if (generation != searchGeneration) return; //an newer search replaced this one
                    var page = response.getData() == null ? List.<ModDto>of() : response.getData();
                    results.addAll(page);
                    nextIndex = index + page.size();
                    totalResults = response.getPagination() == null || response.getPagination().getTotalCount() == null
                            ? results.size() : response.getPagination().getTotalCount();
                    refreshResults();
                });
            } catch (Exception ex) {
                log.error("Mod search failed", ex);
                SwingUtilities.invokeLater(() -> {
                    if (generation != searchGeneration) return;
                    resultsStatus.setText("<html><font color='#d9534f'>" + escape(describe(ex)) + "</font></html>");
                });
            }
        }, "mods-search").start();
    }

    private static String describe(Exception ex) {
        var message = String.valueOf(ex.getMessage());
        if (message.contains("403") || message.contains("401"))
            return "CurseForge rejected the API key (" + (message.contains("403") ? "403" : "401") + "). Check curseforge.api.token.";
        return "CurseForge error: " + message;
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // ------------------------------------------------------------------ UI

    private static JLabel title(String text) {
        var label = new JLabel(text);
        label.putClientProperty(FlatClientProperties.STYLE_CLASS, "h3");
        return label;
    }

    private static ScrollablePanel listPanel() {
        var panel = new ScrollablePanel(new MigLayout("wrap 1, fillx, insets 0, gapy 0", "[grow,fill]"));
        panel.setScrollableWidth(ScrollablePanel.ScrollableSizeHint.FIT);
        panel.setScrollableBlockIncrement(ScrollablePanel.VERTICAL, ScrollablePanel.IncrementType.PIXELS, 40);
        return panel;
    }

    private static JScrollPane scroll(JComponent content) {
        var scroll = new JScrollPane(content);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        return scroll;
    }

    private boolean isInstalled(ModDto mod) {
        return installed.stream().anyMatch(it -> it.getId().equals(mod.getId()));
    }

    private void refreshResults() {
        resultsPanel.removeAll();
        for (var mod : results) resultsPanel.add(resultRow(mod));
        resultsPanel.revalidate();
        resultsPanel.repaint();
        resultsStatus.setText(results.isEmpty() ? "No mods found" : "Showing " + results.size() + " of " + totalResults);
        moreButton.setEnabled(results.size() < totalResults);
    }

    private void refreshInstalled() {
        installedPanel.removeAll();
        for (int i = 0; i < installed.size(); i++) installedPanel.add(installedRow(installed.get(i), i));
        installedPanel.revalidate();
        installedPanel.repaint();
        installedStatus.setText(installed.size() + " mods" + (currentIds().equals(configDto.getModIds()) ? "" : " (not saved yet)"));
        refreshResults(); //"Add" buttons depend on what is installed
    }

    private JPanel info(ModDto mod, String actionsConstraint, JComponent actions) {
        var row = new JPanel(new MigLayout("fillx, insets 6", "[grow,fill,shrink][pref!]", "[]2[]2[]"));
        row.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UIManager.getColor("Component.borderColor")));

        var name = new JLabel(mod.getName() == null ? "Mod " + mod.getId() : mod.getName());
        name.putClientProperty(FlatClientProperties.STYLE, "font: bold");
        row.add(name, "wmin 0");
        row.add(actions, "spany 3, aligny top, " + actionsConstraint + ", wrap");

        var meta = new ArrayList<String>();
        meta.add("ID " + mod.getId());
        if (mod.getAuthors() != null && !mod.getAuthors().isEmpty()) meta.add("by " + mod.getAuthors().get(0).getName());
        if (mod.getDownloadCount() != null) meta.add(NumberFormat.getIntegerInstance().format(mod.getDownloadCount()) + " downloads");
        if (mod.getDateModified() != null && mod.getDateModified().length() >= 10) meta.add("upd. " + mod.getDateModified().substring(0, 10));
        row.add(line(String.join("  ·  ", meta), true), "wmin 0, wrap");

        if (mod.getSummary() != null && !mod.getSummary().isBlank()) {
            row.add(line(mod.getSummary().replaceAll("\\s+", " "), false), "wmin 0");
        }
        return row;
    }

    /** single line label that gets clipped instead of forcing the row wider; the full text is in the tooltip */
    private static JLabel line(String text, boolean dim) {
        var label = new JLabel(text);
        label.setToolTipText("<html><body style='width:350px'>" + escape(text) + "</body></html>");
        if (dim) label.putClientProperty(FlatClientProperties.STYLE, "foreground: $Label.disabledForeground");
        return label;
    }

    private JPanel resultRow(ModDto mod) {
        var actions = new JPanel(new MigLayout("insets 0, wrap 1", "[fill]"));
        var add = new JButton(isInstalled(mod) ? "Installed" : "Add");
        add.setEnabled(!isInstalled(mod));
        add.addActionListener(e -> {
            installed.add(mod);
            refreshInstalled();
        });
        actions.add(add);
        actions.add(pageButton(mod));
        return info(mod, "w 90!", actions);
    }

    private JPanel installedRow(ModDto mod, int index) {
        var actions = new JPanel(new MigLayout("insets 0, gap 2", "[][][]"));
        var up = new JButton("˄");
        up.setEnabled(index > 0);
        up.setToolTipText("Load earlier");
        up.addActionListener(e -> moveMod(index, -1));
        var down = new JButton("˅");
        down.setEnabled(index < installed.size() - 1);
        down.setToolTipText("Load later");
        down.addActionListener(e -> moveMod(index, 1));
        var remove = new JButton("✖");
        remove.setForeground(Color.RED);
        remove.setToolTipText("Remove");
        remove.addActionListener(e -> {
            installed.remove(index);
            refreshInstalled();
        });
        for (var b : new JButton[]{up, down, remove}) b.setMargin(new Insets(2, 4, 2, 4));
        actions.add(up);
        actions.add(down);
        actions.add(remove);
        return info(mod, "w 96!", actions);
    }

    private void moveMod(int index, int delta) {
        var mod = installed.remove(index);
        installed.add(index + delta, mod);
        refreshInstalled();
    }

    private JButton pageButton(ModDto mod) {
        var button = new JButton("Page");
        var url = mod.getLinks() == null ? null : mod.getLinks().getWebsiteUrl();
        button.setEnabled(url != null);
        button.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(URI.create(url));
            } catch (Exception ex) {
                log.warn("Can't open {}", url, ex);
            }
        });
        return button;
    }
}
