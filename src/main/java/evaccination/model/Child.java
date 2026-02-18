package evaccination.model;



import java.util.ArrayList;
import java.util.List;

public class Child extends Person {

    private int age;
    private List<VaccinationRecord> records = new ArrayList<>();

    public Child(String name, String id, int age) {
        super(name, id);
        this.age = age;
    }

    public void addRecord(VaccinationRecord record) {
        records.add(record);
    }

    public List<VaccinationRecord> getRecords() {
        return records;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String getRole() {
        return "Child";
    }
}

