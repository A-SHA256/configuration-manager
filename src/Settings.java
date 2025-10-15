import java.io.*;

public class Settings implements Serializable {
    String theme, language;
    int volume;
    Settings(String theme, String language, int volume) {
        this.theme = theme;
        this.language = language;
        this.volume = volume;
    }
}
