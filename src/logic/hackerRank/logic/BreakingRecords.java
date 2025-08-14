package logic.hackerRank.logic;

public class BreakingRecords {

    public static void main(String[] args) {
        int[] scores1 = {10, 5, 20, 20, 4, 5, 2, 25, 1};
        int[] result1 = breakingRecords(scores1);
        System.out.println(result1[0] + " " + result1[1]); // Output: 2 4

        int[] scores2 = {3, 4, 21, 36, 10, 28, 35, 5, 24, 42};
        int[] result2 = breakingRecords(scores2);
        System.out.println(result2[0] + " " + result2[1]); // Output: 4 0
    }

    static int[] breakingRecords(int[] scores) {
        int minScore = scores[0];
        int maxScore = scores[0];
        int minCount = 0;
        int maxCount = 0;

        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < minScore) {
                minScore = scores[i];
                minCount++;
            } else if (scores[i] > maxScore) {
                maxScore = scores[i];
                maxCount++;
            }
        }

        return new int[]{maxCount, minCount};
    }

}
