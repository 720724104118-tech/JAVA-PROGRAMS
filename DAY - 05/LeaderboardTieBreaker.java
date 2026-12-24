import java.util.Arrays;
import java.util.Comparator;

class LeaderboardTieBreaker {

    static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must be equal");
        }

        Integer[] indices = new Integer[players.length];

        for (int i = 0; i < players.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, new Comparator<Integer>() {

            @Override
            public int compare(Integer a, Integer b) {

                // Sort scores in descending order
                int scoreCompare = Integer.compare(scores[b], scores[a]);

                if (scoreCompare != 0) {
                    return scoreCompare;
                }

                // If scores are equal, sort names alphabetically
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indices.length; i++) {
            sortedPlayers[i] = players[indices[i]];
        }

        // Update players array in place
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"zoro", "Alice", "bob", "Charlie"};

        int[] scores = {90, 100, 90, 100};

        rankPlayers(players, scores);

        System.out.println("Ranked Players:");

        System.out.println(Arrays.toString(players));

        System.out.println("Original Scores:");

        System.out.println(Arrays.toString(scores));
    }
}
