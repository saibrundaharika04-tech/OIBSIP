import java.util.Scanner;

public class Admin {

    public void adminLogin() {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("         ADMIN LOGIN");
        System.out.println("=================================");

        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("admin123")) {

            System.out.println("Login Successful");

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. Add Questions");
            System.out.println("2. View Questions");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Add Questions selected");
            } else if (choice == 2) {
                System.out.println("View Questions selected");
            } else if (choice == 3) {
                System.out.println("Exiting Admin Menu...");
            } else {
                System.out.println("Invalid Choice!");
            }

        } else {

            System.out.println("Invalid Username or Password");

        }
    }
}
