import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuantitymeasurementappTest {

    @Test
    void testAddition_ExplicitTargetUnit_Feet() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result = l1.add(l2, Quantitymeasurementapp.LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Inches() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result = l1.add(l2, Quantitymeasurementapp.LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.0001);
    }

    @Test
    void testAddition_ExplicitTargetUnit_Yards() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        Quantitymeasurementapp.QuantityLength result = l1.add(l2, Quantitymeasurementapp.LengthUnit.YARDS);

        // 2 feet = 0.666666 yards
        assertEquals(0.666666, result.getValue(), 0.0001);
    }

    @Test
    void testConversion_FeetToInches() {
        Quantitymeasurementapp.QuantityLength l =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength result =
                l.convertTo(Quantitymeasurementapp.LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 0.0001);
    }

    @Test
    void testEquality_FeetAndInches() {
        Quantitymeasurementapp.QuantityLength l1 =
                new Quantitymeasurementapp.QuantityLength(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.QuantityLength l2 =
                new Quantitymeasurementapp.QuantityLength(12.0, Quantitymeasurementapp.LengthUnit.INCHES);

        assertTrue(l1.equals(l2));
    }
}