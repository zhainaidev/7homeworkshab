package apppatterns;

import java.util.ArrayList;
import java.util.List;

public class MacroCmd implements ICommand {
    private final List<ICommand> items = new ArrayList<>();

    public void add(ICommand c) { items.add(c); }

    @Override
    public void execute() {
        for (ICommand c : items) c.execute();
    }

    @Override
    public void undo() {
        for (int i = items.size() - 1; i >= 0; i--) items.get(i).undo();
    }
}