import java.util.*;

public class quiz {

    private static Scanner sc = new Scanner(System.in);

    static class InvalidQuizSubmissionException extends Exception {
        public InvalidQuizSubmissionException(String m) {
            super(m);
        }
    }

    private static int cal(String[] cans, String[] uans) throws InvalidQuizSubmissionException {
        if (cans.length != uans.length) {
            throw new InvalidQuizSubmissionException("Number of answers does not match the quiz length!");
        }

        int s= 0;
        for (int i = 0; i < cans.length; i++) {
            if (cans[i].equalsIgnoreCase(uans[i])) {
                s++;
            }
        }
        return s;
    }

    private static String grade(int score, int tot) {
        double per = (score * 100.0) / tot;
        if (per >= 90) return "A+";
        if (per >= 80) return "A";
        if (per >= 70) return "B+";
        if (per >= 60) return "B";
        if (per >= 50) return "C";
        return "F";
    }

    private static String[] uAns(int l) {
        String[] ans = new String[l];
        for (int i = 0; i < l; i++) {
            System.out.print("Answer for Question " + (i + 1) + ": ");
            ans[i] = sc.nextLine().trim();
        }
        return ans;
    }

    public static void main(String[] args) {
        String[] corrans = {"A", "C", "B", "D", "A"};

        List<Integer> scores = new ArrayList<>();

        System.out.print("Enter number of users: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nUser " + (i + 1) + ":");
            String[] userA = uAns(corrans.length);

            try {
                int score = cal(corrans, userA);
                scores.add(score);
                String grade = grade(score, corrans.length);

                System.out.println("Score: " + score + "/" + corrans.length);
                System.out.println("Grade: " + grade);

            } catch (InvalidQuizSubmissionException e) {
                System.out.println("Error: " + e.getMessage());
                i--; 
            }
        }

        System.out.println("\n--- All User Scores ---");
        for (int i = 0; i < scores.size(); i++) {
            System.out.println("User " + (i + 1) + ": " + scores.get(i) + "/" + corrans.length);
        }

        sc.close();
    }
}
