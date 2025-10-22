package Mediator;

public interface IMediator {
    void sendMessage(String message, IUser user, String channel);
    void addUser(IUser user, String channel);
    void sendPrivateMessage(String message, IUser sender, IUser receiver);
}