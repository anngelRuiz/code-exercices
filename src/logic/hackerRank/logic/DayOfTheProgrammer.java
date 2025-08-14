package logic.hackerRank.logic;

public class DayOfTheProgrammer {

    public static void main(String[] args) {
        int year1 = 2017;
        int year2 = 2016;
        int year3 = 1800;

        System.out.println(dayOfProgrammer(year1)); // Output: 13.09.2017
        System.out.println(dayOfProgrammer(year2)); // Output: 12.09.2016
        System.out.println(dayOfProgrammer(2100)); // Output: 12.09.1800
    }

    public static String dayOfProgrammer2(int year) {
        if (year == 1918) {
            return "26.09.1918";
        }

        boolean leap = false;
        if (year < 1918) {
            if (year % 4 == 0) {
                leap = true;
            }
        } else {
            if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
                leap = true;
            }
        }

        if (leap) {
            return "12.09." + year;
        } else {
            return "13.09." + year;
        }
    }


    public static String dayOfProgrammer(int year) {
        if (year == 1918) { // Caso especial para el año de transición 1918
            return "26.09.1918"; // En 1918, después del 31 de enero, el siguiente día fue el 14 de febrero, pero este año en particular el 14 de febrero fue el día 32, por lo que el Día del Programador fue el 256 - 243 = 13 días después del 31 de enero, es decir, el 13 de septiembre de 1918.
        }

        boolean leap = false;
        if (year < 1918) { // Si estamos antes de 1918, usamos el calendario Juliano
            if (year % 4 == 0) {
                leap = true;
            }
        } else { // Si estamos después de 1918, usamos el calendario Gregoriano
            if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
                leap = true;
            }
        }

        if (leap) { // Si es un año bisiesto
            return "12.09." + year; // En años bisiestos, el Día del Programador es el 256 - 244 = 12 días después del 31 de enero, es decir, el 12 de septiembre.
        } else { // Si no es un año bisiesto
            return "13.09." + year; // En años no bisiestos, el Día del Programador es el 256 - 243 = 13 días después del 31 de enero, es decir, el 13 de septiembre.
        }
    }

}

//https://www.hackerrank.com/challenges/day-of-the-programmer/problem?isFullScreen=true