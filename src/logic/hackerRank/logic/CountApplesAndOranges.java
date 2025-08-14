package logic.hackerRank.logic;

import java.util.List;

public class CountApplesAndOranges {

    public static void countApplesAndOranges(int s, int t, int a, int b, List<Integer> apples, List<Integer> oranges) {
        // Write your code here
        int appleCount = 0;
        int orangeCount = 0;

        for (int appleDistance : apples) {
            int applePosition = a + appleDistance;
            if (applePosition >= s && applePosition <= t) {
                appleCount++;
            }
        }

        for (int orangeDistance : oranges) {
            int orangePosition = b + orangeDistance;
            if (orangePosition >= s && orangePosition <= t) {
                orangeCount++;
            }
        }

        System.out.println(appleCount);
        System.out.println(orangeCount);
    }
}

//https://www.hackerrank.com/challenges/apple-and-orange/problem?isFullScreen=true