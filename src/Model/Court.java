package Model;

public class Court {
    private String courtId;
    private String name;
    private String surfaceType;
    private boolean indoor;
    private boolean available;

    public Court(String courtId, String name, String surfaceType, boolean indoor, boolean available) {
        this.courtId = courtId;
        this.name = name;
        this.surfaceType = surfaceType;
        this.indoor = indoor;
        this.available = available;
    }

    public String getCourtId() {
        return courtId;
    }

    public void setCourtId(String courtId) {
        this.courtId = courtId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurfaceType() {
        return surfaceType;
    }

    public void setSurfaceType(String surfaceType) {
        this.surfaceType = surfaceType;
    }

    public boolean isIndoor() {
        return indoor;
    }

    public void setIndoor(boolean indoor) {
        this.indoor = indoor;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String toCsv() {
        return String.join("|", courtId, name, surfaceType, String.valueOf(indoor), String.valueOf(available));
    }

    public static Court fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) return null;
        return new Court(
            parts[0],
            parts[1],
            parts[2],
            Boolean.parseBoolean(parts[3]),
            Boolean.parseBoolean(parts[4])
        );
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s, %s) - %s",
            courtId, name, surfaceType, indoor ? "Indoor" : "Outdoor",
            available ? "Available" : "Unavailable");
    }
}