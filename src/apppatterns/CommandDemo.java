package apppatterns;

public class CommandDemo {
    public static void main(String[] args) {
        LightDevice l1 = new LightDevice("LivingRoom");
        DoorDevice d1 = new DoorDevice("Front");
        ThermostatDevice t1 = new ThermostatDevice("Hall", 22);

        RemoteController remote = new RemoteController(4);

        remote.assign(0, new LightOnCmd(l1), new LightOffCmd(l1));
        remote.assign(1, new DoorOpenCmd(d1), new DoorCloseCmd(d1));
        remote.assign(2, new TempUpCmd(t1, 2), new TempDownCmd(t1, 2));

        remote.pressOn(0);
        remote.pressOn(1);
        remote.pressOn(2);

        remote.pressUndo();
        remote.pressRedo();

        MacroCmd evening = new MacroCmd();
        evening.add(new LightOnCmd(l1));
        evening.add(new DoorCloseCmd(d1));
        evening.add(new TempDownCmd(t1, 1));

        remote.assign(3, evening, null);
        remote.pressOn(3);
        remote.pressUndo();
    }
}