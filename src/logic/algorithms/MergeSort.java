package logic.algorithms;

import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {
        int[] array = {38, 27, 43, 3, 9, 82, 10};
        System.out.println("Array original: " + Arrays.toString(array));

        mergeSort(array); // Ordenar el array usando Merge Sort

        System.out.println("Array ordenado: " + Arrays.toString(array));
    }

    public static void mergeSort(int[] array){
        if(array.length < 2){
            return;
        }

        int middle = array.length / 2;
        int[] left = Arrays.copyOfRange(array, 0, middle);
        int[] right = Arrays.copyOfRange(array, middle, array.length);

        mergeSort(left);
        mergeSort(right);

        merge(array, left, right);
    }

    private static void merge(int[] array, int[] left, int[] right){
        int i=0;
        int j=0;
        int k=0;

        while(i < left.length && j< right.length){
            if(left[i] <= right[j]){
                array[k++] = left[i++];
            }else{
                array[k++] = right[j++];
            }
        }

        while(i<left.length){
            array[k++] = left[i++];
        }

        while(j<right.length){
            array[k++] = right[j++];
        }
    }
}
