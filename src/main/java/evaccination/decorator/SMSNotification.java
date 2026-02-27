package evaccination.decorator;

import evaccination.decorator.NotificationDecorator;
import evaccination.observer.Observer;

public class SMSNotification extends NotificationDecorator {

    public SMSNotification(Observer observer) {
        super(observer);
    }

    @Override
    public void update(String message) {
        super.update(message);
        sendSMS(message);
    }

    private void sendSMS(String message) {
        System.out.println("SMS Sent: " + message);
    }
}
