import java.io.BufferedReader;
import java.io.IOException;

public class Parser {

    private DiscordPresence discordPresence = null;

    public Parser(DiscordPresence currentPresence) {
        discordPresence = currentPresence;
    }

    public void readCtl(BufferedReader reader) {
        String line = null;
        try {
            while ((line = reader.readLine()) != null) {
                parse(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void parse(String line) {
        System.out.print("\033\143");
        String[] musicParts = line.split("\\|");
        if (musicParts[0].contains("music.youtube.com")) {
            Song s = new Song(
                musicParts[1],
                musicParts[2],
                musicParts[3],
                musicParts[4]
            );
            System.out.println(s.getSong());
            if (discordPresence != null) {
                discordPresence.setPresence(s.getTitle());
            }
        }
    }
}
