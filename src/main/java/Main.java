public class Main {

    public static void main(String[] args) {
        DiscordPresence d = new DiscordPresence();
        d.createDiscordConnection();

        Listener l = new Listener(d);
        l.createListener();
    }
}
