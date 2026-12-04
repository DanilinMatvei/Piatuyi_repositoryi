import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[][] teams = {
            {45, 31, 24, 22, 20, 17, 14, 13, 12, 10},
            {31, 18, 15, 12, 10, 8, 6, 4, 2, 1},
            {51, 30, 10, 9, 8, 7, 6, 5, 2, 1}
        };

        int[] nationalTeam = mergeAll(teams);
        System.out.println(Arrays.toString(nationalTeam)); // [51, 45, 31, 31, 30, 24, 22, 20, 18, 17]
    }

    /** Метод для слияния всех команд в одну национальную (топ-10) */
    public static int[] mergeAll(int[][] teams) {
        if (teams == null || teams.length == 0) {
            return new int[0];
        }

        // Берём топ-10 из первой команды как базовый результат
        int[] result = merge(new int[0], teams[0]);

        // Последовательно сливаем результат с каждой следующей командой
        for (int i = 1; i < teams.length; i++) {
            result = merge(result, teams[i]);
        }

        return result;
    }

    /** Метод для слияния двух отсортированных по убыванию команд (лимит 10 игроков) */
    public static int[] merge(int[] teamA, int[] teamB) {
        if (teamA == null) teamA = new int[0];
        if (teamB == null) teamB = new int[0];

        int limit = Math.min(10, teamA.length + teamB.length);
        int[] result = new int[limit];

        int i = 0;
        int j = 0;

        for (int k = 0; k < limit; k++) {
            if (i < teamA.length && (j >= teamB.length || teamA[i] >= teamB[j])) {
                result[k] = teamA[i++];
            } else {
                result[k] = teamB[j++];
            }
        }

        return result;
    }
}
