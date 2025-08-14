package logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReverseList {

    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(1, 4, 3, 2);
        System.out.println(reverseList(nums));
    }

    public static List<Integer> reverseList(List<Integer> a) {
        int lastPosition = a.size()-1;
        for(int i=0; i<(a.size())/2; i++){
            int aux = a.get(i);
            a.set(i, a.get(lastPosition));
            a.set(lastPosition, aux);
            lastPosition--;
        }
        return a;
    }

    // Using a new List - not best solution
    public static List<Integer> reverseArray(List<Integer> arr) {
        int size = arr.size();
        List<Integer> tempList = new ArrayList<>();

        for(int i=size - 1; i>-1; i--){
            tempList.add(arr.get(i));
        }
        return tempList;
    }


}


/*
https://www.hackerrank.com/challenges/arrays-ds/problem?isFullScreen=true
1, 4, 3, 2
2, 3, 4, 1

1, 4, 3, 2
0        3
*/