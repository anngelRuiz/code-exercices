package logic.hackerRank.logic;

import java.util.List;

public class AngryProfessor {

    public static String angryProfessor(int k, List<Integer> a) {
        int onTimeCount =0;
        for(int time: a){
            if(time <= 0){
                onTimeCount ++;
            }
        }
        return onTimeCount >= k? "NO": "YES";
    }

    public static void main(String[] args) {
        // Sample Input
        List<Integer> h = List.of(-1, -3, -4, 2);
        String word = "abc";

        // Sample Output
        System.out.println(angryProfessor(3, h)); // Output: 9
    }

}

//https://www.hackerrank.com/challenges/angry-professor/problem?isFullScreen=true