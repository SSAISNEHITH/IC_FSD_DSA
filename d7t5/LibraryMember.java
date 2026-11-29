
public abstract class LibraryMember {

    private int memberId;
    private String memberName;
    private String memberType;

    public LibraryMember(int memberId, String memberName, String memberType) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.memberType = memberType;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getMemberType() {
        return memberType;
    }

    public void setMemberType(String memberType) {
        this.memberType = memberType;
    }

    public abstract int calculateBorrowLimit();
}
