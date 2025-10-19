package apppatterns;

public class LightOffCmd implements ICommand {
    private final LightDevice device;

    public LightOffCmd(LightDevice device) { this.device = device; }

    @Override
    public void execute() { device.switchOff(); }

    @Override
    public void undo() { device.switchOn(); }
}