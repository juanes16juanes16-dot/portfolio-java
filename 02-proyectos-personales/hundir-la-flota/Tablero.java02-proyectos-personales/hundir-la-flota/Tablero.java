import java.util.ArrayList;
import java.util.Random;

// Tablero de 10x10 con los barcos de un jugador
public class Tablero {

    // Constantes
    public static final int TAMANO = 10;
    public static final int AGUA = 0;
    public static final int TOCADO = 1;
    public static final int HUNDIDO = 2;
    public static final int REPETIDO = 3;

    // Atributos
    // celdas: '~' agua, 'B' barco, 'X' tocado, 'O' disparo fallado
    private char[][] celdas;
    // indice_barco: guarda qu\u00e9 barco hay en cada casilla (-1 si no hay ninguno)
    private int[][] indice_barco;
    private ArrayList<Barco> barcos;

    // Constructor: crea el tablero vac\u00edo
    public Tablero() {
        celdas = new char[TAMANO][TAMANO];
        indice_barco = new int[TAMANO][TAMANO];
        barcos = new ArrayList<Barco>();
        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                celdas[fila][columna] = '~';
                indice_barco[fila][columna] = -1;
            }
        }
    }

    // Getter
    public ArrayList<Barco> get_barcos() {
        return barcos;
    }

    // Comprueba si un barco cabe en esa posici\u00f3n sin salirse ni chocar con otro
    private boolean puede_colocar(int fila, int columna, int tamano, boolean horizontal) {
        boolean cabe = true;
        for (int i = 0; i < tamano; i++) {
            int f = fila;
            int c = columna;
            if (horizontal) {
                c = columna + i;
            } else {
                f = fila + i;
            }
            if (f >= TAMANO || c >= TAMANO) {
                cabe = false;
            } else if (celdas[f][c] != '~') {
                cabe = false;
            }
        }
        return cabe;
    }

    // Coloca un barco en una posici\u00f3n aleatoria que sea v\u00e1lida
    private void colocar_barco(String nombre, int tamano, Random aleatorio) {
        Barco barco = new Barco(nombre, tamano, 0);
        barcos.add(barco);
        int numero_barco = barcos.size() - 1;

        boolean colocado = false;
        while (!colocado) {
            int fila = aleatorio.nextInt(TAMANO);
            int columna = aleatorio.nextInt(TAMANO);
            boolean horizontal = aleatorio.nextBoolean();
            if (puede_colocar(fila, columna, tamano, horizontal)) {
                for (int i = 0; i < tamano; i++) {
                    int f = fila;
                    int c = columna;
                    if (horizontal) {
                        c = columna + i;
                    } else {
                        f = fila + i;
                    }
                    celdas[f][c] = 'B';
                    indice_barco[f][c] = numero_barco;
                }
                colocado = true;
            }
        }
    }

    // Coloca toda la flota
    public void colocar_flota(Random aleatorio) {
        colocar_barco("Portaaviones", 5, aleatorio);
        colocar_barco("Acorazado", 4, aleatorio);
        colocar_barco("Crucero", 3, aleatorio);
        colocar_barco("Submarino", 3, aleatorio);
        colocar_barco("Destructor", 2, aleatorio);
    }

    // Dispara a una casilla y devuelve AGUA, TOCADO, HUNDIDO o REPETIDO
    public int disparar(int fila, int columna) {
        int resultado;
        if (celdas[fila][columna] == 'X' || celdas[fila][columna] == 'O') {
            resultado = REPETIDO;
        } else if (celdas[fila][columna] == '~') {
            celdas[fila][columna] = 'O';
            resultado = AGUA;
        } else {
            celdas[fila][columna] = 'X';
            Barco barco = barcos.get(indice_barco[fila][columna]);
            barco.registrar_impacto();
            if (barco.esta_hundido()) {
                resultado = HUNDIDO;
            } else {
                resultado = TOCADO;
            }
        }
        return resultado;
    }

    // Devuelve el nombre del barco que hay en una casilla
    public String nombre_barco_en(int fila, int columna) {
        return barcos.get(indice_barco[fila][columna]).get_nombre();
    }

    // Devuelve true si ya se ha disparado a esa casilla
    public boolean ya_disparada(int fila, int columna) {
        return celdas[fila][columna] == 'X' || celdas[fila][columna] == 'O';
    }

    // Devuelve true si todav\u00eda queda alg\u00fan barco sin hundir
    public boolean quedan_barcos() {
        boolean quedan = false;
        for (Barco barco : barcos) {
            if (!barco.esta_hundido()) {
                quedan = true;
            }
        }
        return quedan;
    }

    // Cuenta los barcos que quedan a flote
    public int contar_barcos_a_flote() {
        int cuenta = 0;
        for (Barco barco : barcos) {
            if (!barco.esta_hundido()) {
                cuenta++;
            }
        }
        return cuenta;
    }

    // Devuelve una fila del tablero como texto. Si ocultar es true no se ven los barcos
    public String fila_como_texto(int fila, boolean ocultar) {
        String texto = "";
        for (int columna = 0; columna < TAMANO; columna++) {
            char simbolo = celdas[fila][columna];
            if (ocultar && simbolo == 'B') {
                simbolo = '~';
            }
            texto = texto + simbolo + " ";
        }
        return texto;
    }
}
import java.util.ArrayList;
import java.util.Random;

