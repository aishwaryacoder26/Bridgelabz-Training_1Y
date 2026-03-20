import college.student.Student;
import college.faculty.Faculty;

public class MainApp {
    public static void main(String[] args) {
        Student s = new Student("Aishwarya", 101);
        s.displayStudent();

        System.out.println();
        Faculty f = new Faculty("Dr. Sharma", "Computer Science");
        f.displayFaculty();
    }
}