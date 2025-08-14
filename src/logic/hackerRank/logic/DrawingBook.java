package logic.hackerRank.logic;

public class DrawingBook {

    public static void main(String[] args){
        System.out.println(pageCount(6,2));//1
        //System.out.println(pageCount(5,4));//0
        //System.out.println(pageCount(6,5));//1

    }

    // 0-1 | 2-3 | 4-5 | 6-
    public static int pageCount(int n, int p) {
        int fromFront = p / 2;
        int fromBack = (n / 2) - (p / 2);

        return Math.min(fromFront, fromBack);
    }


    public static int pageCount2(int n, int p) {
        if((p ==0 ||p ==1) || (p==n || (n%2!=0 && p==n-1))){
            return 0;
        }

        int count=0;
        for(int i=2, j=n-2; i<=n/2; i+=2,j-=2){
            if((i==p || i+1==p) || (j==p || j-1==p)){
                return count+1;
            }
            count++;
        }
        return count;
    }

}

//https://www.hackerrank.com/challenges/drawing-book/problem?isFullScreen=true