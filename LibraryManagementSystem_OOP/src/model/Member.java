package model;

/*
 * ENCAPSULATION:
 * Member data is private. The class controls how its data is changed.
 */
public class Member {
    private final String memberId;
    private String name;
    private String phone;

    public Member(String memberId, String name, String phone) {
        if (memberId == null || memberId.trim().isEmpty()
                || name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID and name are required.");
        }
        this.memberId = memberId.trim();
        this.name = name.trim();
        this.phone = phone == null ? "" : phone.trim();
    }

    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? "" : phone.trim();
    }
}
