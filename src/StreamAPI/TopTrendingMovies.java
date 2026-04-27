package StreamAPI;

import java.util.*;

public class TopTrendingMovies {
    public static void main(String[] args) {

        List<Movie> movies = Arrays.asList(
                new Movie("Movie A", 8.5, 2023),
                new Movie("Movie B", 9.2, 2024),
                new Movie("Movie C", 7.8, 2022),
                new Movie("Movie D", 8.9, 2024),
                new Movie("Movie E", 9.5, 2025),
                new Movie("Movie F", 8.7, 2023)
        );

        movies.stream()
                .filter(m -> m.year >= 2023)
                .sorted((m1, m2) -> Double.compare(m2.rating, m1.rating))
                .limit(5)
                .forEach(m -> System.out.println(m.name + " - " + m.rating));
    }
}