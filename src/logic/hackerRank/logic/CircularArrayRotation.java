package logic.hackerRank.logic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CircularArrayRotation {

    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3);
        System.out.println(circularArrayRotation(list, 2, List.of(1,2,3)));
        // 2, 3, 1
    }

    public static List<Integer> circularArrayRotation(List<Integer> a, int k, List<Integer> queries) {
        System.out.println("List:" + a);
        System.out.println("rotationNum:" + k);
        System.out.println("Queries:" + a);

        int n = a.size();
        List<Integer> result = new ArrayList<>();

        // Perform rotations
        k %= n; // in case k is greater than list length
        List<Integer> rotatedList = new ArrayList<>(Collections.nCopies(n, 0));
        for (int i = 0; i < n; i++) {
            rotatedList.set((i + k) % n, a.get(i));
        }
        System.out.println("rotatedList" + rotatedList);

        // Get values at specified indices
        for (int i = 0; i < queries.size(); i++) {
            int numberResult = rotatedList.get(queries.get(i));
            result.add(numberResult);
        }

        System.out.println("result" + result);
        return result;
    }

}
