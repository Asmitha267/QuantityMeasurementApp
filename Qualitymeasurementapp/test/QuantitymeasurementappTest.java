import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantitymeasurementappTest {

    @Test
    void testConversion_FeetToInches() {
        double result = Quantitymeasurementapp.convert(
                1.0,
                Quantitymeasurementapp.LengthUnit.FEET,
                Quantitymeasurementapp.LengthUnit.INCH
        );

        assertEquals(12.0, result, 1e-6);
    }
}