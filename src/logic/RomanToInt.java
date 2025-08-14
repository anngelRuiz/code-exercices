package logic;

import java.util.HashMap;
import java.util.Map;

public class RomanToInt {

    public static void main(String[] args) {
        //String s = "III"; // 3
        //String s = "LVIII"; // 58
        String s = "MCMXCIV";
        int result = romanToInt(s);
        System.out.println("The integer value of " + s + " is: " + result);
    }


    public static int romanToInt(String s) {
        Map<Character, Integer> romanMap = new HashMap<>();
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);

        int total = 0;

        for(int i=0; i<s.length(); i++){

            int currentVal = romanMap.get(s.charAt(i));

            if(i + 1 < s.length() && currentVal < romanMap.get(s.charAt(i+1))){
                total -= currentVal;
            }else {
                total += currentVal;
            }
        }
        return total;
    }
}
