package logic.hackerRank.logic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MigratoryBirds {

    public static void main(String[] args) {
        //List<Integer> arr1 = List.of(1, 4, 4, 4, 5, 3);
        //System.out.println(migratoryBirds(arr1)); // Output: 4

        //List<Integer> arr2 = List.of(1, 2, 3, 4, 5, 4, 3, 2, 1, 3, 4);
        //System.out.println(migratoryBirds(arr2)); // Output: 3

        List<Integer> arr = List.of(1, 2, 3, 4, 5, 4, 3, 2, 1, 3, 4);
        System.out.println(migratoryBirds(arr)); // Output: 3
    }

    public static int migratoryBirds(List<Integer> arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int type: arr){
            map.put(type, map.getOrDefault(type, 1) + 1);
        }

        int maxFreq =0;
        int typeMostFred = Integer.MAX_VALUE; // Initialize with maximum possible value

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int birdType = entry.getKey();
            int frequency = entry.getValue();

            if(frequency > maxFreq || (frequency == maxFreq && birdType < typeMostFred)){
                typeMostFred = entry.getKey();
                maxFreq = entry.getValue();
            }
        }

        return typeMostFred;
    }
}

//https://www.hackerrank.com/challenges/migratory-birds/problem?isFullScreen=true