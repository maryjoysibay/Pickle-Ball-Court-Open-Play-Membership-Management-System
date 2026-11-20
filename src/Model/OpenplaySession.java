package Model;

public class OpenplaySession {
    private String sessionId;
    private String title;
    private String courtId;
    private String dateTime;
    private String skillBracket;
    private int maxPlayers;
    private int currentPlayers;
    private double dropInFee;

    public OpenplaySession(String sessionId, String title, String courtId, String dateTime,
                           String skillBracket, int maxPlayers, int currentPlayers, double dropInFee) {
        this.sessionId = sessionId;
        this.title = title;
        this.courtId = courtId;
        this.dateTime = dateTime;
        this.skillBracket = skillBracket;
        this.maxPlayers = maxPlayers;
        this.currentPlayers = currentPlayers;
        this.dropInFee = dropInFee;
    }
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getCourtId() {
        return courtId;
    }

    public void setCourtId(String courtId) {
        this.courtId = courtId;
    }

    public String getDateTime() {
        return dateTime;
    }
    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getSkillBracket() {
        return skillBracket;
    }

    public void setSkillBracket(String skillBracket) {
        this.skillBracket = skillBracket;
    }
    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public int getCurrentPlayers() {
        return currentPlayers;
    }
    public void setCurrentPlayers(int currentPlayers) {
        this.currentPlayers = currentPlayers;
    }

    public double getDropInFee() {
        return dropInFee;
    }

    public void setDropInFee(double dropInFee) {
        this.dropInFee = dropInFee;
    }
    public boolean hasSpotsAvailable() {
        return currentPlayers < maxPlayers;
    }

    public String toCsv() {
        return String.join("|", sessionId, title, courtId, dateTime, skillBracket,
            String.valueOf(maxPlayers), String.valueOf(currentPlayers), String.valueOf(dropInFee));
    }
    public static OpenplaySession fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 8) return null;
        return new OpenplaySession(
            parts[0], parts[1], parts[2], parts[3], parts[4],
            Integer.parseInt(parts[5]), Integer.parseInt(parts[6]), Double.parseDouble(parts[7])
        );
    }
    @Override
    public String toString() {
        return String.format("[%s] %s | Court: %s | %s | %s | Spots: %d/%d | Fee: $%.2f",
            sessionId, title, courtId, dateTime, skillBracket, currentPlayers, maxPlayers, dropInFee);
    }
}