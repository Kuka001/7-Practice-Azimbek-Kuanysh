package Command;

public class NoCommand implements ICommand {
    public void execute() {
        System.out.println("Команда для этого слота не назначена");
    }

    public void undo() {
        System.out.println("Нет команды для отмены");
    }
}