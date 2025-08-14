package logic.hackerRank.logic;

import java.util.*;

public class ClimbingLeaderboard {

    public static List<Integer> climbingLeaderboard(List<Integer> ranked, List<Integer> player) {
        List<Integer> rankedResult = new ArrayList<>();
        Map<Integer, Integer> map = new HashMap();
        Set<Integer> set = new TreeSet<>(ranked);


        for(int score: player){
            int index=set.size();
            int prevValue =0;
            Iterator<Integer> iterator = set.iterator();
            while(iterator.hasNext()){
                int val = iterator.next();
                int postVal = iterator.hasNext()? iterator.next() : null;
                if(score <= postVal && score >= val){
                    rankedResult.add(index);
                    break;
                }
                //prevValue = val;
                index--;
            }
        }

        return rankedResult;
    }

    public static void main(String[] args){
        List<Integer> ranked = List.of(100, 100, 50, 40, 40, 20, 10);
        List<Integer> playerScore = List.of(5, 25, 50, 120);

        System.out.println(climbingLeaderboard(ranked, playerScore));

    }

}
