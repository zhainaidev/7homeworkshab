package apppatterns;

public interface IMediatorRoom {
    void register(Participant p);
    void unregister(Participant p);
    void sendToAll(String channel, String msg, Participant from);
    void sendPrivate(String toName, String msg, Participant from);
    void createChannel(String channel);
    void joinChannel(String channel, Participant p);
    void leaveChannel(String channel, Participant p);
}