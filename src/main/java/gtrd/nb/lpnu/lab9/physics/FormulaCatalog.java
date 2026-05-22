package gtrd.nb.lpnu.lab9.physics;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static java.lang.Math.exp;
import static java.lang.Math.pow;
import static java.lang.Math.sin;
import static java.lang.Math.sqrt;
import static java.lang.Math.toRadians;

public final class FormulaCatalog {

    private static final double EPSILON_0 = 8.8541878128e-12;
    private final Map<FormulaKey, FormulaDefinition> formulas;

    public FormulaCatalog() {
        var map = new EnumMap<FormulaKey, FormulaDefinition>(FormulaKey.class);

        put(map, FormulaKey.PROJECTILE_HEIGHT, "Максимальна висота польоту", "h = v₀² · sin²(α) / (2g)", "m",
                List.of(p("initialSpeed", "Початкова швидкість v₀", "m/s", "20"), p("angle", "Кут α", "degrees", "45"), p("gravity", "Прискорення g", "m/s²", "9.81")),
                values -> pow(value(values, "initialSpeed"), 2.0) * pow(sin(toRadians(value(values, "angle"))), 2.0) / (2.0 * value(values, "gravity")));

        put(map, FormulaKey.LIQUID_PRESSURE, "Тиск стовпа рідини", "p = ρgh", "Pa",
                List.of(p("density", "Густина ρ", "kg/m³", "1000"), p("gravity", "Прискорення g", "m/s²", "9.81"), p("height", "Висота h", "m", "10")),
                values -> value(values, "density") * value(values, "gravity") * value(values, "height"));

        put(map, FormulaKey.WATER_POTENTIAL_ENERGY, "Потенціальна енергія води", "W = ρVgh", "J",
                List.of(p("density", "Густина ρ", "kg/m³", "1000"), p("volume", "Об'єм V", "m³", "2"), p("gravity", "Прискорення g", "m/s²", "9.81"), p("height", "Висота h", "m", "5")),
                values -> value(values, "density") * value(values, "volume") * value(values, "gravity") * value(values, "height"));

        put(map, FormulaKey.ARCHIMEDES_FORCE, "Сила Архімеда", "F = ρgV", "N",
                List.of(p("density", "Густина рідини ρ", "kg/m³", "1000"), p("gravity", "Прискорення g", "m/s²", "9.81"), p("volume", "Об'єм V", "m³", "0.5")),
                values -> value(values, "density") * value(values, "gravity") * value(values, "volume"));

        put(map, FormulaKey.RADIOACTIVE_DECAY, "Радіоактивний розпад", "N = N₀ · e^(-λt)", "nuclei",
                List.of(p("initialNuclei", "Початкове число ядер N₀", "", "10000"), p("lambda", "Стала розпаду λ", "1/s", "0.02"), p("time", "Час t", "s", "10")),
                values -> value(values, "initialNuclei") * exp(-value(values, "lambda") * value(values, "time")));

        put(map, FormulaKey.MECHANICAL_WORK, "Робота сили", "A = F · S", "J",
                List.of(p("force", "Сила F", "N", "50"), p("distance", "Відстань S", "m", "3")),
                values -> value(values, "force") * value(values, "distance"));

        put(map, FormulaKey.HEATING_AMOUNT, "Кількість теплоти для нагрівання", "Q = mcΔt", "J",
                List.of(p("mass", "Маса m", "kg", "2"), p("heatCapacity", "Питома теплоємність c", "J/(kg·°C)", "4200"), p("temperatureDelta", "Зміна температури Δt", "°C", "10")),
                values -> value(values, "mass") * value(values, "heatCapacity") * value(values, "temperatureDelta"));

        put(map, FormulaKey.HOOKE_FORCE, "Закон Гука", "F = kx", "N",
                List.of(p("stiffness", "Жорсткість k", "N/m", "120"), p("extension", "Видовження x", "m", "0.25")),
                values -> value(values, "stiffness") * value(values, "extension"));

        put(map, FormulaKey.NORMAL_ACCELERATION, "Нормальне прискорення", "a = v² / R", "m/s²",
                List.of(p("speed", "Лінійна швидкість v", "m/s", "12"), p("radius", "Радіус R", "m", "4")),
                values -> pow(value(values, "speed"), 2.0) / value(values, "radius"));

        put(map, FormulaKey.SOUND_SPEED_IN_LIQUID, "Швидкість звуку в рідині", "v = √(K / ρ)", "m/s",
                List.of(p("bulkModulus", "Модуль всебічного стиску K", "Pa", "2200000000"), p("density", "Густина ρ", "kg/m³", "1000")),
                values -> sqrt(value(values, "bulkModulus") / value(values, "density")));

        put(map, FormulaKey.FLAT_CAPACITOR_CAPACITANCE, "Ємність плоского конденсатора", "C = ε₀εS / d", "F",
                List.of(p("relativePermittivity", "Відносна проникність ε", "", "1"), p("area", "Площа пластини S", "m²", "0.02"), p("distance", "Відстань d", "m", "0.001")),
                values -> EPSILON_0 * value(values, "relativePermittivity") * value(values, "area") / value(values, "distance"));

        put(map, FormulaKey.COMBUSTION_HEAT, "Кількість теплоти від згоряння", "Q = qm", "J",
                List.of(p("specificHeat", "Питома теплота згоряння q", "J/kg", "44000000"), p("mass", "Маса m", "kg", "0.5")),
                values -> value(values, "specificHeat") * value(values, "mass"));

        put(map, FormulaKey.MECHANISM_POWER, "Потужність механізму", "N = A / t", "W",
                List.of(p("work", "Робота A", "J", "1000"), p("time", "Час t", "s", "20")),
                values -> value(values, "work") / value(values, "time"));

        put(map, FormulaKey.KINETIC_ENERGY, "Кінетична енергія", "W = mv² / 2", "J",
                List.of(p("mass", "Маса m", "kg", "2"), p("speed", "Швидкість v", "m/s", "10")),
                values -> value(values, "mass") * pow(value(values, "speed"), 2.0) / 2.0);

        put(map, FormulaKey.PROJECTILE_RANGE, "Дальність польоту тіла", "L = v₀² · sin(2α) / g", "m",
                List.of(p("initialSpeed", "Початкова швидкість v₀", "m/s", "20"), p("angle", "Кут α", "degrees", "45"), p("gravity", "Прискорення g", "m/s²", "9.81")),
                values -> pow(value(values, "initialSpeed"), 2.0) * sin(2.0 * toRadians(value(values, "angle"))) / value(values, "gravity"));

        put(map, FormulaKey.OHMS_LAW, "Закон Ома", "I = U / R", "A",
                List.of(p("voltage", "Напруга U", "V", "220"), p("resistance", "Опір R", "Ω", "10")),
                values -> value(values, "voltage") / value(values, "resistance"));

        this.formulas = Map.copyOf(map);
    }

