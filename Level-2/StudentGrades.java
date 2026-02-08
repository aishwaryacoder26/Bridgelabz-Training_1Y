import java.util.Scanner;
public class StudentGrades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[][] marks = new int[n][3];
        double[] percent = new double[n];
        String[] grade = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter marks of student " + (i+1) + " (Physics, Chemistry, Maths):");
            for (int j = 0; j < 3; j++) {
                int m = sc.nextInt();
                if (m < 0) { System.out.println("Invalid, re-enter student " + (i+1)); i--; break; }
                marks[i][j] = m;
            }
        }
        for (int i = 0; i < n; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            percent[i] = total / 3.0;
            grade[i] = (percent[i] >= 90) ? "A" : (percent[i] >= 75) ? "B" : (percent[i] >= 50) ? "C" : "D";
        }
        System.out.println("\nResults:");
        for (int i = 0; i < n; i++)
            System.out.println("Student " + (i+1) + " -> %: " + percent[i] + ", Grade: " + grade[i]);
    }
}
