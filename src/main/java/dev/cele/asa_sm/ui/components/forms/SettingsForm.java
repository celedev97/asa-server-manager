package dev.cele.asa_sm.ui.components.forms;

import dev.cele.asa_sm.ui.listeners.SimpleDocumentListener;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/**
 * A panel that builds a settings form and binds every field to a getter/setter pair.
 * <p>
 * Values are read from the getters only when {@link #reload()} is called (the DTO is usually
 * filled after the UI is built), and every user change is written back through the setter.
 * Writes triggered by {@link #reload()} itself are ignored.
 * <p>
 * Two families of methods:
 * <ul>
 *     <li>{@code checkbox}, {@code slider}, {@code text}... create, bind <b>and add</b> a field (with its label)</li>
 *     <li>{@code bound*} create and bind a field <b>without adding it</b>, for custom layouts</li>
 * </ul>
 */
public class SettingsForm extends JPanel {
    private static final Pattern TIME_PATTERN = Pattern.compile("^(\\d{1,2}):(\\d{2})$");

    private final List<Runnable> loaders = new ArrayList<>();
    private boolean loading = false;

    public SettingsForm(String layoutConstraints, String columnConstraints) {
        setLayout(new MigLayout(layoutConstraints, columnConstraints));
    }

    // region factories

    /** "Label | field" rows, the field column takes all the remaining width. */
    public static SettingsForm labeled() {
        return columns(1);
    }

    /** {@code pairs} "label | field" pairs per row, filled row by row. */
    public static SettingsForm columns(int pairs) {
        return new SettingsForm("wrap " + (pairs * 2) + ", fillx, insets 0", "[left][grow,fill]".repeat(pairs));
    }

    /** "Label | field | unit" rows, see {@link #slider(String, String, Number, Number, Number, Supplier, Consumer)}. */
    public static SettingsForm labeledWithUnit() {
        return new SettingsForm("wrap 3, fillx, insets 0", "[left][grow,fill][left]");
    }

    /** A grid of {@code columns} equally wide columns, useful for checkboxes. */
    public static SettingsForm grid(int columns) {
        return new SettingsForm("wrap " + columns + ", fillx, insets 0", "[grow,sg col,left]".repeat(columns));
    }

    /** A vertical stack of full width components (usually nested forms). */
    public static SettingsForm stack() {
        return new SettingsForm("wrap 1, fillx, insets 0", "[grow,fill]");
    }

    // endregion

    // region value helpers, for ini values that are null when not written

    public static double num(Number value, double defaultValue) {
        return value == null ? defaultValue : value.doubleValue();
    }

    public static boolean bool(Boolean value, boolean defaultValue) {
        return value == null ? defaultValue : value;
    }

    // endregion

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

    /** Registers extra loading logic for components that are bound by hand. */
    public void onReload(Runnable loader) {
        loaders.add(loader);
    }

    /** Wraps a setter so that it's skipped while {@link #reload()} is running, for components bound by hand. */
    public <T> Consumer<T> binding(Consumer<T> setter) {
        return value -> {
            if (!loading) setter.accept(value);
        };
    }

    // endregion

    // region bound fields, not added to the form

    /** Binds any text component (text field, password, text area, autocomplete...) to a String. */
    public <T extends JTextComponent> T bindText(T field, Supplier<String> getter, Consumer<String> setter) {
        Consumer<String> write = binding(setter);
        onReload(() -> field.setText(getter.get() == null ? "" : getter.get()));
        field.getDocument().addDocumentListener(new SimpleDocumentListener(write));
        return field;
    }

    public JTextField boundTextField(Supplier<String> getter, Consumer<String> setter) {
        return bindText(new JTextField(), getter, setter);
    }

    /** A password field with FlatLaf's reveal button. */
    public JPasswordField boundPasswordField(Supplier<String> getter, Consumer<String> setter) {
        var field = bindText(new JPasswordField(), getter, setter);
        field.putClientProperty("PasswordField.showRevealButton", true);
        return field;
    }

    /** A slider with its number field; {@code setter} may be null when the value is written by other components. */
    public SliderWithText boundSlider(Number min, Number max, Number step,
                                      Supplier<? extends Number> getter, Consumer<Number> setter) {
        var slider = new SliderWithText();
        slider.set(min, max, step);
        onReload(() -> {
            var value = getter.get();
            slider.setValue(value == null ? min : value);
        });
        if (setter != null) {
            slider.addChangeListener(binding(setter));
        }
        return slider;
    }

