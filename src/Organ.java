public class Organ {
    private String organName;
    private String bloodType;
    private boolean isAvailable;

    public Organ(String organName, String bloodType, boolean isAvailable) {
        this.organName = organName;
        this.bloodType = bloodType;
        this.isAvailable = isAvailable;
    }

    public String getOrganName() {
        return organName;
    }

    public String getBloodType() {
        return bloodType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Organ: " + organName + ", Blood Type: " + bloodType + ", Available: " + isAvailable;
    }
}
