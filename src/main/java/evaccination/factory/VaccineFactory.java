package evaccination.factory;

import evaccination.model.Vaccine;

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

}
