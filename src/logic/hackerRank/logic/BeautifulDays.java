package logic.hackerRank.logic;

public class BeautifulDays {
    static int beautifulDays(int i, int j, int k) {
        int beautifulCount = 0;
        for (int day = i; day <= j; day++) {
            if (isBeautiful(day, k)) {
                beautifulCount++;
            }
        }
        return beautifulCount;
    }

    static boolean isBeautiful(int day, int k) {
        int reversedDay = reverse(day);
        return Math.abs(day - reversedDay) % k == 0;
    }

    static int reverse(int n) {
        int reversed = 0;
        while (n != 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        int i = 20;
        int j = 23;
        int k = 6;
        System.out.println(beautifulDays(i, j, k)); // Output: 2
    }
    
}
