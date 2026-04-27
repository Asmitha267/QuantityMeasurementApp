import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue() {
        Quantitymeasurementapp.Feet f1 = new Quantitymeasurementapp.Feet(1.0);
        Quantitymeasurementapp.Feet f2 = new Quantitymeasurementapp.Feet(1.0);

        assertTrue(f1.equals(f2), "1.0 ft should be equal to 1.0 ft");
    }
}