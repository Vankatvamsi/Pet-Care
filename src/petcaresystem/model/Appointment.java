package petcaresystem.model;

public class Appointment {

    private int appointmentId;
    private String petName;
    private String date;

    public Appointment(int appointmentId,
                       String petName,
                       String date) {

        this.appointmentId = appointmentId;
        this.petName = petName;
        this.date = date;
    }

    @Override
    public String toString() {

        return "Appointment ID: " +
                appointmentId +
                ", Pet: " +
                petName +
                ", Date: " +
                date;
    }
}