package logic;

import java.util.Arrays;
import java.util.List;

public class ReverseString {


    /*
    reverseStringStr()
    reverseStringChar()
    reverseWithBuilder()
     */
    public static void main(String[] args){
        String str = "Hola mundo";
        System.out.println(reverseStringStr(str));

        System.out.println("Reverse With Builder:");
        System.out.println(reverseWithBuilder(str));
    }

    private static String reverseStringStr(String str){
        char[] characters = str.toCharArray();
        for(int i=0, j=characters.length-1; i<j; i++, j--){
            char temp = characters[i];
            characters[i] = characters[j];
            characters[j] = temp;
        }
        return new String(characters);
    }

    public void reverseStringChar(char[] s) {

        int left =0;
        int right = s.length -1;

        while(left < right){
            char tempCharacter = s[left];
            s[left] = s[right];
            s[right] = tempCharacter;

            left ++;
            right--;
        }

        System.out.println(Arrays.toString(s));
    }

    private static String reverseWithBuilder(String str){
        return new StringBuilder(str).reverse().toString();
    }
}