    public List<FormulaDefinition> all() {
        return formulas.values().stream().sorted((first, second) -> first.key().compareTo(second.key())).toList();
    }

    public FormulaDefinition get(FormulaKey key) {
        var formula = formulas.get(Objects.requireNonNull(key, "key"));
        if (formula == null) {
            throw new IllegalArgumentException("Unknown formula: " + key);
        }
        return formula;
    }

    public CalculationResult calculate(FormulaKey key, Map<String, Double> values) {
        var formula = get(key);
        var value = formula.evaluate(values);
        if (!Double.isFinite(value)) {
            throw new ArithmeticException("Result is not finite");
        }
        return new CalculationResult(formula, value);
    }

    private static FormulaParameter p(String name, String label, String unit, String defaultValue) {
        return new FormulaParameter(name, label, unit, defaultValue);
    }

    private static void put(EnumMap<FormulaKey, FormulaDefinition> map, FormulaKey key, String title, String formulaText, String resultUnit, List<FormulaParameter> parameters, java.util.function.Function<Map<String, Double>, Double> evaluator) {
        map.put(key, new FormulaDefinition(key, title, formulaText, resultUnit, parameters, evaluator));
    }

    private static double value(Map<String, Double> values, String name) {
        var value = values.get(name);
        if (value == null) {
            throw new IllegalArgumentException("Missing value: " + name);
        }
        return value;
    }
}
