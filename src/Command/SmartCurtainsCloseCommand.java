package Command;

public class SmartCurtainsCloseCommand implements ICommand {
    private SmartCurtains curtains;

    public SmartCurtainsCloseCommand(SmartCurtains curtains) {
        this.curtains = curtains;
    }

    public void execute() {
        curtains.close();
    }

    public void undo() {
        curtains.open();
    }
}