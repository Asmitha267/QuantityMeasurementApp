public class Quantitymeasurementapp {

    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12.0),
        YARD(3.0),
        CENTIMETER(0.0328084);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeetFactor;
        }
    }

    static class Quantity {
        private final double value;
        private final LengthUnit unit;

        public Quantity(double value, LengthUnit unit) {
            if (unit == null)
                throw new IllegalArgumentException("Unit cannot be null");
            if (!Double.isFinite(value))
                throw new IllegalArgumentException("Invalid numeric value");

            this.value = value;
            this.unit = unit;
        }

        public Quantity convertTo(LengthUnit targetUnit) {
            double baseFeet = unit.toFeet(value);
            double converted = targetUnit.fromFeet(baseFeet);
            return new Quantity(converted, targetUnit);
        }

        private double toFeet() {
            return unit.toFeet(value);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;

            Quantity other = (Quantity) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }

        @Override
        public String toString() {
            return value + " " + unit;
        }
    }

    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (source == null || target == null)
            throw new IllegalArgumentException("Units cannot be null");

        if (!Double.isFinite(value))
            throw new IllegalArgumentException("Invalid numeric value");

        double baseFeet = source.toFeet(value);
        return target.fromFeet(baseFeet);
    }

    public static void main(String[] args) {

        System.out.println("convert(1.0, FEET, INCH) = " +
                convert(1.0, LengthUnit.FEET, LengthUnit.INCH));

        System.out.println("convert(3.0, YARD, FEET) = " +
                convert(3.0, LengthUnit.YARD, LengthUnit.FEET));

        System.out.println("convert(36.0, INCH, YARD) = " +
                convert(36.0, LengthUnit.INCH, LengthUnit.YARD));

        System.out.println("convert(1.0, CENTIMETER, INCH) = " +
                convert(1.0, LengthUnit.CENTIMETER, LengthUnit.INCH));
    }
}