package model;

import java.time.LocalDate;

public class TrainingResult
{
    private final Discipline discipline;
    private final LocalDate date;
    private final int time;

    public TrainingResult(Discipline discipline,
                          LocalDate date, int time) {

        if (discipline == null || date == null
                || date.isAfter(LocalDate.now()) || time <= 0) {
            throw new IllegalArgumentException(
                    "Ugyldigt træningsresultat.");
        }

        this.discipline = discipline;
        this.date = date;
        this.time = time;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getTime() {
        return time;
    }
}
