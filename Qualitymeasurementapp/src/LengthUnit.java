public enum LengthUnit {

    INCHES(1.0),
    FEET(12.0),
    YARDS(36.0),
    CENTIMETERS(0.393701); // 1 cm = 0.393701 inches

    private final double conversionFactorToInches;

    LengthUnit(double conversionFactorToInches) {
        this.conversionFactorToInches = conversionFactorToInches;
    }

    public double getConversionFactor() {
        return conversionFactorToInches;
    }

    // Convert any unit → inches (base unit)
    public double toInches(double value) {
        return value * conversionFactorToInches;
    }

    // Convert inches → target unit
    public double fromInches(double inches) {
        return inches / conversionFactorToInches;
    }
}