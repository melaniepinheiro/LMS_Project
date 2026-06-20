import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    // ArrayList stores all patrons while program is running
    private ArrayList<Patron> patrons = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);

    // Loads patron data from a text file
    public void loadPatronsFromFile(String fileName) {

        try {
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {

                String line = fileScanner.nextLine();

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String address = data[2];
                double fine = Double.parseDouble(data[3]);

                Patron patron = new Patron(id, name, address, fine);

                patrons.add(patron);
            }

            fileScanner.close();

            System.out.println("\nPatrons loaded successfully.\n");

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }

    // Allows user to manually add a patron
    public void addPatron() {

        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (findPatronById(id) != null) {
            System.out.println("ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter Fine Amount: ");
        double fine = Double.parseDouble(scanner.nextLine());

        if (fine < 0 || fine > 250) {
            System.out.println("Fine must be between $0 and $250.");
            return;
        }

        Patron patron = new Patron(id, name, address, fine);

        patrons.add(patron);

        System.out.println("Patron added successfully.");

        displayPatrons();
    }

    // Removes a patron using their ID
    public void removePatron() {

        System.out.print("Enter ID to remove: ");
        int id = Integer.parseInt(scanner.nextLine());

        Patron patron = findPatronById(id);

        if (patron == null) {
            System.out.println("Patron not found.");
        } else {
            patrons.remove(patron);
            System.out.println("Patron removed successfully.");
        }

        displayPatrons();
    }

    // Displays all patrons currently in the system
    public void displayPatrons() {

        System.out.println("\nCurrent Patron List");

        if (patrons.isEmpty()) {
            System.out.println("No patrons found.");
        }

        for (Patron patron : patrons) {
            System.out.println(patron);
        }

        System.out.println();
    }

    // Searches for a patron using their ID
    public Patron findPatronById(int id) {

        for (Patron patron : patrons) {
            if (patron.getId() == id) {
                return patron;
            }
        }

        return null;
    }

    // Displays menu options
    public void displayMenu() {

        System.out.println("===== LMS MENU =====");
        System.out.println("1. Add Patron");
        System.out.println("2. Remove Patron");
        System.out.println("3. Display All Patrons");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    // Runs the menu until user exits
    public void run() {

        while (true) {

            displayMenu();

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    addPatron();
                    break;

                case 2:
                    removePatron();
                    break;

                case 3:
                    displayPatrons();
                    break;

                case 4:
                    System.out.println("Program ended.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
