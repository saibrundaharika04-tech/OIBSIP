import java.util.Scanner;

public class Login {

    public boolean checkLogin() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if(username.equals("student") && password.equals("1234")) {
            System.out.println("Login Successful");
            return true;
        } else {
            System.out.println("Invalid Login");
            return false;
        }
    }
}