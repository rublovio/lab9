package gtrd.nb.lpnu.lab9.physics;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public record FormulaDefinition(
        FormulaKey key,
        String title,
        String formulaText,
        String resultUnit,
        List<FormulaParameter> parameters,
        Function<Map<String, Double>, Double> evaluator
) {
    public FormulaDefinition {
        key = Objects.requireNonNull(key, "key");
        title = requireText(title, "title");
        formulaText = requireText(formulaText, "formulaText");
        resultUnit = Objects.requireNonNull(resultUnit, "resultUnit");
        parameters = List.copyOf(Objects.requireNonNull(parameters, "parameters"));
        evaluator = Objects.requireNonNull(evaluator, "evaluator");
    }

    public double evaluate(Map<String, Double> values) {
        return evaluator.apply(Map.copyOf(values));
    }

    private static String requireText(String value, String fieldName) {
        var normalized = Objects.requireNonNull(value, fieldName).strip();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return normalized;
    }
}
