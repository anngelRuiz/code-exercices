package logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RotateRight {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("Right Rotation: " + rotateRightList(2, nums)); // Output: [4, 5, 1, 2, 3]
    }

    public static List<Integer> rotateRightList(int d, List<Integer> list) {

        int size = list.size();

        d = d%size;
        if(d == 0) return list; // No rotation needed

        List<Integer> rotate_arr = new ArrayList<>();

        for(int i= size - d; i < size; i++){
            rotate_arr.add(list.get(i));
        }

        for(int i=0; i<size -d; i++){
            rotate_arr.add(list.get(i));
        }

        return rotate_arr;
    }
}
