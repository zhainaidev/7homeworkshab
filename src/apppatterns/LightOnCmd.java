package apppatterns;

public class LightOnCmd implements ICommand {
    private final LightDevice device;

    public LightOnCmd(LightDevice device) { this.device = device; }

    @Override
    public void execute() { device.switchOn(); }

    @Override
    public void undo() { device.switchOff(); }
}