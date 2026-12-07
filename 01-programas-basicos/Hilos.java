// Programa básico 10: hilos (threads)
// Dos hilos se ejecutan a la vez y cada uno cuenta hasta 5
public class Hilos extends Thread {

    // Atributos
    private String nombre_hilo;
    private int milisegundos;

    // Constructor
    public Hilos(String nombre_hilo, int milisegundos) {
        this.nombre_hilo = nombre_hilo;
        this.milisegundos = milisegundos;
    }

    // Código que ejecuta el hilo cuando hacemos start()
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre_hilo + " cuenta: " + i);
            try {
                Thread.sleep(milisegundos);
            } catch (InterruptedException e) {
                System.out.println("Hilo interrumpido: " + e.getMessage());
            }
        }
        System.out.println(nombre_hilo + " ha terminado");
    }

    public static void main(String[] args) {
        Hilos rapido = new Hilos("Hilo rápido", 200);
        Hilos lento = new Hilos("Hilo lento", 500);
        rapido.start();
        lento.start();
    }
}
