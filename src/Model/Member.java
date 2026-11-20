public class Member {
    private String memberId;
    private String fullName;
    private String email;
    private String phone;
    private String skillLevel; // Beginner, Intermediate, Advanced
    private Membership membership;

    public Member(String memberId, String fullName, String email, String phone, String skillLevel, Membership membership) {
        this.memberId = memberId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.skillLevel = skillLevel;
        this.membership = membership;
    }
    public String getMemberId() {
        return memberId;
    }
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSkillLevel() {
        return skillLevel;
    }
    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }

    public Membership getMembership() {
        return membership;
    }
    public void setMembership(Membership membership) {
        this.membership = membership;
    }
    public String toCsv() {
        String memId = (membership != null) ? membership.getMembershipId() : "NONE";
        String plan = (membership != null) ? membership.getPlanName() : "None";
        double fee = (membership != null) ? membership.getMonthlyFee() : 0.0;
        int credits = (membership != null) ? membership.getOpenPlayCredits() : 0;
        boolean active = (membership != null) && membership.isActive();

        return String.join("|", memberId, fullName, email, phone, skillLevel,
            memId, plan, String.valueOf(fee), String.valueOf(credits), String.valueOf(active));
    }
    public static Member fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 10) return null;
        Membership mem = "NONE".equals(parts[5])
            ? null
            : new Membership(parts[5], parts[6], Double.parseDouble(parts[7]),
                Integer.parseInt(parts[8]), Boolean.parseBoolean(parts[9]));
        return new Member(parts[0], parts[1], parts[2], parts[3], parts[4], mem);
    }
    @Override
    public String toString() {
        String memInfo = (membership != null)
            ? membership.getPlanName() + " (" + membership.getOpenPlayCredits() + " credits)"
            : "No Membership";
        return String.format("[%s] %s | Level: %s | %s | %s",
            memberId, fullName, skillLevel, email, memInfo);
    }
}