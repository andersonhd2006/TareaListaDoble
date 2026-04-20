
import java.util.Random;
public class EjercicioMatrices3 {
    public static void main(String[] args) {
        Random r = new Random();
        int[][] temp = new int[7][2];
        double sumaTotal = 0;
        System.out.println("Día | Min | Max");
        for (int i = 0; i < 7; i++) {
            temp[i][0] = r.nextInt(5) + 18; // Min
            temp[i][1] = r.nextInt(8) + 28; // Max
            sumaTotal += (temp[i][0] + temp[i][1]);
            System.out.println((i+1) + "   | " + temp[i][0] + "  | " + temp[i][1]);
        }
        System.out.printf("Promedio semanal: %.2f°C\n", (sumaTotal/14));
    }
}