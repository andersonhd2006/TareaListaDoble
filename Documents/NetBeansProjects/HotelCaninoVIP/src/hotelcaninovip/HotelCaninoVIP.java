
package hotelcaninovip;
import java.util.Scanner;
public class HotelCaninoVIP {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        // Declaración de la matriz: 3 pisos (filas) y 4 habitaciones (columnas)
        int[][] habitaciones = new int[3][4];
        int opcion;

        // Inicialización de la matriz con ceros
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                habitaciones[i][j] = 0;
            }
        }
        
        do {
            System.out.println("\n--- SISTEMA HOTEL CANINO VIP ---");
            System.out.println("1. Registrar un huésped");
            System.out.println("2. Mostrar disponibilidad");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el número de piso (0-2): ");
                    int piso = leer.nextInt();
                    System.out.print("Ingrese el número de habitación (0-3): ");
                    int hab = leer.nextInt();

                    if (habitaciones[piso][hab] == 1) {
                        System.out.println("Habitación no disponible.");
                    } else {
                        habitaciones[piso][hab] = 1;
                        System.out.println("Registro exitoso.");
                    }
                    break;

                case 2:
                    System.out.println("\n--- ESTADO DE HABITACIONES ---");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Piso " + i + ": ");
                        for (int j = 0; j < 4; j++) {
                            System.out.print("[" + habitaciones[i][j] + "] ");
                        }
                        System.out.println(); // Salto de línea por piso
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                    
                case 4:
                    boolean encontrado = false;
                    
                    // Recorremos la matriz buscando el primer 0
                    for (int i = 0; i < 3 && !encontrado; i++) {
                        for (int j = 0; j < 4 && !encontrado; j++) {
                            if (habitaciones[i][j] == 0) {
                                System.out.println("La primera habitación libre está en el piso " + i + ", habitación " + j);
                                encontrado = true; // Esto detiene los bucles por la condición !encontrado
                            }
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Lo sentimos, el hotel está lleno.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);
    }
}

        
   

