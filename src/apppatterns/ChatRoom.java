package apppatterns;

import java.util.*;

public class ChatRoom implements IMediatorRoom {
    private final Map<String, Set<Participant>> channels = new HashMap<>();
    private final Set<Participant> users = new HashSet<>();

    @Override
    public void register(Participant p) {
        users.add(p);
        System.out.println(p.getName() + " joined system");
    }

    @Override
    public void unregister(Participant p) {
        users.remove(p);
        for (Set<Participant> s : channels.values()) s.remove(p);
        System.out.println(p.getName() + " left system");
    }

    @Override
    public void sendToAll(String channel, String msg, Participant from) {
        Set<Participant> list = channels.get(channel);
        if (list == null) { System.out.println("Channel not found"); return; }
        for (Participant p : new ArrayList<>(list)) {
            if (!p.equals(from)) p.receive(channel, from.getName(), msg);
        }
    }

    @Override
    public void sendPrivate(String toName, String msg, Participant from) {
        for (Participant p : users) {
            if (p.getName().equals(toName)) {
                p.receive(null, from.getName(), msg);
                return;
            }
        }
        System.out.println("User not found: " + toName);
    }

    @Override
    public void createChannel(String channel) { channels.putIfAbsent(channel, new HashSet<>()); }

    @Override
    public void joinChannel(String channel, Participant p) {
        channels.computeIfAbsent(channel, k -> new HashSet<>()).add(p);
        System.out.println(p.getName() + " joined " + channel);
    }

    @Override
    public void leaveChannel(String channel, Participant p) {
        Set<Participant> s = channels.get(channel);
        if (s != null && s.remove(p)) System.out.println(p.getName() + " left " + channel);
    }
}