package gtrd.nb.lpnu.lab9.physics;

import java.util.Objects;

public record FormulaParameter(String name, String label, String unit, String defaultValue) {

    public FormulaParameter {
        name = requireText(name, "name");
        label = requireText(label, "label");
        unit = Objects.requireNonNull(unit, "unit");
        defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
    }

    private static String requireText(String value, String fieldName) {
        var normalized = Objects.requireNonNull(value, fieldName).strip();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return normalized;
    }
}
