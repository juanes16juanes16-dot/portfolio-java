// Clase padre para el ejemplo de herencia
public class Animal {

    // Atributos
    private String nombre;
    private int edad;

    // Constructor
    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters
    public String get_nombre() {
        return nombre;
    }

    public int get_edad() {
        return edad;
    }

    // Setters
    public void set_nombre(String nombre) {
        this.nombre = nombre;
    }

    public void set_edad(int edad) {
        this.edad = edad;
    }

    // Método que las clases hijas sobrescriben
    public String hacer_sonido() {
        return "...";
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}
