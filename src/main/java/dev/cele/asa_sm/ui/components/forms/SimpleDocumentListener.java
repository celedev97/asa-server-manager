package dev.cele.asa_sm.ui.components.forms;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** A {@link DocumentListener} that runs the same action on every kind of change. */
public record SimpleDocumentListener(Runnable onChange) implements DocumentListener {
    @Override
    public void insertUpdate(DocumentEvent e) {
        onChange.run();
    }

    @Override
    public void removeUpdate(DocumentEvent e) {
        onChange.run();
    }

    @Override
    public void changedUpdate(DocumentEvent e) {
        onChange.run();
    }
}
