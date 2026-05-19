package entity;

public class Sport {
    private String position;
    private boolean isAvailable;

    public Sport(String position, boolean isAvailable) {
        this.position = position;
        this.isAvailable = isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getPosition() {
        return position;
    }
}
