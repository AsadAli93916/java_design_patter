package evaccination.factory;

import evaccination.model.Vaccine;

import java.util.Arrays;
import java.util.List;

public class VaccineFactory {


    public static Vaccine createVaccine(String type) {
        switch (type) {
            case "Polio":
                return new Vaccine("Polio", 1);
            case "MMR":
                return new Vaccine("MMR", 1);
            case "Hepatitis":
                return new Vaccine("Hepatitis B", 1);
            default:
                throw new IllegalArgumentException("Unknown vaccine type");
        }
    }
    // Provide supported vaccines
    public static List<String> getSupportedVaccines() {
        return Arrays.asList("Polio", "MMR", "Hepatitis");
    }
}
