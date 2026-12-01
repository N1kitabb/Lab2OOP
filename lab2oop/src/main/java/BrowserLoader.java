import java.awt.Desktop;
import java.net.URI;

public class BrowserLoader {
    public void openLink(long pageId){
        String url = "https://ru.wikipedia.org/w/index.php?curid=" + pageId;
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)){
                Desktop.getDesktop().browse(new URI(url));
                System.out.println("Статья открыта.");
            }
            else {
                System.out.println("Браузер не поддерживается");
            }
        }
        catch (Exception e){
            System.out.println("Не удалось открыть браузер: " + e.getMessage());
        }
    }
}
