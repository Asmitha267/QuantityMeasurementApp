package app;

import org.junit.Test;
import java.util.*;

import static org.junit.Assert.*;

public class TrainConsistManagementAppTest {

    // Helper method to create sample data
    private List<Bogie> createBogies() {
        return Arrays.asList(
                new Bogie("B1", "Sleeper", 72),
                new Bogie("B2", "AC Chair", 60),
                new Bogie("B3", "Sleeper", 72),
                new Bogie("B4", "First Class", 40),
                new Bogie("B5", "AC Chair", 60)
        );
    }

    // ✅ Total Seat Calculation
    @Test
    public void testReduce_TotalSeatCalculation() {
        int total = TrainConsistManagementApp.calculateTotalSeats(createBogies());
        assertEquals(304, total);
    }

    // ✅ Multiple Bogies
    @Test
    public void testReduce_MultipleBogiesAggregation() {
        int total = TrainConsistManagementApp.calculateTotalSeats(createBogies());
        assertTrue(total > 0);
    }

    // ✅ Single Bogie
    @Test
    public void testReduce_SingleBogieCapacity() {
        List<Bogie> bogies = Collections.singletonList(
                new Bogie("B1", "Sleeper", 72)
        );

        int total = TrainConsistManagementApp.calculateTotalSeats(bogies);
        assertEquals(72, total);
    }

    // ✅ Empty List
    @Test
    public void testReduce_EmptyBogieList() {
        List<Bogie> bogies = new ArrayList<>();

        int total = TrainConsistManagementApp.calculateTotalSeats(bogies);
        assertEquals(0, total);
    }

    // ✅ Correct Capacity Extraction
    @Test
    public void testReduce_CorrectCapacityExtraction() {
        int expected = 72 + 60 + 72 + 40 + 60;

        int total = TrainConsistManagementApp.calculateTotalSeats(createBogies());
        assertEquals(expected, total);
    }

    // ✅ All Bogies Included
    @Test
    public void testReduce_AllBogiesIncluded() {
        int total = TrainConsistManagementApp.calculateTotalSeats(createBogies());
        assertEquals(304, total);
    }

    // ✅ Original List Unchanged
    @Test
    public void testReduce_OriginalListUnchanged() {
        List<Bogie> bogies = createBogies();

        int sizeBefore = bogies.size();
        TrainConsistManagementApp.calculateTotalSeats(bogies);
        int sizeAfter = bogies.size();

        assertEquals(sizeBefore, sizeAfter);
    }
}