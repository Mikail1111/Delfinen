package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SwimmingClub
{
    private final List<Member> members = new ArrayList<>();
    private int nextMemberId = 1;

    public Member createMember(String name,
                               LocalDate birthDate,
                               MembershipType membershipType,
                               ActivityType activityType,
                               List<Discipline> disciplines) {

        Member member = new Member(
                nextMemberId,
                name,
                birthDate,
                membershipType,
                activityType,
                disciplines
        );

        members.add(member);
        nextMemberId++;

        return member;
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public Member findMemberById(int memberId) {
        for (Member member : members) {
            if (member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }
}
