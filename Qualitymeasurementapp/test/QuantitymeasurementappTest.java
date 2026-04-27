import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_YardToFeet_EquivalentValue() {
        Quantitymeasurementapp.Quantity q1 =
                new Quantitymeasurementapp.Quantity(1.0, Quantitymeasurementapp.LengthUnit.YARD);

        Quantitymeasurementapp.Quantity q2 =
                new Quantitymeasurementapp.Quantity(3.0, Quantitymeasurementapp.LengthUnit.FEET);

        assertTrue(q1.equals(q2), "1 yard should equal 3 feet");
    }
}