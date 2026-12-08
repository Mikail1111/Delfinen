package controller;

import ui.UserInterface;

public class Controller
{

    private final UserInterface ui = new UserInterface();

    public void start() {
        boolean running = true;

        while (running) {
            ui.showMenu();
            int choice = ui.readChoice();

            switch (choice) {
                case 1:
                    ui.showMessage("Opret medlem");
                    break;
                case 2:
                    ui.showMessage("Vis medlemmer");
                    break;
                case 3:
                    ui.showMessage("Kontingent og betaling");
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
}
