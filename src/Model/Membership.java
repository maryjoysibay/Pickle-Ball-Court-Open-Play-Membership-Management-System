package Model;

public class Membership {
    private String membershipId;
    private String planName;
    private double monthlyFee;
    private int openPlayCredits;
    private boolean active;

    public Membership(String membershipId, String planName, double monthlyFee, int openPlayCredits, boolean active) {
        this.membershipId = membershipId;
        this.planName = planName;
        this.monthlyFee = monthlyFee;
        this.openPlayCredits = openPlayCredits;
        this.active = active;
    }

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public int getOpenPlayCredits() {
        return openPlayCredits;
    }

    public void setOpenPlayCredits(int openPlayCredits) {
        this.openPlayCredits = openPlayCredits;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String toCsv() {
        return String.join("|", membershipId, planName, String.valueOf(monthlyFee),
            String.valueOf(openPlayCredits), String.valueOf(active));
    }

    public static Membership fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) return null;
        return new Membership(
            parts[0],
            parts[1],
            Double.parseDouble(parts[2]),
            Integer.parseInt(parts[3]),
            Boolean.parseBoolean(parts[4])
        );
    }
    package Model;

public class Membership {
    private String membershipId;
    private String planName;
    private double monthlyFee;
    private int openPlayCredits;
    private boolean active;

    public Membership(String membershipId, String planName, double monthlyFee, int openPlayCredits, boolean active) {
        this.membershipId = membershipId;
        this.planName = planName;
        this.monthlyFee = monthlyFee;
        this.openPlayCredits = openPlayCredits;
        this.active = active;
    }

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public void setMonthlyFee(double monthlyFee) {
        this.monthlyFee = monthlyFee;
    }

    public int getOpenPlayCredits() {
        return openPlayCredits;
    }

    public void setOpenPlayCredits(int openPlayCredits) {
        this.openPlayCredits = openPlayCredits;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String toCsv() {
        return String.join("|", membershipId, planName, String.valueOf(monthlyFee),
            String.valueOf(openPlayCredits), String.valueOf(active));
    }

    public static Membership fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) return null;
        return new Membership(
            parts[0],
            parts[1],
            Double.parseDouble(parts[2]),
            Integer.parseInt(parts[3]),
            Boolean.parseBoolean(parts[4])
        );
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f/mo | Credits: %d | %s",
            membershipId, planName, monthlyFee, openPlayCredits, active ? "Active" : "Inactive");
    }
}

    