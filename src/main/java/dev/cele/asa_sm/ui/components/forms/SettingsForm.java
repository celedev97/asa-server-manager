package dev.cele.asa_sm.ui.components.forms;

import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * A panel that builds a settings form and binds every field to a getter/setter pair.
 * <p>
 * Values are read from the getters only when {@link #reload()} is called (the DTO is usually
 * filled after the UI is built), and every user change is written back through the setter.
 * Writes triggered by {@link #reload()} itself are ignored.
 */
public class SettingsForm extends JPanel {
    private final List<Runnable> loaders = new ArrayList<>();
    private boolean loading = false;

    public SettingsForm(String layoutConstraints, String columnConstraints) {
        setLayout(new MigLayout(layoutConstraints, columnConstraints));
    }

    /** "Label | field" rows, the field column takes all the remaining width. */
    public static SettingsForm labeled() {
        return new SettingsForm("wrap 2, fillx, insets 0", "[left][grow,fill]");
    }

    /** A grid of {@code columns} equally wide columns, useful for checkboxes. */
    public static SettingsForm grid(int columns) {
        return new SettingsForm("wrap " + columns + ", fillx, insets 0", "[grow,sg col,left]".repeat(columns));
    }

    // region loading

    /** Reads every field again from its getter. */
    public void reload() {
        loading = true;
        try {
            loaders.forEach(Runnable::run);
        } finally {
            loading = false;
        }
    }

    private <T> Consumer<T> unlessLoading(Consumer<T> setter) {
        return value -> {
            if (!loading) setter.accept(value);
        };
    }

    // endregion

    // region fields

    public JCheckBox checkbox(String text, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return checkbox(text, getter, setter, "");
    }

    public JCheckBox checkbox(String text, Supplier<Boolean> getter, Consumer<Boolean> setter, String constraints) {
        var checkBox = new JCheckBox(text);
        var write = unlessLoading(setter);
        loaders.add(() -> checkBox.setSelected(Boolean.TRUE.equals(getter.get())));
        checkBox.addActionListener(e -> write.accept(checkBox.isSelected()));
        add(checkBox, constraints);
        return checkBox;
    }

    /** A checkbox whose meaning is the opposite of the stored value (e.g. "Enable X" bound to "DisableX"). */
    public JCheckBox checkboxInverted(String text, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return checkbox(text, () -> !Boolean.TRUE.equals(getter.get()), value -> setter.accept(!value));
    }

    public SliderWithText slider(String label, Number min, Number max, Number step,
                                 Supplier<? extends Number> getter, Consumer<Double> setter) {
        var slider = new SliderWithText();
        slider.set(min, max, step);
        var write = unlessLoading(setter);
        loaders.add(() -> {
            var value = getter.get();
            slider.setValue(value == null ? min : value);
        });
        slider.addChangeListener(value -> write.accept(value.doubleValue()));
        addLabeled(label, slider);
        return slider;
    }

    public JTextField text(String label, Supplier<String> getter, Consumer<String> setter) {
        var field = new JTextField();
        var write = unlessLoading(setter);
        loaders.add(() -> field.setText(getter.get() == null ? "" : getter.get()));
        field.getDocument().addDocumentListener(new SimpleDocumentListener(() -> write.accept(field.getText())));
        addLabeled(label, field);
        return field;
    }

    public JPasswordField password(String label, Supplier<String> getter, Consumer<String> setter) {
        var field = new JPasswordField();
        var write = unlessLoading(setter);
        loaders.add(() -> field.setText(getter.get() == null ? "" : getter.get()));
        field.getDocument().addDocumentListener(new SimpleDocumentListener(() -> write.accept(new String(field.getPassword()))));
        addLabeled(label, field);
        return field;
    }

    public JTextArea textArea(String label, int rows, Supplier<String> getter, Consumer<String> setter) {
        var area = new JTextArea(rows, 0);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        var write = unlessLoading(setter);
        loaders.add(() -> area.setText(getter.get() == null ? "" : getter.get()));
        area.getDocument().addDocumentListener(new SimpleDocumentListener(() -> write.accept(area.getText())));
        addLabeled(label, new JScrollPane(area));
        return area;
    }

    /** A number field; {@code integer} decides if decimals are accepted. */
    public NumberField number(String label, boolean integer, Supplier<? extends Number> getter, Consumer<Number> setter) {
        var field = new NumberField(0);
        field.setIsInteger(integer);
        var write = unlessLoading(setter);
        loaders.add(() -> {
            var value = getter.get();
            field.setNumber(value == null ? 0 : value);
        });
        field.addNumberListener(write::accept);
        addLabeled(label, field);
        return field;
    }

    public <T> JComboBox<T> combo(String label, T[] options, Supplier<T> getter, Consumer<T> setter) {
        var combo = new JComboBox<>(options);
        var write = unlessLoading(setter);
        loaders.add(() -> combo.setSelectedItem(getter.get()));
        combo.addActionListener(e -> {
            @SuppressWarnings("unchecked") T selected = (T) combo.getSelectedItem();
            write.accept(selected);
        });
        addLabeled(label, combo);
        return combo;
    }

    /** A free text line spanning the whole row (notes, warnings...). */
    public JLabel note(String text) {
        var label = new JLabel(text);
        add(label, "span, growx");
        return label;
    }

    /** Registers extra loading logic for components that are bound by hand. */
    public void onReload(Runnable loader) {
        loaders.add(loader);
    }

    /** Wraps a setter so that it's skipped while {@link #reload()} is running, for components bound by hand. */
    public <T> Consumer<T> binding(Consumer<T> setter) {
        return unlessLoading(setter);
    }

    /** Adds a nested form inside a titled border, spanning the whole row. It's reloaded together with this form. */
    public SettingsForm section(String title, SettingsForm inner) {
        inner.setBorder(BorderFactory.createTitledBorder(title));
        return embed(inner);
    }

    /** Adds a nested form without border, spanning the whole row. It's reloaded together with this form. */
    public SettingsForm embed(SettingsForm inner) {
        loaders.add(inner::reload);
        add(inner, "span, growx");
        return inner;
    }

    /** Adds a label followed by a component, on its own row in a {@link #labeled()} form. */
    public <C extends JComponent> C addLabeled(String label, C component) {
        add(new JLabel(label));
        add(component, "growx");
        return component;
    }

    // endregion
}
