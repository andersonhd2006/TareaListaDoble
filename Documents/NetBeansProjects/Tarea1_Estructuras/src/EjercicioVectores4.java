
import java.util.Random;
import java.util.Scanner;
public class EjercicioVectores4 {
    public static void main(String[] args) {
        Random r = new Random(); Scanner sc = new Scanner(System.in);
        double[] precios = new double[10];
        for (int i = 0; i < 10; i++) precios[i] = 1.5 + (50 - 1.5) * r.nextDouble();
        System.out.print("Ingrese precio límite para filtrar: ");
        double limite = sc.nextDouble();
        int cont = 0;
        for (double p : precios) if (p < limite) cont++;
        System.out.println("Cantidad de productos menores a " + limite + ": " + cont);
    }
}