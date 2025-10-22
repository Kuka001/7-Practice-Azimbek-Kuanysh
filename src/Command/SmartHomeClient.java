package Command;

public class SmartHomeClient {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light();
        AirConditioner ac = new AirConditioner();
        TV tv = new TV();
        SmartCurtains curtains = new SmartCurtains();
        MusicPlayer player = new MusicPlayer();

        remote.setCommand(0, new LightOnCommand(livingRoomLight), new LightOffCommand(livingRoomLight));
        remote.setCommand(1, new AirConditionerOnCommand(ac), new AirConditionerOffCommand(ac));
        remote.setCommand(2, new TVOnCommand(tv), new TVOffCommand(tv));
        remote.setCommand(3, new SmartCurtainsOpenCommand(curtains), new SmartCurtainsCloseCommand(curtains));
        remote.setCommand(4, new MusicPlayerOnCommand(player), new MusicPlayerOffCommand(player));

        System.out.println("--- Тестирование отдельных команд и отмены ---");
        remote.onButtonWasPushed(0);
        remote.offButtonWasPushed(0);
        remote.undoButtonWasPushed();

        System.out.println("\n--- Тестирование пустого слота ---");
        remote.onButtonWasPushed(5);

        System.out.println("\n--- Тестирование макрокоманд ---");
        MacroCommand partyMode = new MacroCommand();
        partyMode.addCommand(new LightOnCommand(livingRoomLight));
        partyMode.addCommand(new TVOnCommand(tv));
        partyMode.addCommand(new MusicPlayerOnCommand(player));

        remote.setCommand(6, partyMode, new NoCommand());
        remote.onButtonWasPushed(6);
        remote.undoButtonWasPushed();

        System.out.println("\n--- Запись макрокоманды с пульта ---");
        remote.startRecording();
        remote.onButtonWasPushed(0);
        remote.onButtonWasPushed(3);
        MacroCommand recordedMacro = remote.stopRecording();
        System.out.println("Воспроизведение записанной макрокоманды:");
        recordedMacro.execute();
    }
}