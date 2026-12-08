package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Member
{
    private final int memberId;
    private final String name;
    private final LocalDate birthDate;
    private final MembershipType membershipType;
    private final ActivityType activityType;
    private final List<Discipline> disciplines;
    private final List<TrainingResult> trainingResults =
            new ArrayList<>();

    private final List<CompetitionResult> competitionResults =
            new ArrayList<>();
    private boolean paid;

    public Member(int memberId, String name, LocalDate birthDate,
                  MembershipType membershipType,
                  ActivityType activityType,
                  List<Discipline> disciplines) {

        if (memberId <= 0) {
            throw new IllegalArgumentException("Ugyldigt medlemsnummer.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Navnet må ikke være tomt.");
        }

        if (birthDate == null || birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ugyldig fødselsdato.");
        }

        if (membershipType == null || activityType == null
                || disciplines == null || disciplines.contains(null)) {
            throw new IllegalArgumentException("Ugyldige medlemsoplysninger.");
        }

        if (membershipType == MembershipType.PASSIVE
                && activityType != ActivityType.NONE) {
            throw new IllegalArgumentException(
                    "Passive medlemmer kan ikke have en aktivitetsform.");
        }

        if (membershipType == MembershipType.ACTIVE
                && activityType == ActivityType.NONE) {
            throw new IllegalArgumentException(
                    "Aktive medlemmer skal have en aktivitetsform.");
        }

        if (activityType == ActivityType.COMPETITIVE
                && disciplines.isEmpty()) {
            throw new IllegalArgumentException(
                    "Konkurrencesvømmere skal have mindst én disciplin.");
        }

        if (activityType != ActivityType.COMPETITIVE
                && !disciplines.isEmpty()) {
            throw new IllegalArgumentException(
                    "Kun konkurrencesvømmere kan have discipliner.");
        }

        this.memberId = memberId;
        this.name = name.trim();
        this.birthDate = birthDate;
        this.membershipType = membershipType;
        this.activityType = activityType;
        this.disciplines = new ArrayList<>();

        for (Discipline discipline : disciplines) {
            if (!this.disciplines.contains(discipline)) {
                this.disciplines.add(discipline);
            }
        }

        this.paid = false;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public List<Discipline> getDisciplines() {
        return new ArrayList<>(disciplines);
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public int getAge(LocalDate date) {
        return Period.between(birthDate, date).getYears();
    }

    public int getAge() {
        return getAge(LocalDate.now());
    }

    public boolean isJunior(LocalDate date) {
        return getAge(date) < 18;
    }

    public boolean isJunior() {
        return isJunior(LocalDate.now());
    }

    public boolean isCompetitive() {
        return activityType == ActivityType.COMPETITIVE;
    }


    public int calculateFee(LocalDate date) {
        if (membershipType == MembershipType.PASSIVE) {
            return 500;
        }

        int age = getAge(date);

        if (age < 18) {
            return 1000;
        }

        if (age >= 60) {
            return 1200;
        }

        return 1600;
    }

    public int calculateFee() {
        return calculateFee(LocalDate.now());
    }

    private void validateDiscipline(Discipline discipline) {
        if (!isCompetitive() || !disciplines.contains(discipline)) {
            throw new IllegalArgumentException(
                    "Medlemmet er ikke konkurrencesvømmer "
                            + "i denne disciplin.");
        }
    }

    public boolean addTrainingResult(TrainingResult result) {
        validateDiscipline(result.getDiscipline());

        TrainingResult currentBest =
                getBestTrainingResult(result.getDiscipline());

        if (currentBest == null) {
            trainingResults.add(result);
            return true;
        }

        if (result.getTime() < currentBest.getTime()) {
            trainingResults.remove(currentBest);
            trainingResults.add(result);
            return true;
        }

        return false;
    }

    public TrainingResult getBestTrainingResult(Discipline discipline) {
        for (TrainingResult result : trainingResults) {
            if (result.getDiscipline() == discipline) {
                return result;
            }
        }

        return null;
    }

    public List<TrainingResult> getTrainingResults() {
        return new ArrayList<>(trainingResults);
    }

    public void addCompetitionResult(CompetitionResult result) {
        validateDiscipline(result.getDiscipline());
        competitionResults.add(result);
    }

    public List<CompetitionResult> getCompetitionResults() {
        return new ArrayList<>(competitionResults);
    }
}
