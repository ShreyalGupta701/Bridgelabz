import java.util.*;

class User {
    protected String name;
    protected String email;
    protected final int userId; 

    public User(String name, String email, int userId) {
        this.name = name;
        this.email = email;
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public int getUserId() {
        return userId;
    }
}

class Learn extends User implements IC {
    private List<Quiz> completedQuizzes = new ArrayList<>();

    public Learn(String name, String email, int userId) {
        super(name, email, userId);
    }

    public void takeQuiz(Quiz quiz, List<String> userAnswers) {
        quiz.attemptQuiz(userAnswers);
        completedQuizzes.add(quiz);
    }

    @Override
    public void certificate() {
        System.out.println("🎓 Certificate of Completion (Short Course)");
        System.out.println("Awarded to: " + name + " [Learner ID: " + userId + "]");
    }
}

class Instructor extends User implements IC {
    private String expert;

    public Instructor(String name, String email, int userId, String expertise) {
        super(name, email, userId);
        this.expert = expertise;
    }

    @Override
    public void certificate() {
        System.out.println("📜 Certificate of Teaching Excellence (Full-Time Instructor)");
        System.out.println("Issued to: " + name + " [Instructor ID: " + userId + "]");
    }
}

interface IC {
    void certificate();
}

class Quiz {
    private List<String> quest;
    private List<String> ans;  
    private int score;

    public Quiz(String difficulty, List<String> questions, List<String> answers) {
        this.quest = new ArrayList<>(questions);
        this.ans = new ArrayList<>(answers);
        this.score = 0;

        System.out.println("Quiz created with difficulty: " + difficulty);
    }

    public void attemptQuiz(List<String> userAnswers) {
        score = 0;
        for (int i = 0; i < ans.size(); i++) {
            if (ans.get(i).equalsIgnoreCase(userAnswers.get(i))) {
                score++;
            }
        }
    }

    public double getPer() {
        return ((double) score / ans.size()) * 100;
    }

    public int getScore() {
        return score;
    }

    private List<String> getQuestions() {
        return Collections.unmodifiableList(quest);
    }

    public void displayQ() {
        for (int i = 0; i < quest.size(); i++) {
            System.out.println((i + 1) + ". " + quest.get(i));
        }
    }
}

public class EduMen {
    public static void main(String[] args) {
        Learn learner = new Learn("Alice", "alice@edu.com", 101);
        Instructor instructor = new Instructor("Dr. Smith", "smith@edu.com", 5001, "Computer Science");

        List<String> qns = Arrays.asList("2+2=?", "Capital of France?", "OOP stands for?");
        List<String> ans = Arrays.asList("4", "Paris", "Object Oriented Programming");
        Quiz quiz = new Quiz("Medium", qns, ans);

        System.out.println("\n--- Learner Attempts Quiz ---");
        quiz.displayQ();
        List<String> userAns = Arrays.asList("4", "Paris", "Object Oriented Programming"); 
        learner.takeQuiz(quiz, userAns);

        System.out.println("Score: " + quiz.getScore());
        System.out.println("Percentage: " + quiz.getPer() + "%");

        System.out.println("\n--- Certificates ---");
        learner.certificate();    
        instructor.certificate(); 
    }
}
