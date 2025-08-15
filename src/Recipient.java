public class Recipient {
    private String name;
    private String bloodType;
    private String organNeeded;

    public Recipient(String name, String bloodType, String organNeeded) {
        this.name = name;
        this.bloodType = bloodType;
        this.organNeeded = organNeeded;
    }

    public String getName() {
        return name;
    }

    public String getBloodType() {
        return bloodType;
    }

    public String getOrganNeeded() {
        return organNeeded;
    }

    @Override
    public String toString() {
        return "Recipient Name: " + name + ", Blood Type: " + bloodType + ", Organ Needed: " + organNeeded;
    }
}
