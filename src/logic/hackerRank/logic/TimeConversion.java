package logic.hackerRank.logic;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeConversion {

    public static void main(String[] args) {
        String time12Hour = "12:45:54PM";
        String militaryTime = timeConversion(time12Hour);
        System.out.println(militaryTime); // Output: 12:45:54
    }

    public static String timeConversion(String input) {
        String time = "";
        String[] parts = input.split(":");

        int hours = Integer.parseInt(parts[0]);
        int miniutes = Integer.parseInt(parts[1]);
        int seconds = Integer.parseInt(parts[2].replace("AM", "").replace("PM", ""));

        if(parts[2].endsWith("PM") && hours != 12){
            hours += 12;
        }else if(parts[2].endsWith("AM") && hours == 12){
            hours =0;
        }

        time = String.format("%02d:%02d:%02d", hours, miniutes, seconds);
        return time;
    }

    public static String timeConversion2(String s) {
        int hours = Integer.parseInt(s.substring(0, 2));
        int minutes = Integer.parseInt(s.substring(3, 5));
        int seconds = Integer.parseInt(s.substring(6, 8));

        // Adjust hours based on AM or PM
        if (s.endsWith("PM") && hours != 12) {
            hours += 12;
        } else if (s.endsWith("AM") && hours == 12) {
            hours = 0;
        }

        // Format the result as 24-hour time
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

}

//https://www.hackerrank.com/challenges/time-conversion/problem?isFullScreen=true