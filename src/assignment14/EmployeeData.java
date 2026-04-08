package assignment14;
import java.util.ArrayList;
import java.util.Collections;

public class EmployeeData {

    public static void main(String[] args) {

        int[] ages = {25, 30, 22, 45, 28};

        ArrayList<Integer> ageList = new ArrayList<>();

        for (int age : ages) {
            ageList.add(age);
        }
        int youngest = Collections.min(ageList);
        int oldest = Collections.max(ageList);

        System.out.println("Age List: " + ageList);
        System.out.println("Youngest Age: " + youngest);
        System.out.println("Oldest Age: " + oldest);
    }
}