/**
 * Patrón Iterator (Iterador)
 * 
 * Propósito: Proporcionar una forma de acceder secuencialmente 
 * a los elementos
 * de una colección sin exponer su estructura subyacente.
 * 
 * Uso: Cuando necesitas recorrer elementos de una colección 
 * de diferentes maneras
 * o permitir múltiples iteraciones simultáneas.
 */

import java.util.ArrayList;
import java.util.List;

// Interfaz Iterator
interface Iterador<T> {
    boolean tieneSiguiente();
    T obtenerSiguiente();
}

// Interfaz Iterable
interface Coleccion<T> {
    Iterador<T> obtenerIterador();
}

// Colección concreta
class ListaLibros implements Coleccion<String> {
    private List<String> libros;
    
    public ListaLibros() {
        this.libros = new ArrayList<>();
    }
    
    public void agregarLibro(String libro) {
        libros.add(libro);
    }
    
    @Override
    public Iterador<String> obtenerIterador() {
        return new IteradorLibros();
    }
    
    // Iterador interno
    private class IteradorLibros implements Iterador<String> {
        private int indice = 0;
        
        @Override
        public boolean tieneSiguiente() {
            return indice < libros.size();
        }
        
        @Override
        public String obtenerSiguiente() {
            if (tieneSiguiente()) {
                return libros.get(indice++);
            }
            return null;
        }
    }
}

// Ejemplo de uso:
class Main10 {
    public static void main(String[] args) {
        ListaLibros lista = new ListaLibros();
        lista.agregarLibro("El Quijote");
        lista.agregarLibro("1984");
        lista.agregarLibro("Cien años de soledad");
        
        Iterador<String> iterador = lista.obtenerIterador();
        
        System.out.println("Libros:");
        while (iterador.tieneSiguiente()) {
            System.out.println("- " + iterador.obtenerSiguiente());
        }
    }
}
