public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Нурбек", "nurbek@mail.com", "Admin"));
        manager.addUser(new User("Зарина", "zarina@mail.com", "User"));
        System.out.println("Пользователи добавлены.");

        manager.updateUser("zarina@mail.com", "Zarina Saxan", "Admin");
        System.out.println("Данные Зарины обновлены.");

        manager.removeUser("ivan@mail.com");
        System.out.println("Иван удален из системы.");

    }
}