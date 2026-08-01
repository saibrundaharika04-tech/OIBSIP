public class Result {

    public void showResult(int score, int total) {

        System.out.println("========== RESULT ==========");
        System.out.println("Total Questions : " + total);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (total - score));
        System.out.println("Final Score     : " + score + "/" + total);

        if(score >= 2) {
            System.out.println("Result : PASS");
        } else {
            System.out.println("Result : FAIL");
        }
    }
}