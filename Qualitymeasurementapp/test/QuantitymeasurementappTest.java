package Quantitymeasurementapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTestUC9 {

    private static final double EPSILON = 0.0001;

    // =========================
    // EQUALITY TESTS
    // =========================

    @Test
    void testKgToKgEquality() {
        assertEquals(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
        );
    }

    @Test
    void testKgToGramEquality() {
        assertEquals(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM)
        );
    }

    @Test
    void testGramToKgEquality() {
        assertEquals(
                new QuantityWeight(1000.0, WeightUnit.GRAM),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
        );
    }

    @Test
    void testPoundToKgEquality() {
        assertEquals(
                new QuantityWeight(2.20462, WeightUnit.POUND),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
        );
    }

    // =========================
    // CONVERSION TESTS
    // =========================

    @Test
    void testConvertKgToGram() {
        QuantityWeight result = new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .convertTo(WeightUnit.GRAM);

        assertEquals(1000.0, result.getValue(), EPSILON);
    }

    @Test
    void testConvertKgToPound() {
        QuantityWeight result = new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                .convertTo(WeightUnit.POUND);

        assertEquals(2.20462, result.getValue(), 0.0001);
    }

    // =========================
    // ADDITION (DEFAULT)
    // =========================

    @Test
    void testAddKgKg() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(2.0, WeightUnit.KILOGRAM)
        );

        assertEquals(3.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddKgGram() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM)
        );

        assertEquals(2.0, result.getValue(), EPSILON);
    }

    // =========================
    // ADDITION (TARGET UNIT)
    // =========================

    @Test
    void testAddTargetGram() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM),
                WeightUnit.GRAM
        );

        assertEquals(2000.0, result.getValue(), EPSILON);
    }

    @Test
    void testAddTargetPound() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                WeightUnit.POUND
        );

        assertEquals(4.40924, result.getValue(), 0.0001);
    }

    // =========================
    // EDGE CASES
    // =========================

    @Test
    void testNegativeAddition() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(5.0, WeightUnit.KILOGRAM),
                new QuantityWeight(-2.0, WeightUnit.KILOGRAM)
        );

        assertEquals(3.0, result.getValue(), EPSILON);
    }

    @Test
    void testZeroAddition() {
        QuantityWeight result = QuantityWeight.add(
                new QuantityWeight(5.0, WeightUnit.KILOGRAM),
                new QuantityWeight(0.0, WeightUnit.GRAM)
        );

        assertEquals(5.0, result.getValue(), EPSILON);
    }

    // =========================
    // INVALID CASES
    // =========================

    @Test
    void testNullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(1.0, null));
    }

    @Test
    void testNullAddition() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityWeight.add(
                        new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                        null
                ));
    }
}