package logic.hackerRank.logic;

public class Fibonacci {

    public static void main(String[] args) {
        int n = 12; // Ejemplo: calcular el número de Fibonacci para n=12
        System.out.println("El número de Fibonacci en la posición " + n + " es: " + fibonacci(n)); // Salida: 144
    }

    public static int fibonacci(int n){
        if(n == 0) return 0;
        if(n == 1) return 1;

        int a = 0;
        int b = 1;
        int fib = 0;

        for(int i=2; i<=n; i++){
            fib = a + b;
            a = b;
            b = fib;
        }

        return fib;

    }
}
