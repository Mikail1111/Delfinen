package persistence;

import model.Member;
import model.SwimmingClub;
import model.MembershipType;
import model.ActivityType;
import model.Discipline;
import model.TrainingResult;
import model.CompetitionResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class FileHandler
{
    private final Path memberFile =
            Path.of("data", "members.csv");

    private final Path trainingFile =
            Path.of("data", "training.csv");

    private final Path competitionFile =
            Path.of("data", "competitions.csv");

    public void saveMembers(SwimmingClub club) throws IOException {
        Files.createDirectories(memberFile.getParent());

        List<String> lines = new ArrayList<>();

        for (Member member : club.getMembers()) {
            StringJoiner disciplines = new StringJoiner(",");

            for (Discipline discipline : member.getDisciplines()) {
                disciplines.add(discipline.name());
            }

            lines.add(member.getMemberId() + ";"
                    + member.getName() + ";"
                    + member.getBirthDate() + ";"
                    + member.getMembershipType().name() + ";"
                    + member.getActivityType().name() + ";"
                    + member.isPaid() + ";"
                    + disciplines);
        }

        Files.write(memberFile, lines);
    }

    public List<String> loadMembers(SwimmingClub club)
            throws IOException {

        List<String> errors = new ArrayList<>();

        if (!Files.exists(memberFile)) {
            return errors;
        }

        int lineNumber = 0;

        for (String line : Files.readAllLines(memberFile)) {
            lineNumber++;

            if (line.isBlank()) {
                continue;
            }

            try {
                String[] parts = line.split(";", -1);

                if (parts.length != 7) {
                    throw new IllegalArgumentException(
                            "Forkert antal felter.");
                }

                List<Discipline> disciplines = new ArrayList<>();

                if (!parts[6].isBlank()) {
                    for (String discipline : parts[6].split(",")) {
                        disciplines.add(
                                Discipline.valueOf(discipline));
                    }
                }

                if (!parts[5].equals("true")
                        && !parts[5].equals("false")) {
                    throw new IllegalArgumentException(
                            "Ugyldig betalingsstatus.");
                }

                Member member = new Member(
                        Integer.parseInt(parts[0]),
                        parts[1],
                        LocalDate.parse(parts[2]),
                        MembershipType.valueOf(parts[3]),
                        ActivityType.valueOf(parts[4]),
                        disciplines
                );

                member.setPaid(Boolean.parseBoolean(parts[5]));
                club.restoreMember(member);

            } catch (RuntimeException e) {
                errors.add("Fejl i medlemsfilen, linje "
                        + lineNumber + ": " + e.getMessage());
            }
        }

        return errors;
    }

    public void saveResults(SwimmingClub club) throws IOException {
        Files.createDirectories(trainingFile.getParent());

        List<String> trainingLines = new ArrayList<>();
        List<String> competitionLines = new ArrayList<>();

        for (Member member : club.getMembers()) {

            for (TrainingResult result : member.getTrainingResults()) {
                trainingLines.add(
                        member.getMemberId() + ";"
                                + result.getDiscipline().name() + ";"
                                + result.getDate() + ";"
                                + result.getTime()
                );
            }

            for (CompetitionResult result :
                    member.getCompetitionResults()) {

                competitionLines.add(
                        member.getMemberId() + ";"
                                + result.getCompetitionName() + ";"
                                + result.getDate() + ";"
                                + result.getDiscipline().name() + ";"
                                + result.getPlacement() + ";"
                                + result.getTime()
                );
            }
        }

        Files.write(trainingFile, trainingLines);
        Files.write(competitionFile, competitionLines);
    }

    public List<String> loadResults(SwimmingClub club)
            throws IOException {

        List<String> errors = new ArrayList<>();

        if (Files.exists(trainingFile)) {
            int lineNumber = 0;

            for (String line : Files.readAllLines(trainingFile)) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(";", -1);

                    if (parts.length != 4) {
                        throw new IllegalArgumentException(
                                "Forkert antal felter.");
                    }

                    Member member = club.findMemberById(
                            Integer.parseInt(parts[0]));

                    if (member == null) {
                        throw new IllegalArgumentException(
                                "Medlemmet findes ikke.");
                    }

                    TrainingResult result = new TrainingResult(
                            Discipline.valueOf(parts[1]),
                            LocalDate.parse(parts[2]),
                            Integer.parseInt(parts[3])
                    );

                    member.addTrainingResult(result);

                } catch (RuntimeException e) {
                    errors.add("Fejl i træningsfilen, linje "
                            + lineNumber + ": " + e.getMessage());
                }
            }
        }

        if (Files.exists(competitionFile)) {
            int lineNumber = 0;

            for (String line : Files.readAllLines(competitionFile)) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(";", -1);

                    if (parts.length != 6) {
                        throw new IllegalArgumentException(
                                "Forkert antal felter.");
                    }

                    Member member = club.findMemberById(
                            Integer.parseInt(parts[0]));

                    if (member == null) {
                        throw new IllegalArgumentException(
                                "Medlemmet findes ikke.");
                    }

                    CompetitionResult result =
                            new CompetitionResult(
                                    parts[1],
                                    LocalDate.parse(parts[2]),
                                    Discipline.valueOf(parts[3]),
                                    Integer.parseInt(parts[4]),
                                    Integer.parseInt(parts[5])
                            );

                    member.addCompetitionResult(result);

                } catch (RuntimeException e) {
                    errors.add("Fejl i stævnefilen, linje "
                            + lineNumber + ": " + e.getMessage());
                }
            }
        }

        return errors;
    }
}
