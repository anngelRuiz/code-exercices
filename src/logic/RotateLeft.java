package logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RotateLeft {

    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(rotateLeftList(2, nums));

        int[] arr = new int[]{1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(rotateLeftArr(2, arr)));
    }

    public static List<Integer> rotateLeftList(int d, List<Integer> list) {
        int size = list.size();
        List<Integer> rotated_arr = new ArrayList<>();
        //int i=0;
        int rotate_index = d;

        while(rotate_index < size){
            rotated_arr.add(list.get(rotate_index));
            rotate_index++;
        }

        rotate_index = 0;
        while(rotate_index < d){
            rotated_arr.add(list.get(rotate_index));
            rotate_index++;
        }

        return rotated_arr;
    }

    /*
1, 2, 3, 4, 5
3, 4, 5, 1, 2
*/

    public static int[] rotateLeftArr(int d, int[] arr) {
        int size = arr.length;
        int[] rotated_arr = new int[size];
        int i= 0;
        int rotate_index = d;

        while(rotate_index < size){
            rotated_arr[i] = arr[rotate_index];
            i++;
            rotate_index++;
        }

        rotate_index = 0;
        while(rotate_index < d){
            rotated_arr[i] = arr[rotate_index];
            i++;
            rotate_index++;
        }

        return rotated_arr;
    }


}

/*
1, 2, 3, 4, 5
3, 4, 5, 1, 2
*/
//https://www.hackerrank.com/challenges/array-left-rotation/problem?isFullScreen=true