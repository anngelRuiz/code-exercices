package logic.hackerRank.logic;

import java.util.Arrays;
import java.util.List;

public class TheBirthdayBar {

    // GOOD
    public static void main(String[] args){
//        List<Integer> list = Arrays.asList(2 ,5 ,1 ,3 ,4 ,4 ,3 ,5 ,1 ,1 ,2 ,1 ,4 ,1 ,3 ,3 ,4 ,2 ,1);
//        System.out.println(birthday(list, 18, 7));
//
//        List<Integer> list2 = Arrays.asList(1 ,2 ,1 ,3 ,2);
//        System.out.println(birthday(list2, 3, 2)); // Expected 2
//
//        List<Integer> list3 = Arrays.asList(4);
//        System.out.println(birthday(list3, 4, 1)); // Expected 1

        List<Integer> list4 = Arrays.asList(2,2,1,3,2);
        System.out.println(birthday(list4, 4, 2)); // Expected 1
    }

    public static int birthday(List<Integer> s, int d, int m) {
        int count = 0;
        int sum = 0;

        // Initialize the sum of the first m squares
        for (int i = 0; i < m; i++) {
            sum += s.get(i);
        }

        // Check if the sum matches Ron's birth day
        if (sum == d) {
            count++;
        }

        // Iterate over the remaining squares
        for (int i = m; i < s.size(); i++) {
            // Add the current square and remove the first square of the previous segment
            sum = sum + s.get(i) - s.get(i - m);

            // Check if the sum matches Ron's birth day
            if (sum == d) {
                count++;
            }
        }

        return count;
    }

    public static int birthday2(List<Integer> s, int d, int m) {
        int dividedCount =0;

        for(int i=0; i<= s.size()-m; i++){
            int sum =0;
            for(int j=i; j< i + m; j++){
                sum += s.get(j);
            }

            if(sum == d){
                dividedCount++;
            }
        }
        return dividedCount;
    }
}

//https://www.hackerrank.com/challenges/the-birthday-bar/problem?isFullScreen=true
