class Song {

    private String artist;
    private String album;
    private String title;
    private String playerStatus;
    private String artUrl;

    public Song(
        String currentArtist,
        String currentAlbum,
        String currentTitle,
        String currentPlayerStatus,
        String currentArt
    ) {
        artist = currentArtist;
        album = currentAlbum;
        title = currentTitle;
        playerStatus = currentPlayerStatus;
        artUrl = currentArt;
    }

    public String getSong() {
        String formattedData = String.format(
            "Current Song: %1$s - %2$s",
            artist,
            title
        );
        return formattedData;
    }

    public String getArtist() {
        return artist;
    }

    public String getTitle() {
        return title;
    }

    public String getAlbum() {
        return album;
    }

    public String getPlayerStatus() {
        return playerStatus;
    }

    public String getArtUrl() {
        return artUrl;
    }
}
