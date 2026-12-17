import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {
        Integer[] indices = new Integer[players.length];

        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                if (scores[a] != scores[b]) {
                    return Integer.compare(scores[b], scores[a]);
                }

                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indices.length; i++) {
            sortedPlayers[i] = players[indices[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"zara", "Alex", "bob", "alex"};
        int[] scores = {90, 100, 90, 100};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}

