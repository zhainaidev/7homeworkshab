package apppatterns;

public class DoorDevice {
    private final String id;
    private boolean open;

    public DoorDevice(String id) { this.id = id; }

    public void openDoor() {
        open = true;
        System.out.println("Door " + id + " OPEN");
    }

    public void closeDoor() {
        open = false;
        System.out.println("Door " + id + " CLOSED");
    }

    public boolean isOpen() { return open; }
}