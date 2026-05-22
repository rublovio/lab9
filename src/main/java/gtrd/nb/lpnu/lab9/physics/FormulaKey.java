package gtrd.nb.lpnu.lab9.physics;

import java.util.Locale;
import java.util.Objects;

public enum FormulaKey {
    PROJECTILE_HEIGHT,
    LIQUID_PRESSURE,
    WATER_POTENTIAL_ENERGY,
    ARCHIMEDES_FORCE,
    RADIOACTIVE_DECAY,
    MECHANICAL_WORK,
    HEATING_AMOUNT,
    HOOKE_FORCE,
    NORMAL_ACCELERATION,
    SOUND_SPEED_IN_LIQUID,
    FLAT_CAPACITOR_CAPACITANCE,
    COMBUSTION_HEAT,
    MECHANISM_POWER,
    KINETIC_ENERGY,
    PROJECTILE_RANGE,
    OHMS_LAW;

    public static FormulaKey fromToken(String token) {
        return valueOf(Objects.requireNonNull(token, "token").toUpperCase(Locale.ROOT));
    }
}
