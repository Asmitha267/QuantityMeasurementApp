package app;

public class TrainConsistManagementApp {
    private final String type;
    private final int capacity;

    public TrainConsistManagementApp(String name, String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    public static boolean isValidTrainID(String train12) {
        return false;
    }

    public static void isValidCargoCode(String s) {
        return ;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getType() {
        return type;
    }
}