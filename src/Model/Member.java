
package model;

public class Member {
    private int memberId;
    private String name;
    private String contactNumber;
    private String email;

    public Member(int memberId, String name,
                  String contactNumber, String email) {
        this.memberId = memberId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toFileString() {
        return memberId + "," + name + "," +
               contactNumber + "," + email;
    }


    @Override
    public String toString() {
        return "Member ID: " + memberId +
               "\nName: " + name +
               "\nContact: " + contactNumber +
               "\nEmail: " + email;
    }
}
