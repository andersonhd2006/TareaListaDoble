
import java.util.Random;
public class EjercicioMatrices1 {
    public static void main(String[] args) {
        Random r = new Random();
        int[][] stock = new int[3][4];
        int max = -1, estanteMax = 0;
        for (int i = 0; i < 3; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 4; j++) {
                stock[i][j] = r.nextInt(51);
                sumaFila += stock[i][j];
                System.out.print("[" + stock[i][j] + "] ");
            }
            if (sumaFila > max) { max = sumaFila; estanteMax = i; }
            System.out.println("-> Total: " + sumaFila);
        }
        System.out.println("El estante " + estanteMax + " tiene más stock (" + max + ")");
    }
}