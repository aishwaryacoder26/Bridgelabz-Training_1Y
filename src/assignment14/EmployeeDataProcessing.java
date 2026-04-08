package assignment14;
import java.util.ArrayList;
import java.util.Collections;

public class EmployeeDataProcessing {

    public static void main(String[] args) {

        int[] ages = {25, 30, 22, 45, 28};

        ArrayList<Integer> ageList = new ArrayList<>();

        for (int age : ages) {
            ageList.add(age);
        }
        int youngest = Collections.min(ageList);
        int oldest = Collections.max(ageList);

        System.out.println("Ages: " + ageList);
        System.out.println("Youngest Employee Age = " + youngest);
        System.out.println("Oldest Employee Age = " + oldest);
    }
}