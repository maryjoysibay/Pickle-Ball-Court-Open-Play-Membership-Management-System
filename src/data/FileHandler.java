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