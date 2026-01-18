/**
 * Patrón Singleton
 * 
 * Propósito: Asegurar que una clase tenga una única instancia y proporcionar 
 * un punto de acceso global a ella.
 * 
 * Uso: Cuando necesitas que exista solo una instancia de una clase (ej: conexión a BD, logger, configuración).
 */

public class Singleton {
    
    // Instancia única de la clase
    private static Singleton instancia;
    
    // Constructor privado para evitar instanciación externa
    private Singleton() {
        System.out.println("Singleton creado");
    }
    
    // Método para obtener la instancia única
    public static Singleton getInstancia() {
        if (instancia == null) {
            instancia = new Singleton();
        }
        return instancia;
    }
    
    public void mostrarMensaje() {
        System.out.println("Soy la única instancia de Singleton");
    }
}

// Ejemplo de uso:
class Main1 {
    public static void main(String[] args) {
        Singleton singleton1 = Singleton.getInstancia();
        Singleton singleton2 = Singleton.getInstancia();
        
        singleton1.mostrarMensaje();
        
        // singleton1 y singleton2 apuntan al mismo objeto
        System.out.println("¿Son la misma instancia? " + (singleton1 == singleton2)); // true
    }
}
