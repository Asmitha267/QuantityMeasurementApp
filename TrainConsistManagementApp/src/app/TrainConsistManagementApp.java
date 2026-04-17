package app;

public class TrainConsistManagementApp {
    private final String type;
    private final int capacity;

    public TrainConsistManagementApp(String name, String type, int capacity) {
        this.type = type;
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getType() {
        return type;
    }
}