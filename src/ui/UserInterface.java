package ui;

import java.util.Scanner;

public class UserInterface
{
    private final Scanner scanner = new Scanner(System.in);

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
}
