package logic.hackerRank.logic;

import java.util.ArrayList;
import java.util.List;

public class CompareTriplets {

    public static List<Integer> compareTriplets(List<Integer> a, List<Integer> b) {
        int score_alice =0;
        int score_bob =0;

        List<Integer> result = new ArrayList<>();

        for(int i=0; i <a.size();i++){
            if(a.get(i) != b.get(i)){
                if(a.get(i)> b.get(i)){
                    score_alice +=1;
                }else{
                    score_bob +=1;
                }
            }
        }
        result.add(score_alice);
        result.add(score_bob);
        return result;
    }

}

// https://www.hackerrank.com/challenges/compare-the-triplets/problem?isFullScreen=true