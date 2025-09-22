interface IApprovable {
    boolean approveLoan(Applicant applicant);
    double calculateEMI();
}

class Applicant {
    private String name;
    private int creditScore;  
    private double income;
    private double loanAmount;

    public Applicant(String name, int creditScore, double income, double loanAmount) {
        this.name = name;
        this.creditScore = creditScore;
        this.income = income;
        this.loanAmount = loanAmount;
    }

    public String getName() {
        return name;
    }

    public double getIncome() {
        return income;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    protected int getCreditScore() {
        return creditScore;
    }
}

abstract class LoanApplication implements IApprovable {
    private String loanType;
    protected int term;             
    protected double interestRate;  
    private String status = "PENDING"; 
    protected Applicant applicant;

    public LoanApplication(String loanType, Applicant applicant, int term, double interestRate) {
        this.loanType = loanType;
        this.applicant = applicant;
        this.term = term;
        this.interestRate = interestRate;
    }

    protected void updateStatus(String newStatus) {
        if (newStatus.equals("APPROVED") || newStatus.equals("REJECTED")) {
            this.status = newStatus;
        }
    }

    public String getStatus() {
        return status;
    }

    public String getLoanType() {
        return loanType;
    }

    protected double computeEMI(double principal, double annualRate, int months) {
        double monthlyRate = annualRate / 12 / 100;
        double numerator = principal * monthlyRate * Math.pow(1 + monthlyRate, months);
        double denominator = Math.pow(1 + monthlyRate, months) - 1;
        return numerator / denominator;
    }

    @Override
    public String toString() {
        return loanType + " Loan | Status: " + status + " | EMI: " + String.format("%.2f", calculateEMI());
    }
}

class PersonalLoan extends LoanApplication {
    public PersonalLoan(Applicant applicant, int term, double interestRate) {
        super("Personal", applicant, term, interestRate);
    }

    @Override
    public boolean approveLoan(Applicant applicant) {
        if (applicant.getCreditScore() >= 650 && applicant.getIncome() > applicant.getLoanAmount() / 2) {
            updateStatus("APPROVED");
            return true;
        }
        updateStatus("REJECTED");
        return false;
    }

    @Override
    public double calculateEMI() {
        return computeEMI(applicant.getLoanAmount(), interestRate, term);
    }
}

class HomeLoan extends LoanApplication {
    public HomeLoan(Applicant applicant, int term, double interestRate) {
        super("Home", applicant, term, interestRate);
    }

    @Override
    public boolean approveLoan(Applicant applicant) {
        if (applicant.getCreditScore() >= 700 && applicant.getIncome() > applicant.getLoanAmount() / 3) {
            updateStatus("APPROVED");
            return true;
        }
        updateStatus("REJECTED");
        return false;
    }

    @Override
    public double calculateEMI() {
        return computeEMI(applicant.getLoanAmount(), interestRate * 0.95, term);
    }
}

class AutoLoan extends LoanApplication {
    public AutoLoan(Applicant applicant, int term, double interestRate) {
        super("Auto", applicant, term, interestRate);
    }

    @Override
    public boolean approveLoan(Applicant applicant) {
        if (applicant.getCreditScore() >= 600 && applicant.getIncome() > applicant.getLoanAmount() / 4) {
            updateStatus("APPROVED");
            return true;
        }
        updateStatus("REJECTED");
        return false;
    }

    @Override
    public double calculateEMI() {
        double emi = computeEMI(applicant.getLoanAmount(), interestRate, term);
        return emi + 500; 
    }
}

public class loan {
    public static void main(String[] args) {
        Applicant a1 = new Applicant("Alice", 720, 80000, 500000);
        Applicant a2 = new Applicant("Bob", 610, 30000, 200000);
        Applicant a3 = new Applicant("Charlie", 680, 50000, 300000);

        LoanApplication homeLoan = new HomeLoan(a1, 240, 7.5);
        LoanApplication autoLoan = new AutoLoan(a2, 60, 10);
        LoanApplication personalLoan = new PersonalLoan(a3, 36, 15);

        System.out.println(a1.getName() + " Home Loan Approved? " + homeLoan.approveLoan(a1));
        System.out.println(homeLoan);

        System.out.println(a2.getName() + " Auto Loan Approved? " + autoLoan.approveLoan(a2));
        System.out.println(autoLoan);

        System.out.println(a3.getName() + " Personal Loan Approved? " + personalLoan.approveLoan(a3));
        System.out.println(personalLoan);
    }
}
