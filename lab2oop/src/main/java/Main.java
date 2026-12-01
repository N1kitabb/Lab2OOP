import ui.ConsoleInput;
import ui.MainMenu;
import java.io.PrintStream;

public class Main {
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        ConsoleInput input = new ConsoleInput();
        MainMenu menu = new MainMenu(input);
        menu.printMainMenu();
    }
}