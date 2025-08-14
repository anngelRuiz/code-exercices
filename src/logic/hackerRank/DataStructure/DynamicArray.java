package logic.hackerRank.DataStructure;

import java.util.ArrayList;
import java.util.List;

public class DynamicArray {


    public static List<Integer> dynamicArray(int n, List<List<Integer>> queries) {
        List<List<Integer>> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(new ArrayList<>());
        }
        int lastAnswer = 0;
        List<Integer> result = new ArrayList<>();

        for (List<Integer> query : queries) {
            int q = query.get(0);
            int x = query.get(1);
            int y = query.get(2);
            int idx = (x ^ lastAnswer) % n;

            if (q == 1) {
                arr.get(idx).add(y);
            } else if (q == 2) {
                int size = arr.get(idx).size();
                lastAnswer = arr.get(idx).get(y % size);
                result.add(lastAnswer);
            }
        }

        return result;
    }
}
