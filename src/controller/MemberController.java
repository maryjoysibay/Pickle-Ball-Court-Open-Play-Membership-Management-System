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
    public Member registerMember(String memberId, String fullName, String email, String phone,
                                 String skillLevel, Membership membership, String paymentMethod) {
        Member member = new Member(memberId, fullName, email, phone, skillLevel, membership);
        members.add(member);
        fileHandler.saveMembers(members);

        if (membership != null && membership.getMonthlyFee() > 0) {
            String payId = "PAY-" + (payments.size() + 101);
            Payment payment = new Payment(
                payId, memberId, membership.getMonthlyFee(), paymentMethod,
                LocalDate.now().toString(), "Membership: " + membership.getPlanName()
            );
            payments.add(payment);
            fileHandler.savePayments(payments);
        }
        return member;
    }
    public Member findMemberById(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equalsIgnoreCase(memberId)) {
                return m;
            }
        }
        return null;
    }
    public boolean addCredits(String memberId, int creditsToAdd) {
        Member m = findMemberById(memberId);
        if (m == null || m.getMembership() == null) return false;
        Membership mem = m.getMembership();
        mem.setOpenPlayCredits(mem.getOpenPlayCredits() + creditsToAdd);
        mem.setActive(true);
        fileHandler.saveMembers(members);
        return true;
    }
    public void recordPayment(String memberId, double amount, String method, String description) {
        String payId = "PAY-" + (payments.size() + 101);
        payments.add(new Payment(payId, memberId, amount, method, LocalDate.now().toString(), description));
        fileHandler.savePayments(payments);
    }

    public void saveChanges() {
        fileHandler.saveMembers(members);
    }
    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }

    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }
}