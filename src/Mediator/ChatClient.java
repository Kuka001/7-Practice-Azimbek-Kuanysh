package Mediator;

public class ChatClient {
    public static void main(String[] args) {
        ChannelMediator mediator = new ChannelMediator();

        User user1 = new User(mediator, "Алиса");
        User user2 = new User(mediator, "Боб");
        User user3 = new User(mediator, "Чарли");
        User user4 = new User(mediator, "Давид");

        mediator.addUser(user1, "Общий");
        mediator.addUser(user2, "Общий");
        mediator.addUser(user3, "Разработка");

        System.out.println("\n--- Отправка сообщений в каналах ---");
        user1.send("Привет всем!", "Общий");
        user3.send("Начинаем работу над новой фичей.", "Разработка");

        System.out.println("\n--- Кросс-канальная отправка ---");
        user2.send("Есть кто в разработке?", "Разработка");

        System.out.println("\n--- Приватные сообщения ---");
        user1.sendPrivate("Боб, как дела?", user2);

        System.out.println("\n--- Обработка ошибок ---");
        user4.send("Тестовое сообщение", "НесуществующийКанал");
        user4.send("Снова я", "Общий");

        System.out.println("\n--- Команды администратора ---");
        mediator.blockUser("Алиса");
        user1.send("Меня заблокировали?", "Общий");
    }
}