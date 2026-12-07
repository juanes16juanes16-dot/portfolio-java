// Clase hija: Perro hereda de Animal
public class Perro extends Animal {

    // Atributo propio
    private String raza;

    // Constructor: llama al del padre con super
    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;
    }

    // Getter
    public String get_raza() {
        return raza;
    }

    // Sobrescribimos el método del padre
    @Override
    public String hacer_sonido() {
        return "Guau";
    }

    @Override
    public String toString() {
        return super.toString() + ", perro de raza " + raza;
    }
}
