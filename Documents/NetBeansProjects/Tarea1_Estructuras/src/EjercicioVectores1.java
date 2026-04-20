
import java.util.Random;
public class EjercicioVectores1 {
    public static void main(String[] args) {
        Random r = new Random();
        int[] humedad = new int[12];
        int suma = 0, criticos = 0;
        System.out.println("--- REGISTRO DE HUMEDAD ---");
        for (int i = 0; i < 12; i++) {
            humedad[i] = r.nextInt(36) + 60; // 60 a 95
            suma += humedad[i];
            if (humedad[i] > 85) criticos++;
            System.out.println("Hora " + (i+1) + ": " + humedad[i] + "%");
        }
        System.out.println("Promedio: " + (suma/12.0) + "% | Críticos: " + criticos);
    }
}