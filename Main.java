import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ONLINE EXAMINATION SYSTEM =====");
        System.out.println("1. Start Exam");
        System.out.println("2. Admin");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {


            Login login = new Login();

            if (login.checkLogin()) {
                Exam exam = new Exam();
                exam.startExam();
            }

        } else if (choice == 2) {

            Admin admin = new Admin();
            admin.adminLogin();

        } else if (choice == 3) {

            System.out.println("Thank You!");

        } else {

            System.out.println("Invalid Choice!");

        }

        sc.close();
    }
}