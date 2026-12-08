package controller;

import model.Member;
import model.SwimmingClub;
import model.MembershipType;
import model.ActivityType;
import model.Discipline;
import ui.UserInterface;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import persistence.FileHandler;
import java.io.IOException;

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
        } catch (IOException e) {
            ui.showMessage("Kunne ikke indlæse medlemsfilen.");
            return;
        }

        boolean running = true;

        while (running) {
            ui.showMenu();
            int choice = ui.readChoice();

            switch (choice) {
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
                    ui.showMessage("Konkurrencehold og resultater");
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

    private void createMember() {
        ui.showMessage("===== OPRET MEDLEM =====");

        String name = ui.readName();
        LocalDate birthDate = ui.readBirthDate();
        MembershipType membershipType = ui.readMembershipType();

        ActivityType activityType = ActivityType.NONE;
        List<Discipline> disciplines = new ArrayList<>();

        if (membershipType == MembershipType.ACTIVE) {
            activityType = ui.readActivityType();

            if (activityType == ActivityType.COMPETITIVE) {
                disciplines = ui.readDisciplines();
            }
        }

        try {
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

        } catch (IllegalArgumentException e) {
            ui.showMessage("Fejl: " + e.getMessage());
        }
    }

    private void handleFeeMenu() {
        boolean running = true;

        while (running) {
            ui.showFeeMenu();
            int choice = ui.readChoice();

            switch (choice) {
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

    private void showMemberFee() {
        int memberId = ui.readMemberId();
        Member member = club.findMemberById(memberId);

        if (member == null) {
            ui.showMessage("Medlemmet findes ikke.");
            return;
        }

        ui.showMemberFee(member);
    }

    private void registerPayment() {
        int memberId = ui.readMemberId();
        Member member = club.findMemberById(memberId);

        if (member == null) {
            ui.showMessage("Medlemmet findes ikke.");
            return;
        }

        if (member.isPaid()) {
            ui.showMessage("Kontingentet er allerede betalt.");
            return;
        }

        if (club.registerPayment(memberId)) {
            ui.showMessage("Betaling registreret.");
            saveData();
        }

    }


    private void saveData() {
    try {
        fileHandler.saveMembers(club);
    } catch (IOException e) {
        ui.showMessage("Fejl: Data kunne ikke gemmes.");
    }
}
}
