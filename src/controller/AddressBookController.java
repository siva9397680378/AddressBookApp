package controller;

import model.Contact;
import view.AddressBookView;

import java.util.ArrayList;

public class AddressBookController {
    private final ArrayList<Contact> contacts = new ArrayList<>();
    private final AddressBookView view = new AddressBookView();

    public void start() {
        boolean running = true;
        while (running) {
            view.showMenu();
            String choice = view.prompt("");

            switch (choice) {
            case "1" -> addContact();
            case "2" -> viewAllContacts();
            case "3" -> searchContact();
            case "4" -> editContact();
            case "5" -> deleteContact();
            case "6" -> {
            view.showMessage("Exiting Address Book... Goodbye!");
            running = false;
            }
            default -> view.showMessage("Invalid choice. Try again.");
            }

        }
    }

    private void addContact() {
        String name = view.prompt("Enter name: ");
        String phone = view.prompt("Enter phone: ");
        String email = view.prompt("Enter email: ");
        contacts.add(new Contact(name, phone, email));
        view.showMessage("Contact added successfully!");
    }

    private void viewAllContacts() {
        if (contacts.isEmpty()) {
            view.showMessage("No contacts found.");
            return;
        }
        view.showMessage("\n--- Contact List ---");
        for (Contact c : contacts) {
            view.showMessage(c.toString());
        }
    }

    private void searchContact() {
        String name = view.prompt("Enter name to search: ");
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                view.showMessage("Found: " + c.toString());
                found = true;
            }
        }
        if (!found) view.showMessage("Contact not found.");
    }

    private void editContact() {
        String name = view.prompt("Enter name to edit: ");
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                String newPhone = view.prompt("Enter new phone: ");
                String newEmail = view.prompt("Enter new email: ");
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                view.showMessage("Contact updated successfully.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }
    private void deleteContact() {
        String name = view.prompt("Enter name of contact to delete: ");
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.remove(i);
                view.showMessage("Contact deleted successfully.");
                return;
            }
        }
        view.showMessage("Contact not found.");
    }

}
