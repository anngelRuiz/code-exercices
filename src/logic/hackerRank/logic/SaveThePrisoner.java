package logic.hackerRank.logic;

public class SaveThePrisoner {

    public static void main(String[] args) {
        System.out.println(saveThePrisoner2(4, 6, 2)); //3
        //System.out.println(saveThePrisoner(5, 2, 1)); //2
    }

    public static int saveThePrisoner2(int n, int m, int s) {
        int lastPrisoner  = (m - 1 + s) % n;
        if (lastPrisoner  == 0)
            return n;
        else
            return lastPrisoner;
    }

    public static int saveThePrisoner(int n, int m, int s) {
        int current = s;
        for(int i=1; i<m; i++){
            if(current ==n){
                current = 1;
            }else {
                current++;
            }
        }
        return current;
    }


}
