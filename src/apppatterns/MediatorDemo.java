package apppatterns;

public class MediatorDemo {
    public static void main(String[] args) {
        ChatRoom room = new ChatRoom();

        room.createChannel("general");
        room.createChannel("dev");

        Participant a = new Participant("Aida", room);
        Participant b = new Participant("Bulat", room);
        Participant c = new Participant("Cem", room);

        a.join("general");
        b.join("general");
        c.join("dev");

        a.sendChannel("general", "Hello everyone");
        b.sendChannel("general", "Hi Aida");
        c.sendPrivate("Aida", "Hey Aida, are you online?");

        b.leave("general");
        room.unregister(b);
    }
}