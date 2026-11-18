import java.io.BufferedReader;
import java.io.IOException;

public class Parser {

    public void parse(BufferedReader reader) {
        String line = null;
        try {
            while ((line = reader.readLine()) != null) {
                {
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
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
