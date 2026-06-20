import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Creates LMS object
        LibraryManagementSystem lms = new LibraryManagementSystem();

        Scanner scanner = new Scanner(System.in);

        // User enters file location
        System.out.print("Enter text file location: ");
        String fileName = scanner.nextLine();

        // Loads data from file
        lms.loadPatronsFromFile(fileName);

        // Prints all patrons after loading
        lms.displayPatrons();

        // Starts menu loop
        lms.run();
    }
}