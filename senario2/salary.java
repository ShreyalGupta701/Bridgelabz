import java.util.*;

public class salary {

    private static Scanner sc = new Scanner(System.in);

    static class Employee {
        String name;
        String id;
        String depart;
        double basicS;

        public Employee(String name, String id, String department, double basicSalary) {
            this.name = name;
            this.id = id;
            this.depart = department;
            this.basicS = basicSalary;
        }
    }


    private static List<Employee> inputE() {
        System.out.print("Enter number of employees: ");
        int n = Integer.parseInt(sc.nextLine());
        List<Employee> emp = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();

            double basicS;
            while (true) {
                try {
                    System.out.print("Basic salary: ");
                    basicS = Double.parseDouble(sc.nextLine());
                    if (basicS < 0) {
                        System.out.println("Salary cannot be negative. Try again.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a numeric value.");
                }
            }

            emp.add(new Employee(name, id, dept, basicS));
        }
        return emp;
    }

    private static double cal(Employee emp) {
        double hra = emp.basicS * 0.2; 
        double da = emp.basicS * 0.1;  
        return emp.basicS + hra + da;
    }

    private static double net(double gross) {
        double tax;
        if (gross <= 50000) tax = gross * 0.05;
        else if (gross <= 100000) tax = gross * 0.1;
        else tax = gross * 0.2;
        return gross - tax;
    }

    private static void report(List<Employee> employees) {
        System.out.println("\n--- Annual Salary Report ---");
        for (Employee emp : employees) {
            double gross = cal(emp);
            double net = net(gross);
            System.out.printf("Employee: %-15s ID: %-5s Dept: %-10s Basic: %-8.2f Gross: %-8.2f Net: %-8.2f%n",
                    emp.name, emp.id, emp.depart, emp.basicS, gross, net);
        }
    }

    public static void main(String[] args) {
        List<Employee> employees = inputE();
        report (employees);
    }
}
