
public class EjemploProcesador2 {
    public static void main(String[] args) {
        Runnable tarea = () -> {
            for (int i = 0; i < 100000000; i++) { Math.sin(i); }
            System.out.println("Hilo finalizado.");
        };

        System.out.println("Lanzando dos hilos en paralelo...");
        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();
    }
}
