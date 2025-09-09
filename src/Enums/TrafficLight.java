package Enums;

public enum TrafficLight {
    RED("Stop"),
    YELLOW("Caution"),
    GREEN("Go");

    private final String action;

    TrafficLight(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }
}

