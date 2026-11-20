package Model;

public class Booking {
    private String bookingId;
    private String memberId;
    private String sessionId;
    private String courtId;
    private String bookingDate;
    private String status;
    public Booking(String bookingId, String memberId, String sessionId, String courtId, String bookingDate, String status) {
        this.bookingId = bookingId;
        this.memberId = memberId;
        this.sessionId = sessionId;
        this.courtId = courtId;
        this.bookingDate = bookingDate;
        this.status = status;
    }
    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    public String getCourtId() {
        return courtId;
    }

    public void setCourtId(String courtId) {
        this.courtId = courtId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toCsv() {
        return String.join("|", bookingId, memberId, sessionId, courtId, bookingDate, status);
    }

    public static Booking fromCsv(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 6) return null;
        return new Booking(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
    }
    @Override
    public String toString() {
        return String.format("[%s] Member: %s | Session: %s | Court: %s | Date: %s | %s",
            bookingId, memberId, sessionId, courtId, bookingDate, status);
    }
}