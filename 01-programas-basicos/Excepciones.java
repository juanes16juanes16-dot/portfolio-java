// Programa básico 8: gestión de errores con try/catch
public class Excepciones {

    // Convierte un texto a número y controla el error si no es un número
    public static int convertir_a_numero(String texto) {
        int numero = 0;
        try {
            numero = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + texto + "' no es un número. " + e.getMessage());
        }
        return numero;
    }

    // Divide dos números y controla la división entre cero
    public static void dividir(int a, int b) {
        try {
            System.out.println(a + " / " + b + " = " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre cero. " + e.getMessage());
        } finally {
            System.out.println("Fin de la división");
        }
    }

    public static void main(String[] args) {
        System.out.println(convertir_a_numero("42"));
        System.out.println(convertir_a_numero("hola"));
        dividir(10, 2);
        dividir(10, 0);
    }
}
