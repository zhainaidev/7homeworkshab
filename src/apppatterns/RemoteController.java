package apppatterns;

import java.util.Stack;

public class RemoteController {
    private final ICommand[] slotOn;
    private final ICommand[] slotOff;
    private final Stack<ICommand> undoStack = new Stack<>();
    private final Stack<ICommand> redoStack = new Stack<>();

    public RemoteController(int slots) {
        slotOn = new ICommand[slots];
        slotOff = new ICommand[slots];
    }

    public void assign(int slot, ICommand on, ICommand off) {
        if (slot < 0 || slot >= slotOn.length) return;
        slotOn[slot] = on;
        slotOff[slot] = off;
    }

    public void pressOn(int slot) {
        ICommand c = get(slotOn, slot);
        if (c == null) { System.out.println("No ON command"); return; }
        c.execute();
        undoStack.push(c);
        redoStack.clear();
    }

    public void pressOff(int slot) {
        ICommand c = get(slotOff, slot);
        if (c == null) { System.out.println("No OFF command"); return; }
        c.execute();
        undoStack.push(c);
        redoStack.clear();
    }

    public void pressUndo() {
        if (undoStack.isEmpty()) { System.out.println("Nothing to undo"); return; }
        ICommand c = undoStack.pop();
        c.undo();
        redoStack.push(c);
    }

    public void pressRedo() {
        if (redoStack.isEmpty()) { System.out.println("Nothing to redo"); return; }
        ICommand c = redoStack.pop();
        c.execute();
        undoStack.push(c);
    }

    private ICommand get(ICommand[] arr, int idx) {
        if (idx < 0 || idx >= arr.length) return null;
        return arr[idx];
    }
}