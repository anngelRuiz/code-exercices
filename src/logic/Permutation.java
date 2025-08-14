package logic;

import java.util.HashMap;
import java.util.Map;

public class Permutation {

    public static void main(String[] args){
        String str1 = "abcdt";
        String str2 = "dabct";

        System.out.println(arePermutations(str1, str2));
    }

    private static boolean arePermutations(String str1, String str2){
        if(str1.length() != str2.length()){
            return false;
        }

        Map<Character, Integer> map = new HashMap<>();
        for(char c: str1.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) +1);
        }

        for(char c:str2.toCharArray()){
            int count = map.getOrDefault(c, 0);
            if(count == 0){
                return false;
            }
            map.put(c, count-1);
        }

        return true;
    }
}
