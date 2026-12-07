// Programa básico 2: operadores aritméticos, de comparación y lógicos
public class Operadores {

    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        // Aritméticos
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División entera: " + (a / b));
        System.out.println("Resto: " + (a % b));

        // Si queremos decimales, uno de los dos tiene que ser double
        System.out.println("División con decimales: " + ((double) a / b));

        // Comparación
        System.out.println("a es mayor que b: " + (a > b));
        System.out.println("a es igual que b: " + (a == b));

        // Lógicos
        boolean mayor_de_edad = true;
        boolean tiene_carnet = false;
        System.out.println("Puede conducir: " + (mayor_de_edad && tiene_carnet));
        System.out.println("Cumple alguna: " + (mayor_de_edad || tiene_carnet));
        System.out.println("No tiene carnet: " + (!tiene_carnet));
    }
}
