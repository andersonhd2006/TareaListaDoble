import java.util.Random;
public class EjercicioMatrices4 {
    public static void main(String[] args) {
        Random r = new Random();
        int[][] m = new int[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i == j) m[i][j] = r.nextInt(9) + 1;
                else m[i][j] = 0;
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}