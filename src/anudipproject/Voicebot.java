package anudipproject;
import java.util.Scanner;
public class Voicebot {
	   public void voiceSearch(ContactManagement cm) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("search name(type): ");
	        String name = sc.nextLine();

	        cm.searchContact(name);
	    }
}
