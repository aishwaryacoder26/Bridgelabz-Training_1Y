import java.util.Scanner;
import com.university.department.cse.Course;

public class AppMain {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Code: ");
        int code = sc.nextInt();

        Course c = new Course();
        c.setCourse(name, code);

        System.out.println("\n--- Course Details ---");
        c.displayCourse();

        sc.close();
    }
}