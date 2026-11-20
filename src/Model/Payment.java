package Model;

public class Payment {
    private String paymentId;
    private String memberId;
    private double amount;
    private String paymentMethod; // CASH, CARD, CREDIT
    private String paymentDate;
    private String description;
    public Payment(String paymentId, String memberId, double amount, String paymentMethod, String paymentDate, String description) {
        this.paymentId = paymentId;
        this.memberId = memberId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.description = description;
    }
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentDate() {
        return paymentDate;
    }
    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String toCsv() {
        return String.join("|", paymentId, memberId, String.valueOf(amount), paymentMethod, paymentDate, description);
    }

    public static Payment fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 6) return null;
        return new Payment(parts[0], parts[1], Double.parseDouble(parts[2]), parts[3], parts[4], parts[5]);
    }
    @Override
    public String toString() {
        return String.format("[%s] Member: %s | $%.2f (%s) on %s - %s",
            paymentId, memberId, amount, paymentMethod, paymentDate, description);
    }
}