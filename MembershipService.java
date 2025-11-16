
public class MembershipService {
    private final MemberRegistry memberRegistry;

    public MembershipService(MemberRegistry memberRegistry) {
        this.memberRegistry = memberRegistry;
    }


    public Member addMember(String name, String status) {
        int newId = memberRegistry.getAllMembers().size() + 1;
        Member member = new Member(newId, name, status);
        memberRegistry.addMember(member);
        return member;
    }


    public Member getMemberById(int id) {
        return memberRegistry.getMemberById(id);
    }


    public boolean updateName(int id, String newName) {
        Member member = memberRegistry.getMemberById(id);
        if (member == null) return false;
        member.setName(newName);
        return true;
    }


    public boolean updateStatus(int id, String newStatus) {
        Member member = memberRegistry.getMemberById(id);
        if (member == null) return false;
        member.setStatus(newStatus);
        return true;
    }



    }

