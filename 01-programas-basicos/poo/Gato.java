// Clase hija: Gato hereda de Animal
public class Gato extends Animal {

    // Constructor
    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    // Sobrescribimos el método del padre
    @Override
    public String hacer_sonido() {
        return "Miau";
    }

    @Override
    public String toString() {
        return super.toString() + ", gato";
    }
}
