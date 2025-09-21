import java.util.*;

public class report {

    private static Scanner sc = new Scanner(System.in);

    // Method to validate marks
    private static int mark(String sub) {
        while (true) {
            try {
                System.out.print("Marks in " + sub + ": ");
                int m = Integer.parseInt(sc.nextLine());
                if (m < 0 || m > 100) {
                    System.out.println("Invalid mark! Must be between 0 and 100.");
                    continue;
                }
                return m;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a numeric value.");
            }
        }
    }

    private static double avg(int[] marks) {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum / (double) marks.length;
    }

    private static String grade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B+";
        if (avg >= 60) return "B";
        if (avg >= 50) return "C";
        return "F";
    }

    private static void display(String name, String[] subjects, int[] marks) {
        System.out.println("\n===== REPORT CARD =====");
        System.out.println("Student: " + name);
        System.out.println("-----------------------------------------------------------");
        for (int i = 0; i < subjects.length; i++) {
            System.out.printf("%-15s : %3d%n", subjects[i], marks[i]);
        }
        double avg = avg(marks);
        System.out.println("-----------------------------------------------");
        System.out.printf("Average: %.2f%n", avg);
        System.out.println("Grade: " + grade(avg));
        System.out.println("========================");
    }

    public static void main(String[] args) {
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());

        System.out.print("Enter number of subjects: ");
        int subc = Integer.parseInt(sc.nextLine());
        String[] sub = new String[subc];

        System.out.println("Enter subject names:");
        for (int i = 0; i < subc; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            sub[i] = sc.nextLine().trim();
        }

        List<String> sNames = new ArrayList<>();
        List<int[]> sMarks = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name of student " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            int[] marks = new int[subc];

            for (int j = 0; j < subc; j++) {
                marks[j] = mark(sub[j]);
            }

            sNames.add(name);
            sMarks.add(marks);
        }

        for (int i = 0; i < n; i++) {
            display(sNames.get(i), sub, sMarks.get(i));
        }

        sc.close();
    }
}
