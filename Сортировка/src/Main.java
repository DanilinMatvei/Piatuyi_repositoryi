
import java.io.*;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws IOException {
        int[][] teams = {
                { 45, 31, 24, 22, 20, 17, 14, 13, 12, 10 },
                { 31, 18, 15, 12, 10, 8, 6, 4, 2, 1 },
                { 51, 30, 10, 9, 8, 7, 6, 5, 2, 1 }
        };

        int[] nationalTeam = mergeAll(teams);
        System.out.println(Arrays.toString(nationalTeam)); // [51, 45, 31, 31, 30, 24, 22, 20, 18, 17]
    }

    public static int[] mergeAll(int[][] teams) {
        if (teams == null || teams.length == 0) {
            return new int[0];
        }

        int[] result = Arrays.copyOf(teams[0], Math.min(10, teams[0].length));

        for (int i = 1; i < teams.length; i++) {
            result = merge(result, teams[i]);
        }

        return result;
    }

    public static int[] merge(int[] teamA, int[] teamB) {
        int limit = Math.min(10, teamA.length + teamB.length);
        int[] result = new int[limit];

        int i = 0;
        int j = 0;
        int k = 0;

        while (k < limit && i < teamA.length && j < teamB.length) {
            if (teamA[i] >= teamB[j]) {
                result[k++] = teamA[i++];
            } else {
                result[k++] = teamB[j++];
            }
        }

        while (k < limit && i < teamA.length) {
            result[k++] = teamA[i++];
        }
        while (k < limit && j < teamB.length) {
            result[k++] = teamB[j++];
        }

        return result;
    }
}


