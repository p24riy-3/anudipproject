package anudipproject;
import java.util.Scanner;
public class MainApp {
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        UserAuthentication auth = new UserAuthentication();
	        ContactManagement cm = new ContactManagement();
	        Voicebot vb = new Voicebot();

	        if (!auth.login()) {
	            return;
	        }

	        int choice;

	        do {
	            System.out.println("\n===== CONTACT APP VOICEBOT =====");
	            System.out.println("1. Add Contact");
	            System.out.println("2. View Contacts");
	            System.out.println("3. Search Contact (Voice)");
	            System.out.println("4. Delete Contact");
	            System.out.println("5. Exit");
	            System.out.print("Enter choice: ");

	            choice = sc.nextInt();
	            sc.nextLine(); // clear buffer

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Enter phone: ");
	                    String phone = sc.nextLine();
	                    cm.addContact(name, phone);
	                    break;

	                case 2:
	                    cm.displayContacts();
	                    break;

	                case 3:
	                    vb.voiceSearch(cm);
	                    break;

	                case 4:
	                    System.out.print("Enter name to delete: ");
	                    String delName = sc.nextLine();
	                    cm.deleteContact(delName);
	                    break;

	                case 5:
	                    System.out.println("👋 Exiting...");
	                    break;

	                default:
	                    System.out.println("Invalid choice!");
	            }

	        } while (choice != 5);
	    }
}
