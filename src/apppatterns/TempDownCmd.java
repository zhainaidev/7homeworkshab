package apppatterns;

public class TempDownCmd implements ICommand {
    private final ThermostatDevice thermo;
    private final int delta;

    public TempDownCmd(ThermostatDevice thermo, int delta) { this.thermo = thermo; this.delta = delta; }

    @Override
    public void execute() { thermo.decrease(delta); }

    @Override
    public void undo() { thermo.increase(delta); }
}