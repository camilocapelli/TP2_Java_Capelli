import java.util.Scanner;

public class Ejercicio5_SumaPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        int suma = 0;

        System.out.print("Ingrese un número (0 para terminar): ");
        num = sc.nextInt();

        while (num != 0) {
            if (num % 2 == 0) {
                suma += num;
            }
            System.out.print("Ingrese un número (0 para terminar): ");
            num = sc.nextInt();
        }

        System.out.println("La suma de los números pares es: " + suma);

        sc.close();
    }
}
