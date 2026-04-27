import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue_Inches() {
        assertTrue(
                Quantitymeasurementapp.compareInches(1.0, 1.0),
                "1.0 inch should be equal to 1.0 inch"
        );
    }
}