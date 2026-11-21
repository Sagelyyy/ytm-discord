import fun.crashsystem.jdrpc.DiscordIPC;
import fun.crashsystem.jdrpc.activity.Activity;
import fun.crashsystem.jdrpc.activity.ActivityType;

public class DiscordPresence {

    public void setPresence(String song) {
        long clientId = Long.parseLong(System.getenv("DISCORD_CLIENT_ID"));
        try (DiscordIPC discord = DiscordIPC.create(clientId)) {
            discord.connect();

            Activity activity = new Activity.Builder()
                .setType(ActivityType.LISTENING)
                .setState("Main Menu")
                .setDetails(song)
                .setLargeImage("game-logo", "jDRPC")
                .setStartTimestamp(System.currentTimeMillis() / 1000L)
                .addButton("GitHub", "https://github.com/")
                .build();

            discord.setActivity(activity);
            System.out.println("Connected: " + discord.isConnected());
            System.out.println("State: " + discord.status());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
