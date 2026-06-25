package petcaresystem.model;

public class Pet {

    private int petId;
    private String petName;
    private int age;
    private String disease;

    public Pet(int petId, String petName, int age, String disease) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
        this.disease = disease;
    }

    public int getPetId() {
        return petId;
    }

    public String getPetName() {
        return petName;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    @Override
    public String toString() {
        return "ID=" + petId +
               ", Name=" + petName +
               ", Age=" + age +
               ", Disease=" + disease;
    }
}