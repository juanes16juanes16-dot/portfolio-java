// Programa básico 1: variables y tipos de datos
public class Variables {

    public static void main(String[] args) {
        // Tipos de datos primitivos
        int edad = 25;
        double nota_media = 7.5;
        boolean es_estudiante = true;
        char letra = 'J';

        // String no es primitivo, pero se usa en todos los programas
        String nombre = "Juan";

        // Constante: su valor no cambia
        final int MAX_ALUMNOS = 30;

        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nota media: " + nota_media);
        System.out.println("Es estudiante: " + es_estudiante);
        System.out.println("Inicial: " + letra);
        System.out.println("Máximo de alumnos: " + MAX_ALUMNOS);

        // Conversión de tipos (casting)
        int nota_entera = (int) nota_media;
        System.out.println("Nota sin decimales: " + nota_entera);
    }
}
