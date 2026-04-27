public class Quantitymeasurementapp {

    // =========================
    // MAIN METHOD
    // =========================
    public static void main(String[] args) {

        QuantityLength l1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength l2 = new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("FEET result: " + l1.add(l2, LengthUnit.FEET));
        System.out.println("INCHES result: " + l1.add(l2, LengthUnit.INCHES));
        System.out.println("YARDS result: " + l1.add(l2, LengthUnit.YARDS));

        System.out.println("Convert FEET → INCHES: " +
                l1.convertTo(LengthUnit.INCHES));

        System.out.println("Equality FEET vs INCHES: " +
                l1.equals(l2));
    }

    // =========================
    // QUANTITY LENGTH CLASS
    // =========================
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Invalid value or unit");
            }
            this.value = value;
            this.unit = unit;
        }

        public double getValue() {
            return value;
        }

        public LengthUnit getUnit() {
            return unit;
        }

        // -------------------------
        // UC5: Convert
        // -------------------------
        public QuantityLength convertTo(LengthUnit targetUnit) {
            double base = unit.convertToBaseUnit(value);
            double converted = targetUnit.convertFromBaseUnit(base);
            return new QuantityLength(converted, targetUnit);
        }

        // -------------------------
        // UC6: Add (default = first operand unit)
        // -------------------------
        public QuantityLength add(QuantityLength other) {
            return add(other, this.unit);
        }

        // -------------------------
        // UC7: Add with target unit
        // -------------------------
        public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {

            if (other == null || targetUnit == null) {
                throw new IllegalArgumentException("Null not allowed");
            }

            double base1 = this.unit.convertToBaseUnit(this.value);
            double base2 = other.unit.convertToBaseUnit(other.value);

            double sumBase = base1 + base2;
            double result = targetUnit.convertFromBaseUnit(sumBase);

            return new QuantityLength(result, targetUnit);
        }

        // -------------------------
        // Equality (UC4–UC8)
        // -------------------------
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityLength other)) return false;

            double thisBase = this.unit.convertToBaseUnit(this.value);
            double otherBase = other.unit.convertToBaseUnit(other.value);

            return Math.abs(thisBase - otherBase) < 0.0001;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // =========================
    // LENGTH UNIT ENUM (UC8 REFRACTORED)
    // =========================
    enum LengthUnit {

        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(1.0 / 30.48);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        // Convert current unit → FEET
        public double convertToBaseUnit(double value) {
            return value * toFeetFactor;
        }

        // Convert FEET → current unit
        public double convertFromBaseUnit(double baseValue) {
            return baseValue / toFeetFactor;
        }
    }
}