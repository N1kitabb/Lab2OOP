import java.util.List;
public class MainMenu {
    private final ConsoleInput input;
    private final WikiLinkMaker wikiLinkMaker;
    private final BrowserLoader browserLoader;
    public MainMenu(ConsoleInput input) {
        this.input = input;
        this.wikiLinkMaker = new WikiLinkMaker();
        this.browserLoader = new BrowserLoader();
    }

    public void printMainMenu() {
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n--- Поиск в Википедии ---");
            System.out.println("1. Найти статью");
            System.out.println("0. Выход");
            choice = input.readInt("> ");
            switch (choice) {
                case 1 -> searchAndChoose();
                case 0 -> System.out.println("Выход...");
                default -> System.out.println("Неверная команда.");
            }
        }
    }
    private void searchAndChoose() {
        String query = input.readString("Введите поисковый запрос: ");

        try {
            System.out.println("Ищем...");
            List<Link> results = wikiLinkMaker.search(query);

            if (results.isEmpty()) {
                System.out.println("Ничего не найдено. Попробуйте другой запрос.");
                return;
            }

            System.out.println("\n--- Результаты поиска ---");
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i).getTitle());
            }

            System.out.println("0. Назад в меню");
            int choice = input.readInt("Выберите статью для открытия: ");

            if (choice > 0 && choice <= results.size()) {
                Link selected = results.get(choice - 1);
                browserLoader.openLink(selected.getPageid());
            }

        } catch (Exception e) {
            System.out.println("Ошибка при поиске: " + e.getMessage());
        }
    }
}