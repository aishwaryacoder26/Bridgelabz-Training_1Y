public class GameScoreboard {

    public static void main(String[] args) {

        Integer[] scores = {10, null, 20, 15, null, 5};

        int notPlayed = 0;
        int total = 0;

        for (Integer score : scores) {
            if (score == null) {
                notPlayed++;
            } else {
                total += score;
            }
        }

        System.out.println("Players not played: " + notPlayed);
        System.out.println("Total Score: " + total);
    }
}