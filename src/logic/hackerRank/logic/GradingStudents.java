package logic.hackerRank.logic;

import java.util.List;

public class GradingStudents {

    public static List<Integer> gradingStudents(List<Integer> grades) {
        // Write your code here
        for(int i=0; i<=grades.size()-1; i++){
            if(grades.get(i)<38){
                continue;
            }

             if((grades.get(i)%5==3) || (grades.get(i)%5==4)){
                grades.set(i, grades.get(i) + (5 - grades.get(i)%5));
            }
        }
        return grades;
    }
}

//https://www.hackerrank.com/challenges/grading/problem?isFullScreen=true