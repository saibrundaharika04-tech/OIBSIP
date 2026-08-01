import java.util.Scanner;

public class Exam {

    public void startExam() {

        Scanner sc = new Scanner(System.in);

        Questions q = new Questions();

        int score = 0;

        for(int i = 0; i < q.questions.length; i++) {

            System.out.println(q.questions[i]);

            System.out.print("Enter your answer: ");
            String answer = sc.nextLine();

            if(answer.equalsIgnoreCase(q.answers[i])) {
                System.out.println("Correct Answer");
                score++;
            } else {
                System.out.println("Wrong Answer");
            }
        }

        System.out.println("Exam Completed");
        Result result = new Result();
        result.showResult(score, q.questions.length);
    }
}