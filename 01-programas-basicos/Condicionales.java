// Programa básico 3: sentencias de control if/else y switch
public class Condicionales {

    // Devuelve la calificación según la nota
    public static String calificacion(double nota) {
        String resultado;
        if (nota < 5) {
            resultado = "Suspenso";
        } else if (nota < 7) {
            resultado = "Aprobado";
        } else if (nota < 9) {
            resultado = "Notable";
        } else {
            resultado = "Sobresaliente";
        }
        return resultado;
    }

    // Devuelve el nombre del día con un switch
    public static String nombre_dia(int dia) {
        String nombre;
        switch (dia) {
            case 1:
                nombre = "Lunes";
                break;
            case 2:
                nombre = "Martes";
                break;
            case 3:
                nombre = "Miércoles";
                break;
            case 4:
                nombre = "Jueves";
                break;
            case 5:
                nombre = "Viernes";
                break;
            case 6:
                nombre = "Sábado";
                break;
            case 7:
                nombre = "Domingo";
                break;
            default:
                nombre = "Día no válido";
        }
        return nombre;
    }

    public static void main(String[] args) {
        System.out.println("Nota 4.5: " + calificacion(4.5));
        System.out.println("Nota 6.0: " + calificacion(6.0));
        System.out.println("Nota 9.5: " + calificacion(9.5));
        System.out.println("Día 3: " + nombre_dia(3));
        System.out.println("Día 9: " + nombre_dia(9));
    }
}
