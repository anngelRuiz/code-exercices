package logic.hackerRank.logic;

import java.util.Arrays;
import java.util.List;

public class DivisibleSumPairs {

    public static void main(String[] args) {
        int k = 3;
        List<Integer> ar = Arrays.asList(1, 3, 2, 6, 1, 2);
        int result = divisibleSumPairs(k, ar);
        System.out.println("Result: " + result);
    }

    public static int divisibleSumPairs(int k, List<Integer> ar) {
        int count=0;
        int size = ar.size();
        for(int i = 0; i < size - 1; i++){
            for(int j = i + 1; j < size; j++){
                if(i < j && (ar.get(i) + ar.get(j)) % k ==0){
                    count++;
                }
            }
        }
        return count;
    }
}

//https://www.hackerrank.com/challenges/divisible-sum-pairs/problem?isFullScreen=true