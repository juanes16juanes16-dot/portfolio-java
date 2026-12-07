// Programa básico 6: trabajar con cadenas de texto (String)
public class Cadenas {

    // Comprueba si una palabra es un palíndromo (se lee igual al revés)
    public static boolean es_palindromo(String palabra) {
        String limpia = palabra.toLowerCase();
        int inicio = 0;
        int fin = limpia.length() - 1;
        boolean resultado = true;
        while (inicio < fin) {
            if (limpia.charAt(inicio) != limpia.charAt(fin)) {
                resultado = false;
            }
            inicio++;
            fin--;
        }
        return resultado;
    }

    // Cuenta las vocales de una frase
    public static int contar_vocales(String frase) {
        int vocales = 0;
        String texto = frase.toLowerCase();
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                vocales++;
            }
        }
        return vocales;
    }

    public static void main(String[] args) {
        String frase = "Programar en Java";
        System.out.println("Frase: " + frase);
        System.out.println("Mayúsculas: " + frase.toUpperCase());
        System.out.println("Longitud: " + frase.length());
        System.out.println("Vocales: " + contar_vocales(frase));
        System.out.println("\u00bf'reconocer' es pal\u00edndromo? " + es_palindromo("reconocer"));
        System.out.println("\u00bf'java' es pal\u00edndromo? " + es_palindromo("java"));

        // Separar una frase en palabras
        String[] palabras = frase.split(" ");
        for (String palabra : palabras) {
            System.out.println("Palabra: " + palabra);
        }
    }
}
