package logic.hackerRank.logic;

public class Kangaroo {


    // Best solution
    // Efficient solution
    public static String kangaroo2(int x1, int v1, int x2, int v2) {
        if (v1 > v2 && (x2 - x1) % (v1 - v2) == 0) {
            return "YES";
        } else {
            return "NO";
        }
    }

    public static String kangaroo(int x1, int v1, int x2, int v2) {
        int head = 0;
        int headJump = 0;
        int behind = 0;
        int behindJump = 0;

        if(x1 > x2){
            head = x1;
            headJump = v1;
            behind = x2;
            behindJump = v2;
        }else{
            head = x2;
            headJump = v2;
            behind = x1;
            behindJump = v1;
        }

        while(head > behind){
            head += headJump;
            behind += behindJump;

            if(head == behind){
                return "YES";
            }
        }

        return "NO";

    }

}

//https://www.hackerrank.com/challenges/kangaroo/problem?isFullScreen=true
//https://www.youtube.com/watch?v=htNoxROxYrk


/*
Formula:
(x2 - x1) % (v1 - v2) == 0


En el problema anterior, se trata de determinar si dos canguros en una línea numérica pueden alcanzar la misma posición al mismo tiempo.
Para resolverlo, se utiliza la fórmula de posición de un canguro en función del tiempo: posición = posición inicial + (salto * tiempo).
La condición para que ambos canguros se encuentren en la misma posición al mismo tiempo,
es que la diferencia entre sus posiciones iniciales sea divisible por la diferencia en sus saltos.
Esto se verifica con la expresión (x2 - x1) % (v1 - v2) == 0.
Si esta condición se cumple y el primer canguro tiene una velocidad mayor que el segundo, entonces es posible que ambos canguros se encuentren en la misma posición en algún momento y se devuelve "YES", de lo contrario se devuelve "NO".
 */