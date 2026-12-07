import java.util.ArrayList;

// Programa básico 7: listas dinámicas con ArrayList
public class ListasArrayList {

    public static void main(String[] args) {
        ArrayList<String> tareas = new ArrayList<String>();

        // Añadir elementos
        tareas.add("Estudiar Java");
        tareas.add("Hacer el reto de Itinerarios");
        tareas.add("Subir el proyecto a GitHub");

        // Recorrer la lista
        System.out.println("Tareas pendientes: " + tareas.size());
        for (String tarea : tareas) {
            System.out.println("- " + tarea);
        }

        // Eliminar un elemento por posición
        tareas.remove(0);
        System.out.println("Tras eliminar la primera: " + tareas);

        // Comprobar si contiene un elemento
        if (tareas.contains("Subir el proyecto a GitHub")) {
            System.out.println("La tarea de GitHub sigue pendiente");
        }
    }
}
