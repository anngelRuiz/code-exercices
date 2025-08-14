package logic.hackerRank.logic;

import java.util.List;

public class ElectronicsShop {

    public static void main(String[] args) {
        int b = 10;
        int[] keyboards = {3, 1};
        int[] drives = {5, 2, 8};
        System.out.println(getMoneySpent(keyboards, drives, b)); // Output: 9

        b = 5;
        keyboards = new int[]{4};
        drives = new int[]{5};
        System.out.println(getMoneySpent(keyboards, drives, b)); // Output: -1
    }

    public static int getMoneySpent(int[] keyboards, int[] drives, int b) {
        int maxSpent = -1;

        for(int keyB: keyboards){
            for(int d: drives){
                int sum = keyB + d;
                if(sum <= b){
                    maxSpent = Math.max(maxSpent, sum);
                }

            }
        }
        return maxSpent;
    }

    static int getMoneySpent2(List<Integer> keyboards, List<Integer> drives, int b) {
        int maxSpent = -1; // Initialize with -1, as specified in the problem

        // Iterate through each combination of keyboard and USB drive prices
        for (int keyboardPrice : keyboards) {
            for (int drivePrice : drives) {
                int totalSpent = keyboardPrice + drivePrice;
                // Update maxSpent if the total spent is within budget and greater than current maxSpent
                if (totalSpent <= b && totalSpent > maxSpent) {
                    maxSpent = totalSpent;
                }
            }
        }

        return maxSpent; // Return the maximum amount spent within budget
    }
}

//https://www.hackerrank.com/challenges/electronics-shop/problem?isFullScreen=true