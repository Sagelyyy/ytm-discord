import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Listener {

    public void createListener() {
        ProcessBuilder pb = new ProcessBuilder(
            "playerctl",
            "metadata",
            "--format",
            "{{xesam:url}}|{{artist}}|{{album}}|{{title}}|{{status}}",
            "--follow"
        );
        listen(pb);
    }

    void listen(ProcessBuilder pb) {
        pb.redirectErrorStream(true);
        Parser p = new Parser();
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
