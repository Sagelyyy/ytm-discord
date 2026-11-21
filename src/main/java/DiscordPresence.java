import fun.crashsystem.jdrpc.DiscordIPC;
import fun.crashsystem.jdrpc.activity.Activity;
import fun.crashsystem.jdrpc.activity.ActivityType;
import fun.crashsystem.jdrpc.activity.StatusDisplayType;
import java.io.IOException;

public class DiscordPresence {

    final long clientID = Long.parseLong(System.getenv("DISCORD_CLIENT_ID"));
    private DiscordIPC clientConnection = null;

    public void createDiscordConnection() {
        clientConnection = DiscordIPC.create(clientID);
        clientConnection.connect();
    }

    public void disconnect() {
        if (clientConnection != null) {
            clientConnection.disconnect();
        }
    }

    public void setPresence(Song songData) {
        if (clientConnection != null) {
            try {
                Activity activity = new Activity.Builder()
                    .setStatusDisplayType(StatusDisplayType.DETAILS)
                    .setType(ActivityType.LISTENING)
                    .setState(songData.getArtist())
                    .setDetails(songData.getTitle())
                    // .setLargeImage(songData.getArtUrl())
                    // .setSmallImage(songData.getArtUrl(), songData.getAlbum())
                    .setStartTimestamp(System.currentTimeMillis() / 1000L)
                    .build();

                clientConnection.setActivity(activity);
                System.out.println(
                    "Connected: " + clientConnection.isConnected()
                );
                System.out.println("State: " + clientConnection.status());
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.err.println(
                "Error updating presence, not connected to discord."
            );
        }
    }
}
