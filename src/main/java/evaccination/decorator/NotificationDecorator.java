package evaccination.decorator;

///  Dynamically adds responsibilities to objects without modifying their structure.
import evaccination.observer.Observer;

public abstract class NotificationDecorator implements Observer {

    protected Observer decoratedObserver;

    public NotificationDecorator(Observer observer) {
        this.decoratedObserver = observer;
    }

    @Override
    public void update(String message) {
        decoratedObserver.update(message);
    }
}
