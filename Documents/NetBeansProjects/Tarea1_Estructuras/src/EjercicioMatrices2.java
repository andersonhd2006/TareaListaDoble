
import java.util.Random;
public class EjercicioMatrices2 {
    public static void main(String[] args) {
        Random r = new Random();
        int[][] asientos = new int[5][6];
        int ocupados = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                asientos[i][j] = r.nextInt(2);
                if (asientos[i][j] == 1) ocupados++;
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Ocupación: " + (ocupados * 100 / 30) + "%");
    }
}