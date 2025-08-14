package logic.algorithms;

import java.util.Arrays;

public class BinarySearch {


    public static void main(String[] args){
        int[] arr = new int[]{5,4,6,2,1,3,9,8,7,10};
        Arrays.sort(arr);
        int index = binarySearch(arr, 9);
        System.out.println(Arrays.toString(arr));
    }

    private static int binarySearch(int[] arr, int target){
        int left = 0;
        int right = arr.length-1;

        while(left < right){

            int middle = left + (right - left) / 2;

            if(arr[middle] == target){
                return middle;
            }

            if(arr[middle] < target){
                left = middle+1;
            }else{
                right = middle-1;
            }

        }
        return left;
    }

    private static int arrayBinarySerach(int[] arr, int target){
        return Arrays.binarySearch(arr, target);
    }

}
