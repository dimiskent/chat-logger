import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        Input input = new Input();
        FileUtil fileUtil = new FileUtil("chat_log.txt");

        if(fileUtil.exists()) {
            boolean answer = input.getValidString("File exists! Delete? y/N").charAt(0) == 'y';
            if(answer) fileUtil.delete();
        }

        String[] users = new String[2];
        for(int i = 0; i < users.length; i++) {
            users[i] = input.getValidString("Username " + (i+1));
        }
        int turn = 0;
        while (true) {
            String messageInput = input.getValidString("Now chatting as " + (users[turn]));
            if(messageInput.equalsIgnoreCase("exit")) break;
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            StringBuilder sb = new StringBuilder(formatter.format(now));
            sb.append(" ").append(users[turn]).append(": ").append(messageInput);
            System.out.println(sb);
            fileUtil.addMessage(sb.toString());
            turn++;
            if(turn > users.length-1) turn = 0;
        }
        System.out.println("Bye!");
        input.close();
    }
}
