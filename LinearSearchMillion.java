import java.util.Random;
import java.util.Scanner;
public class LinearSearchMillion {
    public static void main(String[] args) {
        int n = 1_000_000;
        int[] datos = new int[n];
        Random rand = new Random();
        // Llenar arreglo con números aleatorios
        for (int i = 0; i < n; i++) {
            datos[i] = rand.nextInt(10_000_000);
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el número a buscar: ");
        int target = sc.nextInt();

        System.out.println("Buscando el número en el arreglo...");

        long inicio = System.currentTimeMillis();
        int index = linearSearch(datos, target);
        long fin = System.currentTimeMillis();

        if (index != -1) {
            System.out.println("Número encontrado en la posición: " + index);
        } else {
            System.out.println("Número no encontrado");
        }

        System.out.println("Tiempo total de búsqueda: " + (fin - inicio) + " ms");
        sc.close();
    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // devuelve la posición donde se encuentra
            }
        }
        return -1; // no encontrado
    }
}
