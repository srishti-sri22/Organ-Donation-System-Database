public class Donor {
    private String name;
    private String bloodType;
    private String organDonated;

    public Donor(String name, String bloodType, String organDonated) {
        this.name = name;
        this.bloodType = bloodType;
        this.organDonated = organDonated;
    }

    public String getName() {
        return name;
    }

    public String getBloodType() {
        return bloodType;
    }

    public String getOrganDonated() {
        return organDonated;
    }

    @Override
    public String toString() {
        return "Donor Name: " + name + ", Blood Type: " + bloodType + ", Organ Donated: " + organDonated;
    }
}
