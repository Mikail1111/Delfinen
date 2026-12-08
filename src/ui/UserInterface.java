package ui;

import model.Member;
import model.MembershipType;
import model.ActivityType;
import model.Discipline;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

import model.TrainingResult;
import model.CompetitionResult;
import model.SwimmingTime;

import java.util.Scanner;

public class UserInterface
{
    private final Scanner scanner = new Scanner(System.in);

    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    public void showMenu() {
        System.out.println();
        System.out.println(" SVØMMEKLUBBEN DELFINEN ");
        System.out.println("1. Opret medlem");
        System.out.println("2. Vis medlemmer");
        System.out.println("3. Kontingent og betaling");
        System.out.println("4. Konkurrencehold og resultater");
        System.out.println("0. Afslut");
        System.out.print("Indtast dit valg: ");
    }

    public int readChoice() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Indtast venligst et tal: ");
            }
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public String readName() {
        while (true) {
            System.out.print("Indtast navn: ");
            String name = scanner.nextLine().trim();

            if (!name.isEmpty() && !name.contains(";")) {
                return name;
            }

            System.out.println("Ugyldigt navn. Prøv igen.");
        }
    }

    public LocalDate readBirthDate() {
        while (true) {
            System.out.print("Indtast fødselsdato (dd-MM-yyyy): ");

            try {
                LocalDate date = LocalDate.parse(
                        scanner.nextLine().trim(), dateFormatter);

                if (date.isAfter(LocalDate.now())) {
                    System.out.println(
                            "Fødselsdato må ikke være i fremtiden.");
                } else {
                    return date;
                }

            } catch (DateTimeParseException e) {
                System.out.println("Ugyldig dato. Prøv igen.");
            }
        }
    }

    public MembershipType readMembershipType() {
        while (true) {
            System.out.println("1. Aktivt medlemskab");
            System.out.println("2. Passivt medlemskab");

            int choice = readChoice();

            switch (choice) {
                case 1:
                    return MembershipType.ACTIVE;
                case 2:
                    return MembershipType.PASSIVE;
                default:
                    System.out.println("Ugyldigt valg.");
            }
        }
    }

    public ActivityType readActivityType() {
        while (true) {
            System.out.println("1. Motionist");
            System.out.println("2. Konkurrencesvømmer");

            int choice = readChoice();

            switch (choice) {
                case 1:
                    return ActivityType.RECREATIONAL;
                case 2:
                    return ActivityType.COMPETITIVE;
                default:
                    System.out.println("Ugyldigt valg.");
            }
        }
    }

    public List<Discipline> readDisciplines() {
        List<Discipline> disciplines = new ArrayList<>();

        while (true) {
            System.out.println("Vælg svømmedisciplin:");
            System.out.println("1. Butterfly");
            System.out.println("2. Crawl");
            System.out.println("3. Rygcrawl");
            System.out.println("4. Brystsvømning");
            System.out.println("0. Færdig");

            int choice = readChoice();
            Discipline discipline;

            switch (choice) {
                case 1:
                    discipline = Discipline.BUTTERFLY;
                    break;
                case 2:
                    discipline = Discipline.CRAWL;
                    break;
                case 3:
                    discipline = Discipline.BACKSTROKE;
                    break;
                case 4:
                    discipline = Discipline.BREASTSTROKE;
                    break;
                case 0:
                    if (!disciplines.isEmpty()) {
                        return disciplines;
                    }

                    System.out.println(
                            "Vælg mindst én disciplin.");
                    continue;
                default:
                    System.out.println("Ugyldigt valg.");
                    continue;
            }

            if (!disciplines.contains(discipline)) {
                disciplines.add(discipline);
                System.out.println("Disciplin tilføjet.");
            } else {
                System.out.println("Disciplinen er allerede valgt.");
            }
        }
    }

    public void showMembers(List<Member> members) {
        System.out.println();
        System.out.println(" MEDLEMSOVERSIGT ");

        if (members.isEmpty()) {
            System.out.println("Ingen medlemmer registreret.");
            return;
        }

        for (Member member : members) {
            System.out.println("------------------------------");
            System.out.println("Medlemsnummer: " + member.getMemberId());
            System.out.println("Navn: " + member.getName());
            System.out.println("Alder: " + member.getAge());
            System.out.println("Holdtype: " +
                    (member.isJunior() ? "Junior" : "Senior"));

            System.out.println("Medlemskab: " +
                    (member.getMembershipType() == MembershipType.ACTIVE
                            ? "Aktiv" : "Passiv"));

            switch (member.getActivityType()) {
                case RECREATIONAL:
                    System.out.println("Aktivitet: Motionist");
                    break;
                case COMPETITIVE:
                    System.out.println("Aktivitet: Konkurrencesvømmer");
                    System.out.println("Discipliner: " + member.getDisciplines());
                    break;
                case NONE:
                    System.out.println("Aktivitet: Ingen");
                    break;

            }
        }
    }
    public void showFeeMenu() {
        System.out.println();
        System.out.println("===== KONTINGENT OG BETALING =====");
        System.out.println("1. Vis kontingent for medlem");
        System.out.println("2. Vis samlet forventet kontingent");
        System.out.println("3. Registrer betaling");
        System.out.println("4. Vis medlemmer i restance");
        System.out.println("0. Tilbage til hovedmenu");
        System.out.print("Indtast dit valg: ");
    }

    public int readMemberId() {
        System.out.print("Indtast medlemsnummer: ");
        return readChoice();
    }

    public void showMemberFee(Member member) {
        System.out.println("Medlemsnummer: " + member.getMemberId());
        System.out.println("Navn: " + member.getName());
        System.out.println("Årligt kontingent: "
                + member.calculateFee() + " kr.");
        System.out.println("Betalingsstatus: "
                + (member.isPaid() ? "Betalt" : "Ikke betalt"));
    }

    public void showTotalExpectedFees(int total) {
        System.out.println("Samlet forventet kontingent: "
                + total + " kr.");
    }

    public void showArrears(List<Member> members) {
        System.out.println();
        System.out.println("===== MEDLEMMER I RESTANCE =====");

        if (members.isEmpty()) {
            System.out.println("Ingen medlemmer i restance.");
            return;
        }

        for (Member member : members) {
            System.out.println("------------------------------");
            System.out.println("Medlemsnummer: "
                    + member.getMemberId());
            System.out.println("Navn: " + member.getName());
            System.out.println("Skyldigt beløb: "
                    + member.calculateFee() + " kr.");
        }
    }
    public void showCompetitionMenu() {
        System.out.println();
        System.out.println("===== KONKURRENCE OG RESULTATER =====");
        System.out.println("1. Vis konkurrencehold");
        System.out.println("2. Registrer træningsresultat");
        System.out.println("3. Registrer stævneresultat");
        System.out.println("4. Vis individuelle resultater");
        System.out.println("5. Vis top 5");
        System.out.println("0. Tilbage til hovedmenu");
        System.out.print("Indtast dit valg: ");
    }

    public Discipline readDiscipline() {
        while (true) {
            System.out.println("1. Butterfly");
            System.out.println("2. Crawl");
            System.out.println("3. Rygcrawl");
            System.out.println("4. Brystsvømning");

            switch (readChoice()) {
                case 1:
                    return Discipline.BUTTERFLY;
                case 2:
                    return Discipline.CRAWL;
                case 3:
                    return Discipline.BACKSTROKE;
                case 4:
                    return Discipline.BREASTSTROKE;
                default:
                    System.out.println("Ugyldigt valg.");
            }
        }
    }

    public LocalDate readResultDate() {
        while (true) {
            System.out.print("Indtast dato (dd-MM-yyyy): ");

            try {
                LocalDate date = LocalDate.parse(
                        scanner.nextLine().trim(), dateFormatter);

                if (!date.isAfter(LocalDate.now())) {
                    return date;
                }

                System.out.println("Datoen må ikke være i fremtiden.");

            } catch (DateTimeParseException e) {
                System.out.println("Ugyldig dato.");
            }
        }
    }

    public int readSwimmingTime() {
        while (true) {
            System.out.print("Indtast svømmetid (m:ss.hh): ");

            try {
                return SwimmingTime.parse(scanner.nextLine().trim());
            } catch (IllegalArgumentException e) {
                System.out.println("Ugyldig tid. Eksempel: 1:05.32");
            }
        }
    }

    public String readCompetitionName() {
        while (true) {
            System.out.print("Indtast stævnets navn: ");
            String name = scanner.nextLine().trim();

            if (!name.isEmpty() && !name.contains(";")) {
                return name;
            }

            System.out.println("Ugyldigt navn.");
        }
    }

    public int readPlacement() {
        while (true) {
            System.out.print("Indtast placering: ");
            int placement = readChoice();

            if (placement > 0) {
                return placement;
            }

            System.out.println("Placeringen skal være positiv.");
        }
    }

    public void showCompetitionTeam(List<Member> members,
                                    boolean junior) {

        System.out.println();
        System.out.println(junior
                ? "===== JUNIORHOLD ====="
                : "===== SENIORHOLD =====");

        if (members.isEmpty()) {
            System.out.println("Ingen konkurrencesvømmere.");
            return;
        }

        for (Member member : members) {
            System.out.println(member.getMemberId() + " - "
                    + member.getName());
            System.out.println("Discipliner: "
                    + member.getDisciplines());
        }
    }

    public void showIndividualResults(Member member) {
        System.out.println();
        System.out.println("===== RESULTATER =====");
        System.out.println("Navn: " + member.getName());

        System.out.println("--- Bedste træningstider ---");

        for (Discipline discipline : member.getDisciplines()) {
            TrainingResult result =
                    member.getBestTrainingResult(discipline);

            if (result == null) {
                System.out.println(discipline
                        + ": Ingen registreret tid.");
            } else {
                System.out.println(discipline + ": "
                        + SwimmingTime.format(result.getTime())
                        + " - " + result.getDate().format(dateFormatter));
            }
        }

        System.out.println("--- Stævneresultater ---");

        if (member.getCompetitionResults().isEmpty()) {
            System.out.println("Ingen stævneresultater.");
        }

        for (CompetitionResult result :
                member.getCompetitionResults()) {

            System.out.println(result.getCompetitionName()
                    + " | " + result.getDate().format(dateFormatter)
                    + " | " + result.getDiscipline()
                    + " | Placering: " + result.getPlacement()
                    + " | Tid: " + SwimmingTime.format(result.getTime()));
        }
    }

    public void showTopFive(List<Member> members,
                            Discipline discipline,
                            boolean junior) {

        System.out.println();
        System.out.println("===== TOP 5 - "
                + (junior ? "JUNIOR" : "SENIOR")
                + " - " + discipline + " =====");

        if (members.isEmpty()) {
            System.out.println("Ingen registrerede træningstider.");
            return;
        }

        int position = 1;

        for (Member member : members) {
            TrainingResult result =
                    member.getBestTrainingResult(discipline);

            System.out.println(position + ". "
                    + member.getName() + " - "
                    + SwimmingTime.format(result.getTime())
                    + " - " + result.getDate().format(dateFormatter));

            position++;
        }
    }
}