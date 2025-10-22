package Command;

public class SmartCurtainsOpenCommand implements ICommand {
    private SmartCurtains curtains;

    public SmartCurtainsOpenCommand(SmartCurtains curtains) {
        this.curtains = curtains;
    }

    public void execute() {
        curtains.open();
    }

    public void undo() {
        curtains.close();
    }
}