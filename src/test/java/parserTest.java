import java.io.BufferedReader;
import java.io.StringReader;

public class parserTest {

    public static void main(String[] args) {
        String ctlData =
            "http://music.youtube.com|gracie abrhams|daughter from hell|look at my life|playing";

        StringReader ctlInput = new StringReader(ctlData);
        BufferedReader rdr = new BufferedReader(ctlInput);

        Parser p = new Parser();
    }
}
