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

    public int calculateTotalExpectedFees() {
        int total = 0;

        for (Member member : members) {
            total += member.calculateFee();
        }

        return total;
    }

    public boolean registerPayment(int memberId) {
        Member member = findMemberById(memberId);

        if (member == null) {
            return false;
        }

        member.setPaid(true);
        return true;
    }

    public List<Member> getMembersInArrears() {
        List<Member> arrears = new ArrayList<>();

        for (Member member : members) {
            if (!member.isPaid()) {
                arrears.add(member);
            }
        }

        return arrears;
    }
    public void restoreMember(Member member) {
        if (findMemberById(member.getMemberId()) != null) {
            throw new IllegalArgumentException(
                    "Medlemsnummer findes allerede.");
        }

        members.add(member);

        if (member.getMemberId() >= nextMemberId) {
            nextMemberId = member.getMemberId() + 1;
        }
    }
    public List<Member> getCompetitionTeam(boolean junior) {
        List<Member> team = new ArrayList<>();

        for (Member member : members) {
            if (member.isCompetitive()
                    && member.isJunior() == junior) {
                team.add(member);
            }
        }

        return team;
    }

    public List<Member> getTopFive(Discipline discipline,
                                   boolean junior) {

        List<Member> swimmers = new ArrayList<>();

        for (Member member : getCompetitionTeam(junior)) {
            if (member.getDisciplines().contains(discipline)
                    && member.getBestTrainingResult(discipline) != null) {
                swimmers.add(member);
            }
        }

        swimmers.sort((a, b) -> Integer.compare(
                a.getBestTrainingResult(discipline).getTime(),
                b.getBestTrainingResult(discipline).getTime()
        ));

        return new ArrayList<>(
                swimmers.subList(0, Math.min(5, swimmers.size()))
        );
    }
}