// Tablero de 10x10 con los barcos de un jugador
public class Tablero {

    // Constantes
    public static final int TAMANO = 10;
    public static final int AGUA = 0;
    public static final int TOCADO = 1;
    public static final int HUNDIDO = 2;
    public static final int REPETIDO = 3;

    // Atributos
    // celdas: '~' agua, 'B' barco, 'X' tocado, 'O' disparo fallado
    private char[][] celdas;
    // indice_barco: guarda qué barco hay en cada casilla (-1 si no hay ninguno)
    private int[][] indice_barco;
    private ArrayList<Barco> barcos;

    // Constructor: crea el tablero vacío
    public Tablero() {
        celdas = new char[TAMANO][TAMANO];
        indice_barco = new int[TAMANO][TAMANO];
        barcos = new ArrayList<Barco>();
        for (int fila = 0; fila < TAMANO; fila++) {
            for (int columna = 0; columna < TAMANO; columna++) {
                celdas[fila][columna] = '~';
                indice_barco[fila][columna] = -1;
            }
        }
    }

    // Getter
    public ArrayList<Barco> get_barcos() {
        return barcos;
    }

    // Comprueba si un barco cabe en esa posición sin salirse ni chocar con otro
    private boolean puede_colocar(int fila, int columna, int tamano, boolean horizontal) {
        boolean cabe = true;
        for (int i = 0; i < tamano; i++) {
            int f = fila;
            int c = columna;
            if (horizontal) {
                c = columna + i;
            } else {
                f = fila + i;
            }
            if (f >= TAMANO || c >= TAMANO) {
                cabe = false;
            } else if (celdas[f][c] != '~') {
                cabe = false;
            }
        }
        return cabe;
    }

    // Coloca un barco en una posición aleatoria que sea válida
    private void colocar_barco(String nombre, int tamano, Random aleatorio) {
        Barco barco = new Barco(nombre, tamano, 0);
        barcos.add(barco);
        int numero_barco = barcos.size() - 1;

        boolean colocado = false;
        while (!colocado) {
            int fila = aleatorio.nextInt(TAMANO);
            int columna = aleatorio.nextInt(TAMANO);
            boolean horizontal = aleatorio.nextBoolean();
            if (puede_colocar(fila, columna, tamano, horizontal)) {
                for (int i = 0; i < tamano; i++) {
                    int f = fila;
                    int c = columna;
                    if (horizontal) {
                        c = columna + i;
                    } else {
                        f = fila + i;
                    }
                    celdas[f][c] = 'B';
                    indice_barco[f][c] = numero_barco;
                }
                colocado = true;
            }
        }
    }

    // Coloca toda la flota
    public void colocar_flota(Random aleatorio) {
        colocar_barco("Portaaviones", 5, aleatorio);
        colocar_barco("Acorazado", 4, aleatorio);
        colocar_barco("Crucero", 3, aleatorio);
        colocar_barco("Submarino", 3, aleatorio);
        colocar_barco("Destructor", 2, aleatorio);
    }

    // Dispara a una casilla y devuelve AGUA, TOCADO, HUNDIDO o REPETIDO
    public int disparar(int fila, int columna) {
        int resultado;
        if (celdas[fila][columna] == 'X' || celdas[fila][columna] == 'O') {
            resultado = REPETIDO;
        } else if (celdas[fila][columna] == '~') {
            celdas[fila][columna] = 'O';
            resultado = AGUA;
        } else {
            celdas[fila][columna] = 'X';
            Barco barco = barcos.get(indice_barco[fila][columna]);
            barco.registrar_impacto();
            if (barco.esta_hundido()) {
                resultado = HUNDIDO;
            } else {
                resultado = TOCADO;
            }
        }
        return resultado;
    }

    // Devuelve el nombre del barco que hay en una casilla
    public String nombre_barco_en(int fila, int columna) {
        return barcos.get(indice_barco[fila][columna]).get_nombre();
    }

    // Devuelve true si ya se ha disparado a esa casilla
    public boolean ya_disparada(int fila, int columna) {
        return celdas[fila][columna] == 'X' || celdas[fila][columna] == 'O';
    }

    // Devuelve true si todavía queda algún barco sin hundir
    public boolean quedan_barcos() {
        boolean quedan = false;
        for (Barco barco : barcos) {
            if (!barco.esta_hundido()) {
                quedan = true;
            }
        }
        return quedan;
    }

    // Cuenta los barcos que quedan a flote
    public int contar_barcos_a_flote() {
        int cuenta = 0;
        for (Barco barco : barcos) {
            if (!barco.esta_hundido()) {
                cuenta++;
            }
        }
        return cuenta;
    }

    // Devuelve una fila del tablero como texto. Si ocultar es true no se ven los barcos
    public String fila_como_texto(int fila, boolean ocultar) {
        String texto = "";
        for (int columna = 0; columna < TAMANO; columna++) {
            char simbolo = celdas[fila][columna];
            if (ocultar && simbolo == 'B') {
                simbolo = '~';
            }
            texto = texto + simbolo + " ";
        }
        return texto;
    }
}
