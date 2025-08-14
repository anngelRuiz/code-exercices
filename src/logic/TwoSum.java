package logic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static void main(String[] args){
        int[] arr = {5,2,6,8,7,10,};
        int[] result = twoSum(arr, 9);
        System.out.println(Arrays.toString(result));
    }

    private static int[] twoSum(int[] arr, int target){
        Map<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<arr.length; i++){
            int complement = target - arr[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }else{
                map.put(arr[i], i);
            }
        }
        return null;
    }

}
