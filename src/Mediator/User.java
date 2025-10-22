package Mediator;

public class User implements IUser {
    private IMediator mediator;
    private String name;

    public User(IMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void send(String message, String channel) {
        System.out.println(this.name + " отправляет сообщение в канал '" + channel + "': " + message);
        mediator.sendMessage(message, this, channel);
    }

    public void sendPrivate(String message, IUser receiver) {
        System.out.println(this.name + " отправляет приватное сообщение для " + receiver.getName() + ": " + message);
        mediator.sendPrivateMessage(message, this, receiver);
    }

    @Override
    public void receive(String message) {
        System.out.println(this.name + " получил(а) сообщение: " + message);
    }
}