package kz.kaznu.nursultan;

public class MainApp {

    public static void main(String[] args) {
        User[] users = {
                new User("Аймамбетов", "Нурсултан", "Даниярович", 2004, "NyraFyra@mail.ru"),
                new User("Громов", "Борис", "Денисович", 1923, "CoolGuy@mail.ru"),
                new User("Гуляев", "Аскар", "Донатович", 1990, "Terminator@mail.ru"),
                new User("Айбасов", "Диас", "Ержанович", 1950, "Badboy@mail.ru"),
                new User("Скворцов", "Олег", "Петросянович", 1939, "Wisdom@mail.ru")
        };
        for (int i = 0; i < users.length; i++) {
            if (2025 - users[i].getBirthYear() > 40) {
                users[i].info();
            }
            System.out.println();
        }

        Box box = new Box(3, 3, 3, "red", "пусто", false);
        box.info();
        box.open();
        box.paint("black");
        box.putItem("pen");
        box.putItem("note");
        box.close();
        box.getItem("pen");
        box.open();
        box.getItem("pen");
        box.info();
        box.putItem("pencil");
        box.close();
        box.info();

    }

}
