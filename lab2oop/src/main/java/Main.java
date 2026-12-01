import java.awt.Desktop;
import java.net.URI;

public void openBrowser(String url) {
    try {
        Desktop.getDesktop().browse(new URI(url));
    } catch (Exception e) {
        System.out.println("Не удалось открыть браузер: " + e.getMessage());
    }
}