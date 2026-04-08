package assignment14;
import java.util.ArrayList;
import java.util.Objects;

public class ProductRatings {

    public static void main(String[] args) {

        int[] ratings1 = {5, 4, 3, 5};

        ArrayList<Integer> ratings2 = new ArrayList<>();
        ratings2.add(4);
        ratings2.add(null);
        ratings2.add(5);
        ratings2.add(2);

        ArrayList<Integer> combined = new ArrayList<>();

        for (int r : ratings1) {
            combined.add(r);
        }

        combined.addAll(ratings2);

        int sum = 0;
        int count = 0;

        for (Integer r : combined) {
            if (Objects.nonNull(r)) {
                sum += r;
                count++;
            }
        }

        double average = (count == 0) ? 0.0 : (double) sum / count;

        System.out.println("Combined Ratings: " + combined);
        System.out.println("Average Rating: " + average);
    }
}
