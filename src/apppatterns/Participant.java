package apppatterns;

public class Participant {
    private final String name;
    private final IMediatorRoom mediator;

    public Participant(String name, IMediatorRoom mediator) {
        this.name = name;
        this.mediator = mediator;
        mediator.register(this);
    }

    public String getName() { return name; }

    public void sendChannel(String channel, String msg) { mediator.sendToAll(channel, msg, this); }

    public void sendPrivate(String toName, String msg) { mediator.sendPrivate(toName, msg, this); }

    public void join(String channel) { mediator.joinChannel(channel, this); }

    public void leave(String channel) { mediator.leaveChannel(channel, this); }

    public void receive(String channel, String from, String msg) {
        if (channel == null) {
            System.out.println("[PM] " + from + " -> " + name + ": " + msg);
        } else {
            System.out.println("[" + channel + "] " + from + " -> " + name + ": " + msg);
        }
    }
}