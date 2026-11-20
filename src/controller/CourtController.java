package controller;

import Model.Court;
import data.FileHandler;
import java.util.ArrayList;
import java.util.List;

public class CourtController {
    private final List<Court> courts;
    private final FileHandler fileHandler;

    public CourtController(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.courts = new ArrayList<>(fileHandler.loadCourts());
        if (this.courts.isEmpty()) {
            seedDefaultCourts();
        }
    }

    private void seedDefaultCourts() {
        courts.add(new Court("C-01", "Championship Court 1", "Acrylic Cushion", true, true));
        courts.add(new Court("C-02", "Championship Court 2", "Acrylic Cushion", true, true));
        courts.add(new Court("C-03", "Sunset Court 3", "Sport Court", false, true));
        fileHandler.saveCourts(courts);
    }

    public void addCourt(Court court) {
        courts.add(court);
        fileHandler.saveCourts(courts);
    }
    public Court findCourtById(String courtId) {
        for (Court c : courts) {
            if (c.getCourtId().equalsIgnoreCase(courtId)) {
                return c;
            }
        }
        return null;
    }

    public boolean toggleCourtAvailability(String courtId) {
        Court court = findCourtById(courtId);
        if (court == null) return false;
        court.setAvailable(!court.isAvailable());
        fileHandler.saveCourts(courts);
        return true;
    }

    public List<Court> getAllCourts() {
        return new ArrayList<>(courts);
    }
}