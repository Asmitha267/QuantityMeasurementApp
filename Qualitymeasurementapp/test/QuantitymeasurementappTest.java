import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantitymeasurementappTest {

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        Quantitymeasurementapp.Quantity q1 =
                new Quantitymeasurementapp.Quantity(1.0, Quantitymeasurementapp.LengthUnit.FEET);

        Quantitymeasurementapp.Quantity q2 =
                new Quantitymeasurementapp.Quantity(12.0, Quantitymeasurementapp.LengthUnit.INCH);

        Quantitymeasurementapp.Quantity result = q1.add(q2);

        assertEquals(
                new Quantitymeasurementapp.Quantity(2.0, Quantitymeasurementapp.LengthUnit.FEET),
                result,
                "1 ft + 12 inch should equal 2 ft"
        );
    }
}