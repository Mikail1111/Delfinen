package model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MemberTest
{
    private final LocalDate testDate =
            LocalDate.of(2026, 12, 8);

    private Member createActiveMember(LocalDate birthDate) {
        return new Member(
                1,
                "Testmedlem",
                birthDate,
                MembershipType.ACTIVE,
                ActivityType.RECREATIONAL,
                new ArrayList<>()
        );
    }

    @Test
    void testJuniorFee() {
        Member member = createActiveMember(
                LocalDate.of(2012, 5, 10));

        assertEquals(1000, member.calculateFee(testDate));
    }

    @Test
    void testSeniorFee() {
        Member member = createActiveMember(
                LocalDate.of(2000, 5, 10));

        assertEquals(1600, member.calculateFee(testDate));
    }

    @Test
    void testSeniorDiscount() {
        Member member = createActiveMember(
                LocalDate.of(1955, 5, 10));

        assertEquals(1200, member.calculateFee(testDate));
    }

    @Test
    void testPassiveFee() {
        Member member = new Member(
                1,
                "Passivt testmedlem",
                LocalDate.of(1980, 5, 10),
                MembershipType.PASSIVE,
                ActivityType.NONE,
                new ArrayList<>()
        );

        assertEquals(500, member.calculateFee(testDate));
    }

    @Test
    void testDayBeforeTurning18() {
        Member member = createActiveMember(
                LocalDate.of(2008, 12, 9));

        assertEquals(1000, member.calculateFee(testDate));
    }

    @Test
    void testTurning18() {
        Member member = createActiveMember(
                LocalDate.of(2008, 12, 8));

        assertEquals(1600, member.calculateFee(testDate));
    }

    @Test
    void testDayBeforeTurning60() {
        Member member = createActiveMember(
                LocalDate.of(1966, 12, 9));

        assertEquals(1600, member.calculateFee(testDate));
    }

    @Test
    void testTurning60() {
        Member member = createActiveMember(
                LocalDate.of(1966, 12, 8));

        assertEquals(1200, member.calculateFee(testDate));
    }
}
