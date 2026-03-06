package evaccination.controller;

import evaccination.factory.VaccineFactory;
import evaccination.model.Child;
import evaccination.model.VaccinationRecord;
import evaccination.observer.ReminderService;
import evaccination.view.ConsoleView;

import java.time.LocalDate;
import java.util.List;

public class VaccinationController {

    private ConsoleView view;
    private ReminderService reminderService;

    public VaccinationController(ConsoleView view, ReminderService reminderService) {
        this.view = view;
        this.reminderService = reminderService;
    }
    // Get available vaccines from factory (used by UI)
    public List<String> getAvailableVaccines() {
        return VaccineFactory.getSupportedVaccines();
    }
    public  void vaccinateChild(Child child,String vaccineType){
        var vaccine= VaccineFactory.createVaccine(vaccineType);
        var record=new VaccinationRecord(vaccine, LocalDate.now());
        child.addRecord(record);

        view.showMessage("Vaccinated " + child.getName() + " with " + vaccine.getName());
        reminderService.notifyObservers("Reminder: Next dose for " + child.getName());
    }
}
