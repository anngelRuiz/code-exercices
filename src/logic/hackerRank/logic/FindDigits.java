package logic.hackerRank.logic;

public class FindDigits {

    public static void main(String[] args) {
        int n = 124;
        int divisorCount = countDivisors(n);
        System.out.println("Number of divisors: " + divisorCount);
    }

    public static int countDivisors(int n) {
        String numberAsString = String.valueOf(n);
        int count = 0;

        for (int i = 0; i < numberAsString.length(); i++) {
            int digit = Character.getNumericValue(numberAsString.charAt(i));
            if (digit != 0 && n % digit == 0) {
                count++;
            }
        }

        return count;
    }

}
