package anudipproject;
import java.util.ArrayList;
class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }
}
public class ContactManagement {
	ArrayList<Contact> contacts = new ArrayList<>();

    // Add contact
    public void addContact(String name, String phone) {
        contacts.add(new Contact(name, phone));
        System.out.println("✅ Contact added.");
    }

    // Display contacts
    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact c : contacts) {
            System.out.println(c.name + " - " + c.phone);
        }
    }

    // Search contact
    public void searchContact(String name) {
        boolean found = false;

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                System.out.println("📞 Found: " + c.phone);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ Contact not found.");
        }
    }

    // Delete contact
    public void deleteContact(String name) {
        contacts.removeIf(c -> c.name.equalsIgnoreCase(name));
        System.out.println("🗑️ Contact deleted (if existed).");
    }

}
