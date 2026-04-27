import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_FeetToInch_EquivalentValue() {
        Quantitymeasurementapp.Quantity q1 =
                new Quantitymeasurementapp.Quantity(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.Quantity q2 =
                new Quantitymeasurementapp.Quantity(12.0, Quantitymeasurementapp.LengthUnit.INCH);

        assertTrue(q1.equals(q2), "1 foot should equal 12 inches");
    }
}