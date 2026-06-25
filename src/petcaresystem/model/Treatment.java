package petcaresystem.model;

public class Treatment {

    private int treatmentId;
    private String treatmentName;
    private double cost;

    public Treatment(int treatmentId,
                     String treatmentName,
                     double cost) {

        this.treatmentId = treatmentId;
        this.treatmentName = treatmentName;
        this.cost = cost;
    }

    @Override
    public String toString() {

        return "Treatment ID: " + treatmentId +
               ", Name: " + treatmentName +
               ", Cost: ₹" + cost;
    }
}