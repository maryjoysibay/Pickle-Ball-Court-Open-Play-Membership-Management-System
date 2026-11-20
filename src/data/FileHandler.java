package data;

import Model.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String DATA_DIR = "data_store";
    private static final String COURTS_FILE = DATA_DIR + "/courts.txt";
    private static final String MEMBERS_FILE = DATA_DIR + "/members.txt";
    private static final String SESSIONS_FILE = DATA_DIR + "/sessions.txt";
    private static final String BOOKINGS_FILE = DATA_DIR + "/bookings.txt";
    private static final String PAYMENTS_FILE = DATA_DIR + "/payments.txt";

    public FileHandler() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    public void saveCourts(List<Court> courts) {
        writeLines(COURTS_FILE, courts.stream().map(Court::toCsv).toList());
    }

    public List<Court> loadCourts() {
        List<Court> list = new ArrayList<>();
        for (String line : readLines(COURTS_FILE)) {
            Court c = Court.fromCsv(line);
            if (c != null) list.add(c);
        }
        return list;
    }
    public void saveMembers(List<Member> members) {
        writeLines(MEMBERS_FILE, members.stream().map(Member::toCsv).toList());
    }
    public List<Member> loadMembers() {
        List<Member> list = new ArrayList<>();
        for (String line : readLines(MEMBERS_FILE)) {
            Member m = Member.fromCsv(line);
            if (m != null) list.add(m);
        }
        return list;
    }
    public void saveSessions(List<OpenplaySession> sessions) {
        writeLines(SESSIONS_FILE, sessions.stream().map(OpenplaySession::toCsv).toList());
    }

    public List<OpenplaySession> loadSessions() {
        List<OpenplaySession> list = new ArrayList<>();
        for (String line : readLines(SESSIONS_FILE)) {
            OpenplaySession s = OpenplaySession.fromCsv(line);
            if (s != null) list.add(s);
        }
        return list;

        public void saveBookings(List<Booking> bookings) {
        writeLines(BOOKINGS_FILE, bookings.stream().map(Booking::toCsv).toList());
    }

    public List<Booking> loadBookings() {
        List<Booking> list = new ArrayList<>();
        for (String line : readLines(BOOKINGS_FILE)) {
            Booking b = Booking.fromCsv(line);
            if (b != null) list.add(b);
        }
        return list;
    }

    public void savePayments(List<Payment> payments) {
        writeLines(PAYMENTS_FILE, payments.stream().map(Payment::toCsv).toList());
    }

    public List<Payment> loadPayments() {
        List<Payment> list = new ArrayList<>();
        for (String line : readLines(PAYMENTS_FILE)) {
            Payment p = Payment.fromCsv(line);
            if (p != null) list.add(p);
        }
        return list;
    }
    private void writeLines(String filePath, List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving to " + filePath + ": " + e.getMessage());
        }
    }
    private List<String> readLines(String filePath) {
        List<String> lines = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return lines;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
                }
        } catch (IOException e) {
            System.err.println("Error reading from " + filePath + ": " + e.getMessage());
        }
        return lines;
    }
}