package persistence;

import model.Member;
import model.SwimmingClub;
import model.MembershipType;
import model.ActivityType;
import model.Discipline;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class FileHandler
{
    private final Path memberFile = Path.of("data", "members.csv");

    public void saveMembers(SwimmingClub club) throws IOException {
        Files.createDirectories(memberFile.getParent());

        List<String> lines = new ArrayList<>();

        for (Member member : club.getMembers()) {
            StringJoiner disciplines = new StringJoiner(",");

            for (Discipline discipline : member.getDisciplines()) {
                disciplines.add(discipline.name());
            }

            String line = member.getMemberId() + ";"
                    + member.getName() + ";"
                    + member.getBirthDate() + ";"
                    + member.getMembershipType().name() + ";"
                    + member.getActivityType().name() + ";"
                    + member.isPaid() + ";"
                    + disciplines;

            lines.add(line);
        }

        Files.write(memberFile, lines);
    }

    public List<String> loadMembers(SwimmingClub club)
            throws IOException {

        List<String> errors = new ArrayList<>();

        if (!Files.exists(memberFile)) {
            return errors;
        }

        List<String> lines = Files.readAllLines(memberFile);

        int lineNumber = 0;

        for (String line : lines) {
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

                int memberId = Integer.parseInt(parts[0]);
                String name = parts[1];
                LocalDate birthDate = LocalDate.parse(parts[2]);

                MembershipType membershipType =
                        MembershipType.valueOf(parts[3]);

                ActivityType activityType =
                        ActivityType.valueOf(parts[4]);

                if (!parts[5].equals("true")
                        && !parts[5].equals("false")) {
                    throw new IllegalArgumentException(
                            "Ugyldig betalingsstatus.");
                }

                boolean paid = Boolean.parseBoolean(parts[5]);

                List<Discipline> disciplines = new ArrayList<>();

                if (!parts[6].isBlank()) {
                    for (String discipline : parts[6].split(",")) {
                        disciplines.add(
                                Discipline.valueOf(discipline));
                    }
                }

                Member member = new Member(
                        memberId,
                        name,
                        birthDate,
                        membershipType,
                        activityType,
                        disciplines
                );

                member.setPaid(paid);
                club.restoreMember(member);

            } catch (RuntimeException e) {
                errors.add("Fejl i medlemsfilen, linje "
                        + lineNumber + ": " + e.getMessage());
            }
        }

        return errors;
    }
}
