package controller;

import model.*;
import persistence.FileHandler;
import ui.UserInterface;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Controller
{
    private final UserInterface ui = new UserInterface();
    private final SwimmingClub club = new SwimmingClub();
    private final FileHandler fileHandler = new FileHandler();

    public void start() {
        try {
            for (String error : fileHandler.loadMembers(club)) {
                ui.showMessage(error);
            }

            for (String error : fileHandler.loadResults(club)) {
                ui.showMessage(error);
            }

        } catch (IOException e) {
            ui.showMessage("Kunne ikke indlæse data.");
            return;
        }

        boolean running = true;

        while (running)
        {
            ui.showMenu();
            int choice = ui.readChoice();

            switch (choice)
            {
                case 1:
                    createMember();
                    break;
                case 2:
                    ui.showMembers(club.getMembers());
                    break;
                case 3:
                    handleFeeMenu();
                    break;
                case 4:
                    handleCompetitionMenu();
                    break;
                case 0:
                    running = false;
                    ui.showMessage("Programmet afsluttes.");
                    break;
                default:
                    ui.showMessage("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    private void createMember()
    {
        ui.showMessage("===== OPRET MEDLEM =====");

        String name = ui.readName();
        LocalDate birthDate = ui.readBirthDate();
        MembershipType membershipType = ui.readMembershipType();

        ActivityType activityType = ActivityType.NONE;
        List<Discipline> disciplines = new ArrayList<>();

        if (membershipType == MembershipType.ACTIVE)
        {
            activityType = ui.readActivityType();

            if (activityType == ActivityType.COMPETITIVE)
            {
                disciplines = ui.readDisciplines();
            }
        }

        try
        {
            Member member = club.createMember(
                    name,
                    birthDate,
                    membershipType,
                    activityType,
                    disciplines
            );

            ui.showMessage("Medlem oprettet.");
            saveData();
            ui.showMessage("Medlemsnummer: " + member.getMemberId());

        } catch (IllegalArgumentException e)
        {
            ui.showMessage("Fejl: " + e.getMessage());
        }
    }

    private void handleFeeMenu()
    {
        boolean running = true;

        while (running)
        {
            ui.showFeeMenu();
            int choice = ui.readChoice();

            switch (choice)
            {
                case 1:
                    showMemberFee();
                    break;
                case 2:
                    ui.showTotalExpectedFees(
                            club.calculateTotalExpectedFees());
                    break;
                case 3:
                    registerPayment();
                    break;
                case 4:
                    ui.showArrears(club.getMembersInArrears());
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.showMessage("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    private void showMemberFee()
    {
        int memberId = ui.readMemberId();
        Member member = club.findMemberById(memberId);

        if (member == null)
        {
            ui.showMessage("Medlemmet findes ikke.");
            return;
        }

        ui.showMemberFee(member);
    }

    private void registerPayment()
    {
        int memberId = ui.readMemberId();
        Member member = club.findMemberById(memberId);

        if (member == null)
        {
            ui.showMessage("Medlemmet findes ikke.");
            return;
        }

        if (member.isPaid())
        {
            ui.showMessage("Kontingentet er allerede betalt.");
            return;
        }

        if (club.registerPayment(memberId))
        {
            ui.showMessage("Betaling registreret.");
            saveData();
        }

    }


    private void saveData() {
        try {
            fileHandler.saveMembers(club);
            fileHandler.saveResults(club);
        } catch (IOException e) {
            ui.showMessage("Fejl: Data kunne ikke gemmes.");
        }
    }

    private void handleCompetitionMenu()
    {
        boolean running = true;

        while (running)
        {
            ui.showCompetitionMenu();

            switch (ui.readChoice())
            {
                case 1:
                    ui.showCompetitionTeam(
                            club.getCompetitionTeam(true), true);
                    ui.showCompetitionTeam(
                            club.getCompetitionTeam(false), false);
                    break;
                case 2:
                    registerTrainingResult();
                    break;
                case 3:
                    registerCompetitionResult();
                    break;
                case 4:
                    showIndividualResults();
                    break;
                case 5:
                    showTopFive();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    ui.showMessage("Ugyldigt valg.");
            }
        }
    }

    private Member findCompetitiveMember()
    {
        int memberId = ui.readMemberId();
        Member member = club.findMemberById(memberId);

        if (member == null)
        {
            ui.showMessage("Medlemmet findes ikke.");
            return null;
        }

        if (!member.isCompetitive())
        {
            ui.showMessage("Medlemmet er ikke konkurrencesvømmer.");
            return null;
        }

        return member;
    }

    private void registerTrainingResult()
    {
        Member member = findCompetitiveMember();

        if (member == null)
        {
            return;
        }

        Discipline discipline = ui.readDiscipline();

        if (!member.getDisciplines().contains(discipline))
        {
            ui.showMessage("Medlemmet svømmer ikke denne disciplin.");
            return;
        }

        LocalDate date = ui.readResultDate();
        int time = ui.readSwimmingTime();

        try
        {
            TrainingResult result =
                    new TrainingResult(discipline, date, time);

            if (member.addTrainingResult(result))
            {
                ui.showMessage("Ny bedste træningstid registreret.");
                saveData();
            } else
            {
                ui.showMessage("Tiden er ikke bedre end den eksisterende.");
            }

        } catch (IllegalArgumentException e)
        {
            ui.showMessage("Fejl: " + e.getMessage());
        }
    }

    private void registerCompetitionResult()
    {
        Member member = findCompetitiveMember();

        if (member == null)
        {
            return;
        }

        Discipline discipline = ui.readDiscipline();

        if (!member.getDisciplines().contains(discipline))
        {
            ui.showMessage("Medlemmet svømmer ikke denne disciplin.");
            return;
        }

        String name = ui.readCompetitionName();
        LocalDate date = ui.readResultDate();
        int placement = ui.readPlacement();
        int time = ui.readSwimmingTime();

        try
        {
            CompetitionResult result = new CompetitionResult(
                    name, date, discipline, placement, time);

            member.addCompetitionResult(result);

            ui.showMessage("Stævneresultat registreret.");
            saveData();

        } catch (IllegalArgumentException e)
        {
            ui.showMessage("Fejl: " + e.getMessage());
        }
    }

    private void showIndividualResults()
    {
        Member member = findCompetitiveMember();

        if (member != null)
        {
            ui.showIndividualResults(member);
        }
    }

    private void showTopFive()
    {
        Discipline discipline = ui.readDiscipline();

        ui.showTopFive(
                club.getTopFive(discipline, true),
                discipline, true);

        ui.showTopFive(
                club.getTopFive(discipline, false),
                discipline, false);
    }
}
