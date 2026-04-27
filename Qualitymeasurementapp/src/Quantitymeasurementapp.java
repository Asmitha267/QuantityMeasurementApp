package Quantitymeasurementapp;

import java.util.Objects;

public class Quantitymeasurementapp {

    // =========================
    // WEIGHT UNIT (UC9)
    // =========================
    public enum WeightUnit {

        KILOGRAM(1.0),
        GRAM(0.001),
        POUND(0.453592);

        private final double toKgFactor;

        WeightUnit(double toKgFactor) {
            this.toKgFactor = toKgFactor;
        }

        public double convertToBaseUnit(double value) {
            return value * toKgFactor;
        }

        public double convertFromBaseUnit(double baseValue) {
            return baseValue / toKgFactor;
        }
    }

    // =========================
    // QUANTITY WEIGHT CLASS
    // =========================
    public static class QuantityWeight {

        private final double value;
        private final WeightUnit unit;

        public QuantityWeight(double value, WeightUnit unit) {
            if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        public double getValue() {
            return value;
        }

        public WeightUnit getUnit() {
            return unit;
        }

        // =========================
        // CONVERT
        // =========================
        public QuantityWeight convertTo(WeightUnit targetUnit) {
            double base = unit.convertToBaseUnit(value);
            double converted = targetUnit.convertFromBaseUnit(base);
            return new QuantityWeight(converted, targetUnit);
        }

        // =========================
        // ADD (DEFAULT UNIT = FIRST OPERAND UNIT)
        // =========================
        public static QuantityWeight add(QuantityWeight w1, QuantityWeight w2) {
            return add(w1, w2, w1.unit);
        }

        // =========================
        // ADD (EXPLICIT TARGET UNIT)
        // =========================
        public static QuantityWeight add(QuantityWeight w1, QuantityWeight w2, WeightUnit targetUnit) {

            if (w1 == null || w2 == null || targetUnit == null) {
                throw new IllegalArgumentException("Null not allowed");
            }

            double base1 = w1.unit.convertToBaseUnit(w1.value);
            double base2 = w2.unit.convertToBaseUnit(w2.value);

            double sumBase = base1 + base2;
            double result = targetUnit.convertFromBaseUnit(sumBase);

            return new QuantityWeight(result, targetUnit);
        }

        // =========================
        // EQUALS (BASE UNIT COMPARISON)
        // =========================
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityWeight other)) return false;

            double thisBase = this.unit.convertToBaseUnit(this.value);
            double otherBase = other.unit.convertToBaseUnit(other.value);

            return Double.compare(thisBase, otherBase) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(unit.convertToBaseUnit(value));
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }
}