package logic.hackerRank.logic;

public class Staircase {

    public static void main(String[] args) {
        int n = 6; // Change this value to change the size of the staircase
        staircase(n);
    }

    public static void staircase(int n) {

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }

            for(int y=1; y<=i; y++){
                System.out.print("#");
            }
            System.out.println();
        }

    }

    public static void staircase2(int n) {
        int spaces = n-1;
        int hash = 1;

        for(int i=0; i<n; i++){
            for(int j=0; j<spaces; j++){
                System.out.print(" ");
            }
            spaces--;

            for(int k=0; k< hash; k++){
                System.out.print("#");
            }
            System.out.println();
            hash++;
        }

    }

}

//https://www.hackerrank.com/challenges/staircase/problem?isFullScreen=true