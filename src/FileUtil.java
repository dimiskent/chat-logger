import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {
    private final String fileName;
    private final File file;
    public FileUtil(String fileName) {
        this.fileName = fileName.isEmpty() ? "chat_log.txt" : fileName;
        file = new File(this.fileName);
    }
    public boolean exists() {
        return file.exists();
    }
    public void delete() {
        if(exists()) {
            file.delete();
        }
    }
    public void addMessage(String message) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.append(message);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Couldn't save message! " + e.getMessage());
        }
    }
}
