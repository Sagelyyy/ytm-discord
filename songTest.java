public class songTest {

    public static void main(String[] args) {
        Song s1 = new Song(
            "Gracie Abrams",
            "Daughter from Hell",
            "Look at My Life",
            "playing"
        );

        String errTitle = "Lok at my Life";
        assert s1.getTitle().equals(errTitle) : "\nExpected: " +
            s1.getTitle() +
            "\n" +
            " Actual: " +
            errTitle;

        String errArtist = "";
        assert s1.getArtist().equals(errArtist) : "\nExpected: " +
            s1.getArtist() +
            "\n" +
            " Actual: " +
            errArtist;
    }
}
