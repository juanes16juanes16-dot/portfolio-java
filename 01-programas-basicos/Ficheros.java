import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Programa básico 9: leer y escribir ficheros de texto
public class Ficheros {

    // Escribe unas líneas en un fichero
    public static void escribir_fichero(String nombre_fichero) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(nombre_fichero));
            bw.write("Marta,8.5");
            bw.newLine();
            bw.write("Pablo,6.0");
            bw.newLine();
            bw.write("Lucía,9.2");
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Error escribiendo el fichero: " + e.getMessage());
        }
    }

    // Lee el fichero línea a línea y calcula la media
    public static void leer_fichero(String nombre_fichero) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(nombre_fichero));
            double suma = 0;
            int contador = 0;
            String linea = br.readLine();
            while (linea != null) {
                String[] partes = linea.split(",");
                String nombre = partes[0];
                double nota = Double.parseDouble(partes[1]);
                System.out.println(nombre + " ha sacado " + nota);
                suma = suma + nota;
                contador++;
                linea = br.readLine();
            }
            br.close();
            System.out.println("Media: " + (suma / contador));
        } catch (IOException e) {
            System.out.println("Error leyendo el fichero: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        escribir_fichero("notas.txt");
        leer_fichero("notas.txt");
    }
}
