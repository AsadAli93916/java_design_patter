package evaccination.controller;

import evaccination.factory.VaccineFactory;
import evaccination.model.Child;
import evaccination.model.VaccinationRecord;
import evaccination.observer.ReminderService;
import evaccination.view.ConsoleView;

import java.time.LocalDate;

public class VaccinationController {

    private ConsoleView view;
    private ReminderService reminderService;

    public VaccinationController(ConsoleView view, ReminderService reminderService) {
        this.view = view;
        this.reminderService = reminderService;
    }

    public  void vaccinateChild(Child child,String vaccineType){
        var vaccine= VaccineFactory.createVaccine(vaccineType);
        var record=new VaccinationRecord(vaccine, LocalDate.now());
        child.addRecord(record);

        view.showMessage("Vaccinated " + child.getName() + " with " + vaccine.getName());
        reminderService.notifyObservers("Reminder: Next dose for " + child.getName());
    }
}
