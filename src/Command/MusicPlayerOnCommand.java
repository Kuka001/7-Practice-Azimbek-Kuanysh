package Command;

public class MusicPlayerOnCommand implements ICommand {
    private MusicPlayer musicPlayer;

    public MusicPlayerOnCommand(MusicPlayer musicPlayer) {
        this.musicPlayer = musicPlayer;
    }

    public void execute() {
        musicPlayer.on();
    }

    public void undo() {
        musicPlayer.off();
    }
}