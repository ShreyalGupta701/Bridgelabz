import java.util.*;

public class grader{

    private static Scanner sc = new Scanner(System.in);


    private static int cal(String[] co, String[] stuAns) {
        if (co == null || stuAns== null) {
            System.out.println("Error: Answers cannot be null.");
            return 0;
        }

        int score = 0;
        int len = co.length;

        try {
            for (int i = 0; i < len; i++) {
                if (stuAns[i] == null) {
                    System.out.println("Question " + (i + 1) + ": No answer provided.");
                    continue;
                }
                if (stuAns[i].equalsIgnoreCase(co[i])) {
                    System.out.println("Question " + (i + 1) + ": Correct");
                    score++;
                } else {
                    System.out.println("Question " + (i + 1) + ": Incorrect (Correct answer: " + co[i] + ")");
                }
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Number of answers provided does not match number of questions.");
        } catch (NullPointerException e) {
            System.out.println("Error: Some answer is missing.");
        }

        return score;
    }

    public static void main(String[] args) {
        int num = 10;
        String[] correctAnswers = new String[num];
        String[] studentAnswers = new String[num];

        System.out.println("Enter the correct answers for the quiz:");
        for (int i = 0; i < num; i++) {
            System.out.print("Question " + (i + 1) + ": ");
            correctAnswers[i] = sc.nextLine().trim();
        }

        System.out.println("\nEnter the student's answers:");
        for (int i = 0; i < num; i++) {
            System.out.print("Question " + (i + 1) + ": ");
            studentAnswers[i] = sc.nextLine().trim();
        }

        System.out.println("\n--- Quiz Feedback ---");
        int score = cal(correctAnswers, studentAnswers);
        double percentage = (score * 100.0) / num;

        System.out.println("Score: " + score + "/" + num + " (" + String.format("%.2f", percentage) + "%)");
        System.out.println("Result: " + (percentage >= 50 ? "PASS" : "FAIL"));
    }
}
