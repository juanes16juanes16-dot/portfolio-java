// Representa un barco de la flota
public class Barco {

    // Atributos
    private String nombre;
    private int tamano;
    private int impactos;

    // Constructor
    public Barco(String nombre, int tamano, int impactos) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.impactos = impactos;
    }

    // Getters
    public String get_nombre() {
        return nombre;
    }

    public int get_tamano() {
        return tamano;
    }

    public int get_impactos() {
        return impactos;
    }

    // Setters
    public void set_impactos(int impactos) {
        this.impactos = impactos;
    }

    // Suma un impacto al barco
    public void registrar_impacto() {
        impactos++;
    }

    // Un barco está hundido cuando tiene tantos impactos como casillas
    public boolean esta_hundido() {
        return impactos >= tamano;
    }

    @Override
    public String toString() {
        return nombre + " (" + tamano + " casillas, " + impactos + " impactos)";
    }
}
