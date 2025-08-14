package logic.hackerRank.DataStructure;

import java.util.*;

public class SparseArrays {

    public static List<Integer> matchingStrings(List<String> stringList, List<String> queries) {
        // Write your code here

        HashMap<String, Integer> queriesCount = new LinkedHashMap<>();
        List<Integer> result = new ArrayList<>();

        for(String querie:queries){
            queriesCount.put(querie, 0);
        }

        for(String str: stringList){
            if(queriesCount.containsKey(str)){
                int value = queriesCount.get(str);
                queriesCount.put(str, value+1);
            }
        }

        for(Map.Entry<String, Integer> entry: queriesCount.entrySet()){
            result.add(entry.getValue());
        }


        return result;
    }

    public static List<Integer> matchingStrings2(List<String> stringList, List<String> queries) {
        //int[] result = new int[queries.size()];
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<queries.size(); i++){
            int count =0;
            for(String str: stringList){
                if(str.equals(queries.get(i))){
                    count++;
                }
            }
            result.add(count);
        }

        return result;
    }

    // TODO: Make with an Array instread of a List

}


//https://www.hackerrank.com/challenges/sparse-arrays/problem?isFullScreen=true