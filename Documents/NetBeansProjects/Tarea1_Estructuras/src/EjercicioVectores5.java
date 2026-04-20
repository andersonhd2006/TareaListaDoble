
import java.util.Random;
public class EjercicioVectores5 {
    public static void main(String[] args) {
        Random r = new Random();
        int[] señales = new int[8];
        System.out.print("Original: ");
        for (int i = 0; i < 8; i++) {
            señales[i] = r.nextInt(401) + 100;
            System.out.print(señales[i] + " ");
        }
        System.out.print("\nInvertido: ");
        for (int i = 7; i >= 0; i--) System.out.print(señales[i] + " ");
    }
}