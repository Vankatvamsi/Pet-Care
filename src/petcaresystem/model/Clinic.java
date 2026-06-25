package petcaresystem.model;

public class Clinic {

    private int clinicId;
    private String clinicName;
    private String location;

    public Clinic(int clinicId,
                  String clinicName,
                  String location) {

        this.clinicId = clinicId;
        this.clinicName = clinicName;
        this.location = location;
    }

    @Override
    public String toString() {

        return "Clinic ID: " +
                clinicId +
                ", Name: " +
                clinicName +
                ", Location: " +
                location;
    }
}