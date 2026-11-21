import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Listener {

    private DiscordPresence discordPresence = null;

    public Listener(DiscordPresence currentPresence) {
        discordPresence = currentPresence;
    }

    public void createListener() {
        ProcessBuilder pb = new ProcessBuilder(
            "playerctl",
            "metadata",
            "--format",
            "{{xesam:url}}|{{artist}}|{{album}}|{{title}}|{{status}}|{{mpris:artUrl}}",
            "--follow"
        );
        listen(pb);
    }

    void listen(ProcessBuilder pb) {
        pb.redirectErrorStream(true);
        Parser p = new Parser(discordPresence);
        try {
            Process process = pb.start();
            InputStream is = process.getInputStream();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(is)
            );
            p.readCtl(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
