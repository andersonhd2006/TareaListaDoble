
import java.util.Random;
public class EjercicioVectores2 {
    public static void main(String[] args) {
        Random r = new Random();
        double[] notas = new double[15];
        double mayor = 0;
        int aprobados = 0;
        for (int i = 0; i < 15; i++) {
            notas[i] = r.nextInt(21);
            if (notas[i] > mayor) mayor = notas[i];
            if (notas[i] >= 10.5) aprobados++;
            System.out.print("[" + notas[i] + "] ");
        }
        System.out.println("\nNota mayor: " + mayor + " | Aprobados: " + aprobados);
    }
}