package evaccination;

import evaccination.controller.VaccinationController;
import evaccination.decorator.EmailNotification;
import evaccination.decorator.SMSNotification;
import evaccination.model.Child;
import evaccination.observer.Observer;
import evaccination.observer.ReminderService;
import evaccination.view.ConsoleView;

public class main {
    public static void main(String[] args) {

        ConsoleView consoleView=new ConsoleView();
        ReminderService reminderService=new ReminderService();

        Observer baseObserver = message ->
                System.out.println("Parent notified: " + message);

        Observer sms= new SMSNotification(baseObserver);
        Observer email=new EmailNotification(baseObserver);

        reminderService.addObserver(sms);
        reminderService.addObserver(email);

        VaccinationController vaccinationController=new VaccinationController(consoleView,reminderService);

        Child child = new Child("Asad Ali", "2527326", 25);

        vaccinationController.vaccinateChild(child,"MMR");
    }
}
