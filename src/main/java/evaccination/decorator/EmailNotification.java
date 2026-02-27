package evaccination.decorator;

import evaccination.observer.Observer;

public class EmailNotification extends NotificationDecorator {

    public EmailNotification(Observer observer) {
        super(observer);
    }

    @Override
    public void update(String message) {
        super.update(message);
        sendEmail(message);
    }

    private void sendEmail(String message) {
        System.out.println("Email Sent: " + message);
    }
}
