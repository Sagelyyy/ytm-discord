import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;

public class ytMusic {

    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder(
            "playerctl",
            "metadata",
            "--format",
            "{{xesam:url}}|{{artist}}|{{album}}|{{title}}|{{status}}",
            "--follow"
        );
        pb.redirectErrorStream(true);
        try {
            HashMap<String, String> musicData = new HashMap<>();
            Process process = pb.start();
            InputStream is = process.getInputStream();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(is)
            );

            String line = null;
            while ((line = reader.readLine()) != null) {
                System.out.print("\033\143");
                String[] musicParts = line.split("\\|");
                if (musicParts[0].contains("music.youtube.com")) {
                    musicData.put("Artist", musicParts[1]);
                    musicData.put("Album", musicParts[2]);
                    musicData.put("Title", musicParts[3]);
                    musicData.put("Status", musicParts[4]);
                    musicData.forEach((key, value) -> {
                        System.out.println(key + ": " + value);
                    });
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
