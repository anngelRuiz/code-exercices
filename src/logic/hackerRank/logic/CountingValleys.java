package logic.hackerRank.logic;

public class CountingValleys {

    public static void main(String[] args) {
        int steps = 8;
        String path = "UDDDUDUU";
        System.out.println(countingValleys(steps, path)); // Output: 1
    }

    static int countingValleys(int steps, String path) {
        int altitude = 0;
        int valleys = 0;

        for (char step : path.toCharArray()) {
            if (step == 'U') {
                altitude++;
                if (altitude == 0) {
                    valleys++;
                }
            } else {
                altitude--;
            }
        }

        return valleys;
    }

    public static int countingValleys2(int steps, String path) {
        int tempSteps=steps;
        int level =0;
        int index=0;
        char[] pathArr = path.toCharArray();
        int valleyCount=0;
        boolean isValley = false;
        while(tempSteps>0){
            if(pathArr[index] == 'U'){
                level ++;
            }else{
                level --;
            }

            if(level <0 && !isValley){
                isValley = true;
                valleyCount++;
            }else if(level >=0 && isValley){
                isValley = false;
            }
            System.out.println("level: " + level);
            tempSteps--;
            index++;
        }
        return valleyCount;
    }
}

//https://www.hackerrank.com/challenges/counting-valleys/problem?isFullScreen=true