public class Bogie {
}package app;

import java.util.*;

public class TrainConsistManagementApp {

    // UC10 Method (important for testing)
    public static int calculateTotalSeats(List<Bogie> bogies) {
        return bogies.stream()
                .map(Bogie::getCapacity)     // extract capacity
                .reduce(0, Integer::sum);   // sum
    }

    public static void main(String[] args) {

        List<Bogie> bogies = Arrays.asList(
                new Bogie("B1", "Sleeper", 72),
                new Bogie("B2", "AC Chair", 60),
                new Bogie("B3", "Sleeper", 72),
                new Bogie("B4", "First Class", 40),
                new Bogie("B5", "AC Chair", 60)
        );

        int totalSeats = calculateTotalSeats(bogies);

        System.out.println("Total Seating Capacity: " + totalSeats);
    }
}
