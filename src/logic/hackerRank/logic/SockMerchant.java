package logic.hackerRank.logic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SockMerchant {

    public static int sockMerchant(int n, List<Integer> ar) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: ar){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        int sockCount =0;
        for(int count : map.values()){
            sockCount += count / 2;
        }
        return sockCount;
    }


    public static void main(String[] args) {
        int n = 9;
        List<Integer> ar = Arrays.asList(10, 20, 20, 10, 10, 30, 50, 10, 20);
        System.out.println(sockMerchant(n, ar)); // Output: 3
    }
}

//https://www.hackerrank.com/challenges/sock-merchant/problem?isFullScreen=true