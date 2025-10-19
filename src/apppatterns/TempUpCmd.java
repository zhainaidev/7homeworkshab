package apppatterns;

public class TempUpCmd implements ICommand {
    private final ThermostatDevice thermo;
    private final int delta;

    public TempUpCmd(ThermostatDevice thermo, int delta) { this.thermo = thermo; this.delta = delta; }

    @Override
    public void execute() { thermo.increase(delta); }

    @Override
    public void undo() { thermo.decrease(delta); }
}