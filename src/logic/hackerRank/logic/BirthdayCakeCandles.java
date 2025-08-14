package logic.hackerRank.logic;

import java.util.Collections;
import java.util.List;

public class BirthdayCakeCandles {

    public static void main(String[] args) {
        List<Integer> candles = List.of(3, 2, 1, 3); // Change this list to test with different inputs
        int result = birthdayCakeCandles(candles);
        System.out.println(result);
    }

    public static int birthdayCakeCandles(List<Integer> candles) {
        // Sort the list to easily find the tallest candle
        Collections.sort(candles, Collections.reverseOrder());
        int tallestHeight = candles.get(0); // Height of the tallest candle
        int count = 0; // Initialize count of tallest candles

        // Count the number of tallest candles
        for (int candleHeight : candles) {
            if (candleHeight == tallestHeight) {
                count++;
            } else {
                break; // Since the list is sorted, we can break early
            }
        }

        return count;
    }

    public static int birthdayCakeCandles2(List<Integer> candles) {
        int maxHeight = 0;
        int count=0;

        for(int i=0; i<candles.size(); i++){
            if(candles.get(i) > maxHeight){
                maxHeight = candles.get(i);
                count++;
            }else if (maxHeight == candles.get(i)){
                count++;
            }
        }
        return count;
    }

}
//https://www.hackerrank.com/challenges/birthday-cake-candles/problem?isFullScreen=true