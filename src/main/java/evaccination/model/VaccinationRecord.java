package evaccination.model;

public class VaccinationRecord {


    private Vaccine vaccine;
    private LocalDate date;

    public VaccinationRecord(Vaccine vaccine, LocalDate date) {
        this.vaccine = vaccine;
        this.date = date;
    }

    public Vaccine getVaccine() {
        return vaccine;
    }

    public LocalDate getDate() {
        return date;
    }


}
