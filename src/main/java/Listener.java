import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Listener {

    private DiscordPresence discordPresence = null;
    private static final Logger logger = LoggerFactory.getLogger(
        Listener.class
    );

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
        logger.info("Process builder starting with {}", pb.command());
        pb.redirectErrorStream(true);
        Parser p = new Parser(discordPresence);
        try {
            Process process = pb.start();
            logger.info("player-ctl process successfully started.");
            InputStream is = process.getInputStream();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(is)
            );
            p.readCtl(reader);
        } catch (IOException e) {
            logger.error("Error in creating player-ctl process", e);
        }
    }
}
