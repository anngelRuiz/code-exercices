package logic.leetcode;

// Leetcode
public class ClimbStairs {

    public static void main(String[] args) {
        System.out.println(climbStairs(2)); // Output: 2
        System.out.println(climbStairs(3)); // Output: 3
        System.out.println(climbStairs(12)); // Output: 233
    }

    public static int climbStairs(int n) {
        // Base cases
        if (n == 0) return 1; // 1 way to stay at ground
        if (n == 1) return 1; // 1 way to climb 1 step

        // Create a DP array
        int[] dp = new int[n + 1];
        dp[0] = 1; // 1 way to stay at ground
        dp[1] = 1; // 1 way to climb 1 step

        // Fill the DP array
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2]; // Sum of ways from previous two steps
        }

        return dp[n]; // Return the total ways to reach n steps
    }

}
