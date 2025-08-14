package logic.hackerRank.logic;

import java.util.List;

public class BetweenTwoSets {

    public static int getTotalX(List<Integer> a, List<Integer> b) {

        int count =0;
        for(int i=1; i<=100; i++){
            if(isFactorOfArray(i, b) && isArrayFactoryOfNum(i, a)){
                count++;
            }
        }
        return count;
    }

    public static boolean isFactorOfArray(int num, List<Integer> list){
        for(int i: list){
            if(i % num !=0){
                return false;
            }
        }
        return true;
    }

    public static boolean isArrayFactoryOfNum(int num, List<Integer> list){
        for(int i: list){
            if(num % i != 0){
                return false;
            }
        }
        return true;
    }

}


//https://www.hackerrank.com/challenges/between-two-sets/problem?isFullScreen=true



/*
El término "son todos factores" se refiere a la relación entre un número y un conjunto de números, donde cada número del conjunto puede dividir al número principal de manera exacta, es decir, sin dejar residuo. En el contexto del problema planteado, se busca encontrar números que cumplan con dos condiciones:
Todos los elementos del primer conjunto son factores del número considerado.
El número considerado es factor de todos los elementos del segundo conjunto.
Por ejemplo, si consideramos el número 12 y los conjuntos
2
3
 y, el número 12 cumple con ambas condiciones. Todos los elementos del primer conjunto (2 y 3) son factores de 12 (12/2=6, 12/3=4), y el número 12 es factor de todos los elementos del segundo conjunto (24/12=2, 36/12=3).
En resumen, en este contexto, "ser factor" implica que un número puede dividir a otro sin dejar residuo, y al cumplir con ambas condiciones establecidas en el problema, se considera que dicho número está "entre los dos conjuntos".
 */

/*
 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            a.add(scanner.nextInt());
        }
        for (int i = 0; i < m; i++) {
            b.add(scanner.nextInt());
        }

        // Output
        System.out.println(getTotalX(a, b));

        scanner.close();
    }
 */