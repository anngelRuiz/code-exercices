package logic.hackerRank.logic;

public class ViralAdvertising {


    public static void main(String[] args) {
        // Test the function with the given sample input
        System.out.println(viralAdvertising(3)); // Output: 9
    }

    public static int viralAdvertising(int n) {
        int shared = 5;
        int cumulative = 0;

        for(int i=1; i<=n; i++){
            int todayLiked = shared / 2;
            cumulative += todayLiked;
            shared = todayLiked * 3;
        }

        return cumulative;

    }
}
