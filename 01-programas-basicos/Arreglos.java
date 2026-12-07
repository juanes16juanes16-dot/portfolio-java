// Programa básico 5: arrays (arreglos) y matrices
public class Arreglos {

    // Calcula la media de un array de notas
    public static double calcular_media(double[] notas) {
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma = suma + notas[i];
        }
        return suma / notas.length;
    }

    // Busca la nota más alta
    public static double nota_mas_alta(double[] notas) {
        double maxima = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maxima) {
                maxima = notas[i];
            }
        }
        return maxima;
    }

    public static void main(String[] args) {
        double[] notas = {6.5, 8.0, 4.5, 9.0, 7.0};
        System.out.println("Media: " + calcular_media(notas));
        System.out.println("Nota más alta: " + nota_mas_alta(notas));

        // Matriz de 3 filas y 3 columnas
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int fila = 0; fila < 3; fila++) {
            for (int columna = 0; columna < 3; columna++) {
                System.out.print(matriz[fila][columna] + " ");
            }
            System.out.println();
        }
    }
}