    /** A HH:mm field bound to an hour of the day stored as a decimal number (6:30 = 6.5). */
    public TimeField boundTimeField(Supplier<Double> getter, Consumer<Double> setter) {
        var field = new TimeField();
        onReload(() -> {
            var hours = getter.get();
            var totalMinutes = (int) Math.round((hours == null ? 0 : hours) * 60);
            field.setText(String.format("%02d:%02d", totalMinutes / 60, totalMinutes % 60));
        });
        Consumer<Double> write = binding(setter);
        field.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            var match = TIME_PATTERN.matcher(text.trim());
            if (match.matches()) {
                write.accept(Integer.parseInt(match.group(1)) + Integer.parseInt(match.group(2)) / 60.0);
            }
        }));
        return field;
    }

    // endregion

    // region fields added to the form

    public JCheckBox checkbox(String text, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return checkbox(text, getter, setter, "");
    }

    public JCheckBox checkbox(String text, Supplier<Boolean> getter, Consumer<Boolean> setter, String constraints) {
        var checkBox = new JCheckBox(text);
        Consumer<Boolean> write = binding(setter);
        onReload(() -> checkBox.setSelected(Boolean.TRUE.equals(getter.get())));
        checkBox.addActionListener(e -> write.accept(checkBox.isSelected()));
        add(checkBox, constraints);
        return checkBox;
    }

    /** A checkbox whose meaning is the opposite of the stored value (e.g. "Enable X" bound to "DisableX"). */
    public JCheckBox checkboxInverted(String text, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return checkboxInverted(text, getter, setter, "");
    }

    public JCheckBox checkboxInverted(String text, Supplier<Boolean> getter, Consumer<Boolean> setter, String constraints) {
        return checkbox(text, () -> !Boolean.TRUE.equals(getter.get()), value -> setter.accept(!value), constraints);
    }

    public SliderWithText slider(String label, Number min, Number max, Number step,
                                 Supplier<? extends Number> getter, Consumer<Double> setter) {
        return addLabeled(label, boundSlider(min, max, step, getter, value -> setter.accept(value.doubleValue())));
    }

    /** A slider followed by a unit label ("x", "minutes"...), for {@link #labeledWithUnit()} forms. */
    public SliderWithText slider(String label, String unit, Number min, Number max, Number step,
                                 Supplier<? extends Number> getter, Consumer<Double> setter) {
        var slider = slider(label, min, max, step, getter, setter);
        add(new JLabel(unit));
        return slider;
    }

    public JTextField text(String label, Supplier<String> getter, Consumer<String> setter) {
        return addLabeled(label, boundTextField(getter, setter));
    }

    public JPasswordField password(String label, Supplier<String> getter, Consumer<String> setter) {
        return addLabeled(label, boundPasswordField(getter, setter));
    }

    public JTextArea textArea(String label, int rows, Supplier<String> getter, Consumer<String> setter) {
        var area = bindText(new JTextArea(rows, 0), getter, setter);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        addLabeled(label, new JScrollPane(area));
        return area;
    }

    /** A number field; {@code integer} decides if decimals are accepted. */
    public NumberField number(String label, boolean integer, Supplier<? extends Number> getter, Consumer<Number> setter) {
        var field = new NumberField(0);
        field.setIsInteger(integer);
        onReload(() -> {
            var value = getter.get();
            field.setNumber(value == null ? 0 : value);
        });
        field.addNumberListener(binding(setter));
        return addLabeled(label, field);
    }

    public <T> JComboBox<T> combo(String label, T[] options, Supplier<T> getter, Consumer<T> setter) {
        var combo = new JComboBox<>(options);
        Consumer<T> write = binding(setter);
        onReload(() -> combo.setSelectedItem(getter.get()));
        combo.addActionListener(e -> {
            @SuppressWarnings("unchecked") T selected = (T) combo.getSelectedItem();
            write.accept(selected);
        });
        return addLabeled(label, combo);
    }

    /** A HH:mm field with its label, see {@link #boundTimeField(Supplier, Consumer)}. */
    public TimeField time(String label, Supplier<Double> getter, Consumer<Double> setter) {
        return addLabeled(label, boundTimeField(getter, setter));
    }

    /**
     * A text field for a number that may be missing: an empty field writes null (the key is not written to the ini).
     * {@code hint} is shown while the field is empty, usually the game default.
     */
    public JTextField optionalNumber(String label, boolean integer, String hint,
                                     Supplier<? extends Number> getter, Consumer<Number> setter) {
        var field = new JTextField();
        field.putClientProperty("JTextField.placeholderText", hint);
        onReload(() -> {
            var value = getter.get();
            field.setText(value == null ? "" : integer ? String.valueOf(value.longValue()) : value.toString());
        });
        Consumer<Number> write = binding(setter);
        field.getDocument().addDocumentListener(new SimpleDocumentListener(text -> {
            var trimmed = text.trim();
            if (trimmed.isEmpty()) {
                write.accept(null);
                return;
            }
            try {
                write.accept(integer ? Integer.valueOf(trimmed) : Double.valueOf(trimmed));
            } catch (NumberFormatException ignored) {
                //keep the last valid value while the user is typing
            }
        }));
        return addLabeled(label, field);
    }

    /** A text field where an empty value writes null; {@code hint} is shown while the field is empty. */
    public JTextField optionalText(String label, String hint, Supplier<String> getter, Consumer<String> setter) {
        var field = boundTextField(getter, text -> setter.accept(text == null || text.isBlank() ? null : text.trim()));
        field.putClientProperty("JTextField.placeholderText", hint);
        return addLabeled(label, field);
    }

    /** A free text line spanning the whole row (notes, warnings...). */
    public JLabel note(String text) {
        var label = new JLabel(text);
        add(label, "span, growx");
        return label;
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
