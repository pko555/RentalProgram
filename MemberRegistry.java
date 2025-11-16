import java.util.ArrayList;
import java.util.List;

public class MemberRegistry {
    private final List<Member> members = new ArrayList<>();

    public void addMember(Member member) {
        members.add(member);
    }

    public Member getMemberById(int id) {
        for (Member member : members) {
            if (member.getId() == id) return member;
        }
        return null;
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }
}
