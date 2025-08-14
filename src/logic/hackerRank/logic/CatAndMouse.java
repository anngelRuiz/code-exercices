package logic.hackerRank.logic;

public class CatAndMouse {

    public static void main(String[] args) {
        int x = 2;
        int y = 5;
        int z = 4;
        System.out.println(catAndMouse(x, y, z)); // Output: Cat b

        x = 1;
        y = 2;
        z = 3;
        System.out.println(catAndMouse(x, y, z)); // Output: Cat b

        x = 1;
        y = 3;
        z = 2;
        System.out.println(catAndMouse(x, y, z)); // Output: Mouse C
    }

    // best solution
    public static String catAndMouse(int x, int y, int z) {
        int distCatA = Math.abs(x - z);
        int distCatB = Math.abs(y - z);

        if (distCatA < distCatB) {
            return "Cat A";
        } else if (distCatB < distCatA) {
            return "Cat B";
        } else {
            return "Mouse C";
        }
    }

    public static String catAndMouse2(int x, int y, int z) {
        while(x != z && y != z){
            x = x < z ? x + 1: x - 1;
            y = y < z ? y + 1: y - 1;
        }

        if(x == z && y == z){
            return "Mouse C";
        }else if(x==z){
            return "Cat A";
        }else{
            return "Cat B";
        }
    }


}


//https://www.hackerrank.com/challenges/cats-and-a-mouse/problem?isFullScreen=true