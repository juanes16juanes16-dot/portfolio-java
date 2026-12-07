import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// Guarda y lee las partidas en un fichero de texto
public class Puntuacion {

    // Atributos
    private String nombre;
    private String resultado;
    private int turnos;

    // Constructor
    public Puntuacion(String nombre, String resultado, int turnos) {
        this.nombre = nombre;
        this.resultado = resultado;
        this.turnos = turnos;
    }

    // Getters
    public String get_nombre() {
        return nombre;
    }

    public String get_resultado() {
        return resultado;
    }

    public int get_turnos() {
        return turnos;
    }

    @Override
    public String toString() {
        return nombre + " - " + resultado + " en " + turnos + " turnos";
    }

    // A\u00f1ade una partida al final del fichero
    public static void guardar(String nombre_fichero, Puntuacion puntuacion) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombre_fichero, true));
            bw.write(puntuacion.get_nombre() + "," + puntuacion.get_resultado() + "," + puntuacion.get_turnos());
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Error guardando la puntuaci\u00f3n: " + e.getMessage());
        }
    }

    // Lee todas las partidas guardadas
    public static ArrayList<Puntuacion> leer(String nombre_fichero) {
        ArrayList<Puntuacion> lista = new ArrayList<Puntuacion>();
        try {
            BufferedReader br = new BufferedReader(new FileReader(nombre_fichero));
            String linea = br.readLine();
            while (linea != null) {
                String[] partes = linea.split(",");
                lista.add(new Puntuacion(partes[0], partes[1], Integer.parseInt(partes[2])));
                linea = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            // Si el fichero no existe todav\u00eda, devolvemos la lista vac\u00eda
            System.out.println("Todav\u00eda no hay partidas guardadas.");
        }
        return lista;
    }
}
