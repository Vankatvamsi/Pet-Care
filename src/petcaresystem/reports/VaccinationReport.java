package petcaresystem.reports;

import java.util.Queue;

public class VaccinationReport {

    public static void showReport(
            Queue<String> vaccineQueue) {

        System.out.println(
                "\n===== VACCINATION REPORT =====");

        for (String pet : vaccineQueue) {

            System.out.println(
                    "Pending Vaccination: " + pet);
        }

        System.out.println(
                "Total Pending: " +
                vaccineQueue.size());
    }
}