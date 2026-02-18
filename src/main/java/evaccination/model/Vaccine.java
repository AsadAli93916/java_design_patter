package evaccination.model;

public class Vaccine {

    private String name;
    private int doseNumber;

    public Vaccine(String name, int doseNumber) {
        this.name = name;
        this.doseNumber = doseNumber;
    }

    public String getName() {
        return name;
    }

    public int getDoseNumber() {
        return doseNumber;
    }


}
