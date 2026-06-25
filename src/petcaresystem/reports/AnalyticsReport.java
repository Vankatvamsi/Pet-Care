package petcaresystem.reports;

public class AnalyticsReport {

    public static void showAnalytics(
            int totalPets,
            int totalAppointments,
            int totalTreatments) {

        System.out.println(
                "\n===== ANALYTICS REPORT =====");

        System.out.println(
                "Total Pets: " + totalPets);

        System.out.println(
                "Total Appointments: "
                        + totalAppointments);

        System.out.println(
                "Total Treatments: "
                        + totalTreatments);
    }
}