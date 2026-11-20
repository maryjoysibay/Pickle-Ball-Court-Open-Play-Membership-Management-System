package controller;

import Model.*;
import data.FileHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SessionController {
    private final List<OpenplaySession> sessions;
    private final List<Booking> bookings;
    private final CourtController courtController;
    private final MemberController memberController;
    private final FileHandler fileHandler;

    public SessionController(FileHandler fileHandler, CourtController courtController, MemberController memberController) {
        this.fileHandler = fileHandler;
        this.courtController = courtController;
        this.memberController = memberController;
        this.sessions = new ArrayList<>(fileHandler.loadSessions());
        this.bookings = new ArrayList<>(fileHandler.loadBookings());
    }

    public OpenplaySession createSession(String sessionId, String title, String courtId, String dateTime,
                                         String skillBracket, int maxPlayers, double dropInFee) {
        Court court = courtController.findCourtById(courtId);
        if (court == null || !court.isAvailable()) {
            return null;
        }
        OpenplaySession session = new OpenplaySession(
            sessionId, title, courtId, dateTime, skillBracket, maxPlayers, 0, dropInFee
        );
        sessions.add(session);
        fileHandler.saveSessions(sessions);
        return session;
    }

    public OpenplaySession findSessionById(String sessionId) {
        for (OpenplaySession s : sessions) {
            if (s.getSessionId().equalsIgnoreCase(sessionId)) {
                return s;
            }
        }
        return null;
    }

    public String bookSession(String memberId, String sessionId, String paymentMethod) {
        Member member = memberController.findMemberById(memberId);
        if (member == null) return "Member not found.";

        OpenplaySession session = findSessionById(sessionId);
        if (session == null) return "Session not found.";

        if (!session.hasSpotsAvailable()) {
            return "Session is full (" + session.getCurrentPlayers() + "/" + session.getMaxPlayers() + ").";
        }

        Membership mem = member.getMembership();
        if (mem != null && mem.isActive() && mem.getOpenPlayCredits() > 0) {
            mem.setOpenPlayCredits(mem.getOpenPlayCredits() - 1);
            memberController.saveChanges();
        } else if (session.getDropInFee() > 0) {
            memberController.recordPayment(
                memberId, session.getDropInFee(), paymentMethod, "Open Play: " + session.getTitle()
            );
        }

        session.setCurrentPlayers(session.getCurrentPlayers() + 1);
        String bookingId = "BKG-" + (bookings.size() + 101);
        Booking booking = new Booking(
            bookingId, memberId, sessionId, session.getCourtId(), LocalDate.now().toString(), "CONFIRMED"
        );
        bookings.add(booking);

        fileHandler.saveSessions(sessions);
        fileHandler.saveBookings(bookings);
        return "Booking confirmed! ID: " + bookingId;
    }

    public boolean cancelBooking(String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId) && "CONFIRMED".equalsIgnoreCase(b.getStatus())) {
                b.setStatus("CANCELLED");
                OpenplaySession s = findSessionById(b.getSessionId());
                if (s != null && s.getCurrentPlayers() > 0) {
                    s.setCurrentPlayers(s.getCurrentPlayers() - 1);
                }
                fileHandler.saveBookings(bookings);
                fileHandler.saveSessions(sessions);
                return true;
            }
        }
        return false;
    }

    public List<OpenplaySession> getAllSessions() {
        return new ArrayList<>(sessions);
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }
}