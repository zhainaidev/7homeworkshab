package apppatterns;

public interface ICommand {
    void execute();
    void undo();
}