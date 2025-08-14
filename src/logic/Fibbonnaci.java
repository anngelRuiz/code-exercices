package logic;

public class Fibbonnaci {

    public static void main(String[] args) {
        int n = 10; // Cambia este valor para calcular otros números de Fibonacci
        System.out.println("El número de Fibonacci en la posición " + n + " es: " + fibonacciIterative(n)); // Salida: 55

        System.out.println("El número de Fibonacci en la posición " + n + " es: " + fibonacciRecursive(n)); // Salida: 55
    }

    public static int fibonacciIterative(int n){
        if( n == 0) return 0;
        if( n == 1) return 1;

        int a =0;
        int b = 1;
        int fib = 0;

        for(int i=2; i<=n; i++){
            fib = a + b;
            a = b;
            b = fib;
        }
        return fib;
    }

    // Método recursivo para calcular el n-ésimo número de Fibonacci
    public static int fibonacciRecursive(int n) {
        if (n <= 0) return 0; // Caso base para F(0)
        if (n == 1) return 1; // Caso base para F(1)
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2); // F(n) = F(n-1) + F(n-2)
    }
}

