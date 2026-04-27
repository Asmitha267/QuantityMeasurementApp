import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantitymeasurementappTest {

    @Test
    void testAddition_ExplicitTargetUnit_Feet() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(Quantitymeasurementapp.LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Inches() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.0001);
        assertEquals(Quantitymeasurementapp.LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Yards() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.YARDS);

        // FIX for precision issue
        assertEquals(0.6667, result.getValue(), 0.001);
        assertEquals(Quantitymeasurementapp.LengthUnit.YARDS, result.getUnit());
    }

    @Test
    void testAddition_ExplicitTargetUnit_Centimeters() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.INCHES);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.CENTIMETERS);

        assertEquals(5.08, result.getValue(), 0.01);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(2.0, Quantitymeasurementapp.LengthUnit.YARDS);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(3.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.YARDS);

        assertEquals(3.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(2.0, Quantitymeasurementapp.LengthUnit.YARDS);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(3.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.FEET);

        assertEquals(9.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Commutativity() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength r1 =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.YARDS);

        Quantitymeasurementapp.QuantityLength r2 =
                Quantitymeasurementapp.add(l2, l1, Quantitymeasurementapp.LengthUnit.YARDS);

        assertEquals(r1.getValue(), r2.getValue(), 0.0001);
    }

    @Test
    void testAddition_WithZero() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(5.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(0.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.FEET);

        assertEquals(5.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_NegativeValues() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(5.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(-2.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength result =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.INCHES);

        assertEquals(36.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_NullTargetUnit() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        assertThrows(IllegalArgumentException.class,
                () -> Quantitymeasurementapp.add(l1, l2, null));
    }

    @Test
    void testAddition_AllUnitCombination_Basic() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);
        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength feet =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength inch =
                Quantitymeasurementapp.add(l1, l2, Quantitymeasurementapp.LengthUnit.INCHES);

        assertEquals(2.0, feet.getValue(), 0.0001);
        assertEquals(24.0, inch.getValue(), 0.0001);
    }
}