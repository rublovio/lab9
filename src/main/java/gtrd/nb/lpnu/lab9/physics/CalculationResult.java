package gtrd.nb.lpnu.lab9.physics;

import java.util.Locale;
import java.util.Objects;

public record CalculationResult(FormulaDefinition formula, double value) {
    public CalculationResult {
        formula = Objects.requireNonNull(formula, "formula");
    }

    public String formattedValue() {
        return String.format(Locale.ROOT, "%.6f", value);
    }

    public String text() {
        return formula.resultUnit().isBlank() ? formattedValue() : formattedValue() + " " + formula.resultUnit();
    }
}
