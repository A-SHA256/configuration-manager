import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File("resources" + File.separator + "config.ser");
        file.getParentFile().mkdirs();
        Settings s;
        try {
            if (file.createNewFile()) {
                s = new Settings("light", "English", 50);
                saveSettings(file, s);
            } else {
                s = loadSettings(file);
                boolean running = true;
                while (running) {
                    System.out.println("\n1. Modify settings");
                    System.out.println("2. Print settings");
                    System.out.println("3. Exit");
                    int option = sc.nextInt();
                    if (s != null) {
                        switch (option) {
                            case 1 -> {
                                System.out.print("Set theme: ");
                                String theme = sc.next().trim();
                                System.out.print("Set language: ");
                                String language = sc.next().trim();
                                System.out.print("Set volume: ");
                                int volume = sc.nextInt();
                                s = new Settings(theme, language, volume);
                                saveSettings(file, s);
                            }
                            case 2 -> {
                                System.out.println("Theme: " + s.theme);
                                System.out.println("Language: " + s.language);
                                System.out.println("Volume: " + s.volume);
                            }
                            case 3 -> running = false;
                            default -> System.out.println("Incorrect option");
                        }
                    }

                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("File related problem: " + e.getMessage());
        }
    }
    public static void saveSettings(File file, Settings s) throws IOException {
        try(FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(s);
        } catch (IOException e) {
            System.out.println("Save settings problem: " + e.getMessage());
        }
    }

    public static Settings loadSettings(File file) throws ClassNotFoundException {
        Settings s = null;
        try(FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis)) {
            s = (Settings) ois.readObject();
        } catch (ClassNotFoundException | IOException e) {
            System.out.println("Load settings problem: " + e.getMessage());
        }
        return s;
    }
}