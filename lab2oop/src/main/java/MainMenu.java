public class MainMenu {
    private final ConsoleInput input;
    public MainMenu(ConsoleInput input) {
        this.input = input;
    }

    public void printMainMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Поиск в Википедии ---");
            System.out.println("1. Найти статью");
            System.out.println("0. Выход");

            choice = input.readInt("> ");

            switch (choice) {
                case 1 -> {
                }
                case 0 -> System.out.println("Выход...");
                default -> System.out.println("Неверная команда.");
            }
        }
    }
}