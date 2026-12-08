package model;

import java.time.LocalDate;

public class CompetitionResult
{
    private final String competitionName;
    private final LocalDate date;
    private final Discipline discipline;
    private final int placement;
    private final int time;

    public CompetitionResult(String competitionName,
                             LocalDate date,
                             Discipline discipline,
                             int placement,
                             int time) {

        if (competitionName == null
                || competitionName.isBlank()
                || competitionName.contains(";")
                || date == null
                || date.isAfter(LocalDate.now())
                || discipline == null
                || placement <= 0
                || time <= 0) {

            throw new IllegalArgumentException(
                    "Ugyldigt stævneresultat.");
        }

        this.competitionName = competitionName.trim();
        this.date = date;
        this.discipline = discipline;
        this.placement = placement;
        this.time = time;
    }

    public String getCompetitionName() {
        return competitionName;
    }

    public LocalDate getDate() {
        return date;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public int getPlacement() {
        return placement;
    }

    public int getTime() {
        return time;
    }
}
