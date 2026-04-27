public class Quantitymeasurementapp {

    public enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12),
        YARD(3.0),
        CENTIMETER(1.0 / 30.48); // 1 cm in feet

        private final double factorToFeet;

        LengthUnit(double factorToFeet) {
            this.factorToFeet = factorToFeet;
        }

        public double toFeet(double value) {
            return value * factorToFeet;
        }

        public double fromFeet(double value) {
            return value / factorToFeet;
        }
    }

    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }
            this.value = value;
            this.unit = unit;
        }

        // Convert to base unit (FEET)
        private double toFeet() {
            return unit.toFeet(value);
        }

        // UC6 + UC7 base method
        private static double convert(QuantityLength q) {
            return q.toFeet();
        }

        // UC7: Explicit target unit addition
        public static QuantityLength add(QuantityLength q1, QuantityLength q2, LengthUnit targetUnit) {

            if (q1 == null || q2 == null || targetUnit == null) {
                throw new IllegalArgumentException("Null not allowed");
            }

            double sumInFeet = convert(q1) + convert(q2);
            double result = targetUnit.fromFeet(sumInFeet);

            return new QuantityLength(result, targetUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityLength)) return false;

            QuantityLength other = (QuantityLength) obj;

            return Math.abs(this.toFeet() - other.toFeet()) < 0.000001;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    // Optional API wrapper
    public static QuantityLength add(QuantityLength q1, QuantityLength q2, LengthUnit unit) {
        return QuantityLength.add(q1, q2, unit);
    }

    // Demo
    public static void main(String[] args) {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCH);

        System.out.println(add(q1, q2, LengthUnit.YARD));
    }
}