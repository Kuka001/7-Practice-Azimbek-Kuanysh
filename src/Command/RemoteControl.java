package Command;

import java.util.Stack;

public class RemoteControl {
    private ICommand[] onCommands;
    private ICommand[] offCommands;
    private Stack<ICommand> commandHistory;
    private MacroCommand recordableMacro;
    private boolean isRecording = false;

    public RemoteControl() {
        onCommands = new ICommand[7];
        offCommands = new ICommand[7];
        ICommand noCommand = new NoCommand();
        for (int i = 0; i < 7; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
        commandHistory = new Stack<>();
    }

    public void setCommand(int slot, ICommand onCommand, ICommand offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void onButtonWasPushed(int slot) {
        if (isRecording) {
            recordableMacro.addCommand(onCommands[slot]);
        } else {
            onCommands[slot].execute();
            commandHistory.push(onCommands[slot]);
        }
    }

    public void offButtonWasPushed(int slot) {
        if (isRecording) {
            recordableMacro.addCommand(offCommands[slot]);
        } else {
            offCommands[slot].execute();
            commandHistory.push(offCommands[slot]);
        }
    }

    public void undoButtonWasPushed() {
        if (!commandHistory.isEmpty()) {
            ICommand lastCommand = commandHistory.pop();
            lastCommand.undo();
        } else {
            System.out.println("Нет команд для отмены");
        }
    }

    public void startRecording() {
        isRecording = true;
        recordableMacro = new MacroCommand();
        System.out.println("Запись макрокоманды начата");
    }

    public MacroCommand stopRecording() {
        isRecording = false;
        System.out.println("Запись макрокоманды завершена");
        return recordableMacro;
    }
}