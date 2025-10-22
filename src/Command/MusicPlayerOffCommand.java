package Command;

public class MusicPlayerOffCommand implements ICommand {
    private MusicPlayer musicPlayer;

    public MusicPlayerOffCommand(MusicPlayer musicPlayer) {
        this.musicPlayer = musicPlayer;
    }

    public void execute() {
        musicPlayer.off();
    }

    public void undo() {
        musicPlayer.on();
    }
}