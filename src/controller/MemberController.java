package controller;

import Model.Member;
import Model.Membership;
import Model.Payment;
import data.FileHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MemberController {
    private final List<Member> members;
    private final List<Payment> payments;
    private final FileHandler fileHandler;

    public MemberController(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.members = new ArrayList<>(fileHandler.loadMembers());
        this.payments = new ArrayList<>(fileHandler.loadPayments());
    }