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
        // System.out.print("\033\143");

        String[] musicParts = line.split("\\|");
        if (musicParts[0].contains("music.youtube.com")) {
            Song s = new Song(
                musicParts[1],
                musicParts[2],
                musicParts[3],
                musicParts[4]
            );
            if (s.getTitle().isBlank()) {
                return;
            }
            if (s.getAlbum().isBlank()) {
                return;
            }

            //AlbumArt al = new AlbumArt();
            //System.out.println(al.getAlbumArt(s.getArtist(), s.getAlbum()));

            if (discordPresence != null) {
                System.out.println(s.getSong());
                discordPresence.setPresence(s);
            }
        }
    }
}
