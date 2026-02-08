package solid;

import solid.dip.EmailSender;
import solid.dip.NotificationService;

public class Main {
    public static void main(String[] args) {
        NotificationService service =
                new NotificationService(new EmailSender());
        service.sendNotification("SOLID принциптері жұмыс істеп тұр!");
    }
}
