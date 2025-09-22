import java.util.*;

class Person {
    protected String name;
    protected String email;
    protected final int id; 

    public Person(String name, String email, int id) {
        this.name = name;
        this.email = email;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    public void printD() {
        System.out.println("Person: " + name + " (ID: " + id + ")");
    }
}

interface Action {
    void enrollC(Course course);
    void dropC(Course course);
}

class Student extends Person implements Action {
    private Map<Course, Double> grades = new HashMap<>(); 
    private List<Course> enrolledCourses = new ArrayList<>();

    public Student(String name, String email, int id) {
        super(name, email, id);
    }

    @Override
    public void enrollC(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
        }
    }

    @Override
    public void dropC(Course course) {
        if (enrolledCourses.remove(course)) {
            course.removeStudent(this);
        }
    }

    public void assignGrade(Course course, double grade) {
        if (enrolledCourses.contains(course)) {
            grades.put(course, grade);
        }
    }

    public double calGPA() {
        if (grades.isEmpty()) return 0.0;
        double total = 0;
        for (double g : grades.values()) {
            total += g;
        }
        return total / grades.size();
    }

    @Override
    public void printD() {
        System.out.println("🎓 Student: " + name + " (ID: " + id + ")");
        System.out.println("Enrolled in: " + enrolledCourses.size() + " courses");
        System.out.println("Current GPA: " + calGPA());
    }
}

class Faculty extends Person implements Action {
    private List<Course> assignedCourses = new ArrayList<>();

    public Faculty(String name, String email, int id) {
        super(name, email, id);
    }

    @Override
    public void enrollC(Course course) {
        if (!assignedCourses.contains(course)) {
            assignedCourses.add(course);
            course.setFaculty(this);
        }
    }

    @Override
    public void dropC(Course course) {
        assignedCourses.remove(course);
        if (course.getFaculty() == this) {
            course.setFaculty(null);
        }
    }

    @Override
    public void printD() {
        System.out.println("👨‍🏫 Faculty: " + name + " (ID: " + id + ")");
        System.out.println("Teaches: " + assignedCourses.size() + " courses");
    }
}

class Course {
    private String courseName;
    private Faculty faculty;
    private List<Student> students = new ArrayList<>();

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() { return courseName; }
    public Faculty getFaculty() { return faculty; }

    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public void addStudent(Student s) {
        if (!students.contains(s)) students.add(s);
    }

    public void removeStudent(Student s) {
        students.remove(s);
    }

    public void showCourseInfo() {
        System.out.println("📚 Course: " + courseName);
        System.out.println("Faculty: " + (faculty != null ? faculty.getName() : "Not assigned"));
        System.out.println("Enrolled Students: " + students.size());
    }
}

public class connect {
    public static void main(String[] args) {
        Faculty prof = new Faculty("Dr. Smith", "smith@uni.edu", 2001);

        Student s1 = new Student("Alice", "alice@uni.edu", 101);
        Student s2 = new Student("Bob", "bob@uni.edu", 102);

        Course oop = new Course("Object Oriented Programming");

        prof.enrollC(oop);

        s1.enrollC(oop);
        s2.enrollC(oop);

        s1.assignGrade(oop, 3.7);
        s2.assignGrade(oop, 3.5);

        System.out.println("\n--- Details ---");
        prof.printD();
        s1.printD();
        s2.printD();

        System.out.println("\n--- Course Info ---");
        oop.showCourseInfo();
    }
}
