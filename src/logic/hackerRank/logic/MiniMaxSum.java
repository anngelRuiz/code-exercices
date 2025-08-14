package logic.hackerRank.logic;

import java.util.Collections;
import java.util.List;

public class MiniMaxSum {

    public static void main(String[] args) {
        miniMaxSum(List.of(5L,3L,4L,2L,1L));
    }

    public static void miniMaxSum(List<Long> arr) {
        Collections.sort(arr);
        long minSum = 0;
        long maxSum = 0;
        for (int i = 0; i < 4; i++) {
            minSum += arr.get(i);
            maxSum += arr.get(arr.size() - i - 1);
        }
        System.out.println(minSum + " " + maxSum);
    }


}
