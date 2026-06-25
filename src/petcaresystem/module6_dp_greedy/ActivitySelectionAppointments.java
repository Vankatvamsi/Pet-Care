package petcaresystem.module6_dp_greedy;

import java.util.LinkedList;

public class ActivitySelectionAppointments {

    public void scheduleAppointments(LinkedList<String> appointments) {

        if (appointments == null || appointments.isEmpty()) {
            System.out.println("Activity Selection (Appointments): No appointment data available.");
            return;
        }

        int n = appointments.size();

        // Assign start/finish slots based on index positions
        int[] start  = new int[n];
        int[] finish = new int[n];

        for (int i = 0; i < n; i++) {
            start[i]  = i * 2;
            finish[i] = i * 2 + 1;
        }

        System.out.print("Activity Selection - Selected Appointment slots: ");
        int i = 0;
        System.out.print((i + 1) + " ");

        for (int j = 1; j < n; j++) {
            if (start[j] >= finish[i]) {
                System.out.print((j + 1) + " ");
                i = j;
            }
        }
        System.out.println();
    }
}