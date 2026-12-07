import java.util.ArrayList;

// Programa básico 12: programación orientada a objetos (clases, herencia y polimorfismo)
public class Main {

    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<Animal>();
        animales.add(new Perro("Toby", 4, "labrador"));
        animales.add(new Gato("Misi", 2));
        animales.add(new Animal("Animal sin especie", 1));

        // Cada objeto usa su propia versión de hacer_sonido()
        for (Animal a : animales) {
            System.out.println(a + " dice: " + a.hacer_sonido());
        }
    }
}
