import java.util.Scanner;

public class Euclides {

    // Algoritmo de Euclides: máximo común divisor de a y b
    public static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer número: ");
        int a = sc.nextInt();
        System.out.print("Introduce el segundo número: ");
        int b = sc.nextInt();

        System.out.println("El MCD de " + a + " y " + b + " es: " + mcd(a, b));
        sc.close();
    }
}