package apppatterns;

public class DoorCloseCmd implements ICommand {
    private final DoorDevice door;

    public DoorCloseCmd(DoorDevice door) { this.door = door; }

    @Override
    public void execute() { door.closeDoor(); }

    @Override
    public void undo() { door.openDoor(); }
}