package logic.hackerRank.logic;

import java.util.List;

public class DiagonalDifference {

    public static int diagonalDifference(List<List<Integer>> arr) {
        int sum_left_to_right = 0;
        int sum_right_to_left = 0;

        int rows = arr.size();
        int columns = arr.get(0).size();

        int pointRowX = 0;
        int pointColY = 0;
        int pointRowXRev = 0;
        int pointColYRev = arr.size()-1;

        while(pointRowX < rows && pointColY < columns && pointColYRev >= 0){
            sum_left_to_right += arr.get(pointRowX).get(pointColY);
            sum_right_to_left += arr.get(pointRowXRev).get(pointColYRev);

            pointRowX ++;
            pointColY ++;
            pointRowXRev ++;
            pointColYRev --;
        }

        return Math.abs(sum_left_to_right - sum_right_to_left);
    }
}

//https://www.hackerrank.com/challenges/diagonal-difference/problem?isFullScreen=true