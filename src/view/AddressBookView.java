package view;

import java.util.Scanner;

public class AddressBookView {
    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n==== Address Book Menu ====");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact by Name");
        System.out.println("4. Edit Contact");
        System.out.println("5. Delete Contact");  // ✅ Added this line
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }


    public String prompt(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
