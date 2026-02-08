package solid.dip;

public class EmailSender implements MessageSender {

    @Override
    public void send(String message) {
        System.out.println("Email жіберілді: " + message);
    }
}
