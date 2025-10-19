package apppatterns;

public class DoorOpenCmd implements ICommand {
    private final DoorDevice door;

    public DoorOpenCmd(DoorDevice door) { this.door = door; }

    @Override
    public void execute() { door.openDoor(); }

    @Override
    public void undo() { door.closeDoor(); }
}