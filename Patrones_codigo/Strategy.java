/**
 * Patrón Strategy (Estrategia)
 * 
 * Propósito: Definir una familia de algoritmos, encapsular cada uno,
 * e intercambiarlos dinámicamente.
 * 
 * Uso: Cuando hay múltiples formas de ejecutar una tarea y el cliente elige en tiempo de ejecución.
 */

// Interfaz Strategy
interface EstrategiaOrdenamiento {
    void ordenar(int[] array);
}

// Estrategias concretas
class OrdenamientoBurbuja implements EstrategiaOrdenamiento {
    @Override
    public void ordenar(int[] array) {
        System.out.println("Ordenando con Burbuja...");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}

class OrdenamientoRapido implements EstrategiaOrdenamiento {
    @Override
    public void ordenar(int[] array) {
        System.out.println("Ordenando con QuickSort...");
        // Implementación simplificada
    }
}

// Contexto
class Ordenador {
    private EstrategiaOrdenamiento estrategia;
    
    public void setEstrategia(EstrategiaOrdenamiento estrategia) {
        this.estrategia = estrategia;
    }
    
    public void ejecutarOrdenamiento(int[] array) {
        if (estrategia != null) {
            estrategia.ordenar(array);
        }
    }
}

// Ejemplo de uso:
class Main7 {
    public static void main(String[] args) {
        int[] array = {5, 2, 8, 1, 9};
        Ordenador ordenador = new Ordenador();
        
        ordenador.setEstrategia(new OrdenamientoBurbuja());
        ordenador.ejecutarOrdenamiento(array);
        
        ordenador.setEstrategia(new OrdenamientoRapido());
        ordenador.ejecutarOrdenamiento(array);
    }
}
