package Mediator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChannelMediator implements IMediator {
    private Map<String, List<IUser>> channels;
    private Map<String, Boolean> blockedUsers;

    public ChannelMediator() {
        this.channels = new HashMap<>();
        this.blockedUsers = new HashMap<>();
    }

    @Override
    public void addUser(IUser user, String channel) {
        channels.computeIfAbsent(channel, k -> new ArrayList<>()).add(user);
        System.out.println(user.getName() + " присоединился к каналу '" + channel + "'");
        sendMessage(user.getName() + " присоединился к чату.", user, channel);
    }

    @Override
    public void sendMessage(String message, IUser sender, String channel) {
        if (blockedUsers.getOrDefault(sender.getName(), false)) {
            sender.receive("Вы заблокированы и не можете отправлять сообщения.");
            return;
        }

        if (!channels.containsKey(channel)) {
            System.out.println("Ошибка: Канал '" + channel + "' не существует. Создание нового канала.");
            addUser(sender, channel);
        }

        boolean isUserInChannel = channels.get(channel).stream().anyMatch(u -> u.getName().equals(sender.getName()));
        if (!isUserInChannel) {
            sender.receive("Вы не состоите в канале '" + channel + "' и не можете отправлять в него сообщения.");
            return;
        }

        for (IUser user : channels.get(channel)) {
            if (user != sender) {
                user.receive("[" + channel + "] " + sender.getName() + ": " + message);
            }
        }
    }

    @Override
    public void sendPrivateMessage(String message, IUser sender, IUser receiver) {
        receiver.receive("[Приватное] " + sender.getName() + ": " + message);
    }

    public void blockUser(String userName) {
        blockedUsers.put(userName, true);
        System.out.println("Администратор заблокировал пользователя " + userName);
    }
}