package petcaresystem.reports;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class PetReport {

    public static void generateReport(
            ArrayList<Pet> pets) {

        System.out.println("\n===== PET REPORT =====");

        for (Pet p : pets) {

            System.out.println(p);
        }

        System.out.println(
                "Total Pets: " + pets.size());
    }
}