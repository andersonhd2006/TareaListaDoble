
import java.util.Random;
public class EjercicioVectores3 {
    public static void main(String[] args) {
        Random r = new Random();
        int[] consumo = new int[7];
        int total = 0, menor = 16, diaMenor = 0;
        String[] dias = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"};
        for (int i = 0; i < 7; i++) {
            consumo[i] = r.nextInt(11) + 5; // 5 a 15
            total += consumo[i];
            if (consumo[i] < menor) { menor = consumo[i]; diaMenor = i; }
            System.out.println(dias[i] + ": " + consumo[i] + " kWh");
        }
        System.out.println("Total semana: " + total + " | Día menos consumo: " + dias[diaMenor]);
    }
}