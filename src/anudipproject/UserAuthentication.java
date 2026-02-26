package anudipproject;
import java.util.Scanner;
public class UserAuthentication {
	private String username = "admin";
    private String password = "1234";

    public boolean login() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        if (u.equals(username) && p.equals(password)) {
            System.out.println("✅ Login successful!");
            return true;
        } else {
            System.out.println("❌ Invalid credentials!");
            return false;
        }
    }
}
