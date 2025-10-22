package Command;

import java.util.ArrayList;
import java.util.List;

public class MacroCommand implements ICommand {
    private List<ICommand> commands;

    public MacroCommand() {
        this.commands = new ArrayList<>();
    }

    public void addCommand(ICommand command) {
        commands.add(command);
    }

    @Override
    public void execute() {
        for (ICommand command : commands) {
            command.execute();
        }
    }

    @Override
    public void undo() {
        for (int i = commands.size() - 1; i >= 0; i--) {
            commands.get(i).undo();
        }
    }
}