package dev.cele.asa_sm.ui.components;

import dev.cele.asa_sm.ui.components.forms.SettingsForm;

import javax.swing.*;
import java.awt.*;

/**
 * A collapsible section: an {@link AccordionTopBar} on top and the content below.
 * Keeps the BorderLayout structure (NORTH bar, CENTER content) that AccordionTopBar and ServerTab rely on.
 */
public class AccordionPanel extends JPanel {
    private final AccordionTopBar topBar = new AccordionTopBar();

    public AccordionPanel(String title, boolean expanded) {
        super(new BorderLayout());
        topBar.setTitle(title);
        add(topBar, BorderLayout.NORTH);
        topBar.setExpanded(expanded);
    }

    /** Sets the content; a {@link SettingsForm} is loaded from its getters once the current UI setup is done. */
    protected void setContent(JComponent content) {
        add(content, BorderLayout.CENTER);
        topBar.setExpanded(topBar.isExpanded());
        if (content instanceof SettingsForm form) {
            SwingUtilities.invokeLater(form::reload);
        }
    }
}
