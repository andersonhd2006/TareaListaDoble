
import java.util.Random;
public class EjercicioMatrices5 {
    public static void main(String[] args) {
        Random r = new Random();
        int[][] ventas = new int[2][3];
        for (int i = 0; i < 2; i++) {
            int sumaSucursal = 0;
            System.out.print("S" + (i+1) + ": ");
            for (int j = 0; j < 3; j++) {
                ventas[i][j] = r.nextInt(4001) + 1000;
                sumaSucursal += ventas[i][j];
                System.out.print(ventas[i][j] + " ");
            }
            System.out.println("| Total: " + sumaSucursal);
        }
    }
}