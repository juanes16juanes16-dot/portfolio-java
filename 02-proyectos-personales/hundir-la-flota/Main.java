import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// Hundir la flota: el jugador contra el ordenador, por consola
public class Main {

    // Constantes
    static final String FICHERO_PUNTUACIONES = "puntuaciones.txt";
    static final String LETRAS = "ABCDEFGHIJ";

    // Muestra los dos tableros uno al lado del otro
    public static void mostrar_tableros(Tablero mio, Tablero rival) {
        System.out.println();
        System.out.println("      TU FLOTA              FLOTA ENEMIGA");
        System.out.println("   1 2 3 4 5 6 7 8 9 10    1 2 3 4 5 6 7 8 9 10");
        for (int fila = 0; fila < Tablero.TAMANO; fila++) {
            String letra = LETRAS.substring(fila, fila + 1);
            System.out.println(letra + "  " + mio.fila_como_texto(fila, false) + "  " + letra + "  " + rival.fila_como_texto(fila, true));
        }
        System.out.println("Barcos a flote -> t\u00fa: " + mio.contar_barcos_a_flote() + ", enemigo: " + rival.contar_barcos_a_flote());
    }

    // Convierte un texto como "B5" en una posici\u00f3n. Devuelve null si no es v\u00e1lido
    public static int[] leer_coordenada(String texto) {
        int[] posicion = null;
        String limpio = texto.trim().toUpperCase();
        if (limpio.length() >= 2 && limpio.length() <= 3) {
            int fila = LETRAS.indexOf(limpio.charAt(0));
            try {
                int columna = Integer.parseInt(limpio.substring(1)) - 1;
                if (fila >= 0 && columna >= 0 && columna < Tablero.TAMANO) {
                    posicion = new int[2];
                    posicion[0] = fila;
                    posicion[1] = columna;
                }
            } catch (NumberFormatException e) {
                // Si no es un n\u00famero dejamos la posici\u00f3n en null
                posicion = null;
            }
        }
        return posicion;
    }

    // Turno del jugador: pide una coordenada hasta que sea v\u00e1lida y dispara
    public static void turno_jugador(Scanner teclado, Tablero rival) {
        boolean disparado = false;
        while (!disparado) {
            System.out.print("Tu disparo (por ejemplo B5): ");
            int[] posicion = leer_coordenada(teclado.nextLine());
            if (posicion == null) {
                System.out.println("Coordenada no v\u00e1lida. Usa una letra de A a J y un n\u00famero de 1 a 10.");
            } else {
                int resultado = rival.disparar(posicion[0], posicion[1]);
                if (resultado == Tablero.REPETIDO) {
                    System.out.println("Ya hab\u00edas disparado ah\u00ed, prueba otra casilla.");
                } else {
                    disparado = true;
                    if (resultado == Tablero.AGUA) {
                        System.out.println("Agua.");
                    } else if (resultado == Tablero.TOCADO) {
                        System.out.println("\u00a1Tocado!");
                    } else {
                        System.out.println("\u00a1Hundido! Has hundido el " + rival.nombre_barco_en(posicion[0], posicion[1]) + ".");
                    }
                }
            }
        }
    }

    // A\u00f1ade a la lista las casillas de alrededor que todav\u00eda no se han disparado
    public static void anadir_vecinas(ArrayList<int[]> objetivos, Tablero mio, int fila, int columna) {
        int[] cambio_fila = {-1, 1, 0, 0};
        int[] cambio_columna = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nueva_fila = fila + cambio_fila[i];
            int nueva_columna = columna + cambio_columna[i];
            boolean dentro = nueva_fila >= 0 && nueva_fila < Tablero.TAMANO && nueva_columna >= 0 && nueva_columna < Tablero.TAMANO;
            if (dentro && !mio.ya_disparada(nueva_fila, nueva_columna)) {
                int[] vecina = {nueva_fila, nueva_columna};
                objetivos.add(vecina);
            }
        }
    }

    // Turno del ordenador: si hab\u00eda tocado un barco prueba las casillas de alrededor,
    // y si no, dispara a una casilla al azar
    public static void turno_ordenador(Tablero mio, ArrayList<int[]> objetivos, Random aleatorio) {
        int fila = 0;
        int columna = 0;
        boolean elegida = false;

        while (!elegida && objetivos.size() > 0) {
            int[] objetivo = objetivos.remove(objetivos.size() - 1);
            if (!mio.ya_disparada(objetivo[0], objetivo[1])) {
                fila = objetivo[0];
                columna = objetivo[1];
                elegida = true;
            }
        }
        while (!elegida) {
            fila = aleatorio.nextInt(Tablero.TAMANO);
            columna = aleatorio.nextInt(Tablero.TAMANO);
            if (!mio.ya_disparada(fila, columna)) {
                elegida = true;
            }
        }

        String casilla = LETRAS.substring(fila, fila + 1) + (columna + 1);
        int resultado = mio.disparar(fila, columna);
        if (resultado == Tablero.AGUA) {
            System.out.println("El enemigo dispara a " + casilla + ": agua.");
        } else if (resultado == Tablero.TOCADO) {
            System.out.println("El enemigo dispara a " + casilla + ": \u00a1te ha tocado!");
            anadir_vecinas(objetivos, mio, fila, columna);
        } else {
            System.out.println("El enemigo dispara a " + casilla + ": \u00a1ha hundido tu " + mio.nombre_barco_en(fila, columna) + "!");
            // Al hundir el barco ya no hace falta seguir buscando alrededor
            objetivos.clear();
        }
    }

    // Ense\u00f1a las \u00faltimas partidas guardadas
    public static void mostrar_historial() {
        ArrayList<Puntuacion> partidas = Puntuacion.leer(FICHERO_PUNTUACIONES);
        System.out.println("Historial de partidas:");
        for (Puntuacion partida : partidas) {
            System.out.println("- " + partida);
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        System.out.println("HUNDIR LA FLOTA");
        System.out.print("Tu nombre: ");
        String nombre = teclado.nextLine();

        // Creamos los dos tableros y colocamos las flotas
        Tablero mio = new Tablero();
        Tablero rival = new Tablero();
        mio.colocar_flota(aleatorio);
        rival.colocar_flota(aleatorio);

        ArrayList<int[]> objetivos = new ArrayList<int[]>();
        int turnos = 0;

        // Bucle principal: se juega hasta que una flota se hunda del todo
        while (mio.quedan_barcos() && rival.quedan_barcos()) {
            turnos++;
            mostrar_tableros(mio, rival);
            turno_jugador(teclado, rival);
            if (rival.quedan_barcos()) {
                turno_ordenador(mio, objetivos, aleatorio);
            }
        }

        // Final de la partida
        mostrar_tableros(mio, rival);
        String resultado;
        if (rival.quedan_barcos()) {
            resultado = "Derrota";
            System.out.println("Has perdido, el enemigo ha hundido toda tu flota.");
        } else {
            resultado = "Victoria";
            System.out.println("\u00a1Has ganado en " + turnos + " turnos!");
        }
        Puntuacion.guardar(FICHERO_PUNTUACIONES, new Puntuacion(nombre, resultado, turnos));
        mostrar_historial();
        teclado.close();
    }
}
