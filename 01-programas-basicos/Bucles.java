// Programa básico 4: bucles for, while y do-while
public class Bucles {

    // Tabla de multiplicar con un for
    public static void tabla_multiplicar(int numero) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }

    // Suma de los números del 1 al 100 con un while
    public static int sumar_hasta_cien() {
        int suma = 0;
        int contador = 1;
        while (contador <= 100) {
            suma = suma + contador;
            contador++;
        }
        return suma;
    }

    // Cuenta atrás con do-while (siempre se ejecuta al menos una vez)
    public static void cuenta_atras(int inicio) {
        int actual = inicio;
        do {
            System.out.println(actual);
            actual--;
        } while (actual > 0);
        System.out.println("¡Despegue!");
    }

    public static void main(String[] args) {
        tabla_multiplicar(7);
        System.out.println("Suma del 1 al 100: " + sumar_hasta_cien());
        cuenta_atras(5);
    }
}
