import java.util.*;

public class Stu {

    private static Scanner sc = new Scanner(System.in);

    static class Student {
        String name;
        String id;
        int[] grades;

        public Student(String name, String id, int numS) {
            this.name = name;
            this.id = id;
            this.grades = new int[numS];
        }
    }


    private static List<Student> inputS(int numSubjects) {
        System.out.print("Enter number of students: ");
        int n = Integer.parseInt(sc.nextLine());
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            String id = sc.nextLine();
            Student s = new Student(name, id, numSubjects);

            for (int j = 0; j < numSubjects; j++) {
                while (true) {
                    try {
                        System.out.print("Enter grade for subject " + (j + 1) + ": ");
                        int grade = Integer.parseInt(sc.nextLine());
                        if (grade < 0 || grade > 100) {
                            System.out.println("Error: Grade must be between 0 and 100.");
                            continue;
                        }
                        s.grades[j] = grade;
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Enter a number between 0 and 100.");
                    }
                }
            }
            students.add(s);
        }
        return students;
    }

    private static void cal(List<Student> students) {
        System.out.println("\n--- Student Totals & Averages ---");
        for (Student s : students) {
            int t = 0;
            for (int g : s.grades) t += g;
            double avg = (double) t / s.grades.length;
            System.out.printf("Student: %-10s ID: %-5s Total: %-3d Average: %.2f%n",
                    s.name, s.id, t, avg);
        }
    }

    private static void highest(List<Student> students, int numSubjects) {
        System.out.println("\n--- Highest Grade per Subject ---");
        for (int j = 0; j < numSubjects; j++) {
            int max = -1;
            for (Student s : students) {
                if (s.grades[j] > max) max = s.grades[j];
            }
            System.out.println("Subject " + (j + 1) + ": " + max);
        }
    }

    private static void avg(List<Student> students) {
        double totalSum = 0;
        int count = 0;
        for (Student s : students) {
            for (int g : s.grades) {
                totalSum += g;
                count++;
            }
        }
        double avg = count > 0 ? totalSum / count : 0;
        System.out.printf("\nOverall Class Average: %.2f%n", avg);
    }

    public static void main(String[] args) {
        System.out.print("Enter number of subjects: ");
        int numSubjects = Integer.parseInt(sc.nextLine());

        List<Student> students = inputS(numSubjects);

        cal(students);
        highest(students, numSubjects);
        avg(students);
    }
}
