package logic.hackerRank.DataStructure;

import java.util.List;

public class HourglassSum {

    public static int hourglassSum(List<List<Integer>> arr) {
        int rows = arr.size();
        int columns = arr.get(0).size();

        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<rows-2; i++){
            for(int j=0; j<columns-2; j++){
                int current_sum = arr.get(i).get(j) + arr.get(i).get(j+1) + arr.get(i).get(j+2) +
                        arr.get(i+1).get(j+1) +
                        arr.get(i+2).get(j) + arr.get(i+2).get(j+1) + arr.get(i+2).get(j+2);
                maxSum = Math.max(maxSum, current_sum);
            }
        }

        return maxSum;
    }
}


//https://www.hackerrank.com/challenges/2d-array/problem?isFullScreen=true