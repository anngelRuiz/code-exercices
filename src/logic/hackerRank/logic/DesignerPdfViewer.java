package logic.hackerRank.logic;

import java.util.List;

public class DesignerPdfViewer {

    public static int designerPdfViewer(List<Integer> h, String word) {
        System.out.println("Word: " + word);
        int maxHeight = 0;
        for(char ch: word.toCharArray()){
            int index = ch - 'a';
            if(h.get(index) > maxHeight){
                maxHeight = h.get(index);
            }
        }

        return maxHeight * word.length();
    }

    public static void main(String[] args) {
        // Sample Input
        List<Integer> h = List.of(1, 3, 1, 3, 1, 4, 1, 3, 2, 5, 5, 5, 5, 1, 1, 5, 5, 1, 5, 2, 5, 5, 5, 5, 5, 5);
        String word = "abc";

        // Sample Output
        System.out.println(designerPdfViewer(h, word)); // Output: 9
    }

}

/*
In the expression int index = ch - 'a';, ch is a character, and 'a' is also a character literal representing the character 'a'.

In Java, characters are represented as Unicode values, where each character has a numerical value assigned to it. The character 'a' has a Unicode value of 97, 'b' has a value of 98, and so on, in increasing order.

So, when you subtract 'a' from ch, you're essentially subtracting the Unicode value of 'a' from the Unicode value of ch. This operation gives you an integer representing the relative position of ch in the English alphabet. For example:

If ch is 'a', then index will be 0.
If ch is 'b', then index will be 1.
If ch is 'c', then index will be 2.
And so on...
This technique is often used to convert characters into zero-based indices for logic.arrays or lists, especially when dealing with alphabetical sequences.
*/
