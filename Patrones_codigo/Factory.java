/**
 * Patrón Factory (Fábrica)
 * 
 * Propósito: Crear objetos sin especificar sus clases concretas.
 * Delega la creación de objetos a un método de fábrica.
 * 
 * Uso: Cuando la creación de objetos es compleja o varía según ciertos criterios.
 */

// Interfaz para los productos
interface Animal {
    void sonido();
}

// Implementaciones concretas
class Perro implements Animal {
    @Override
    public void sonido() {
        System.out.println("¡Guau!");
    }
}

class Gato implements Animal {
    @Override
    public void sonido() {
        System.out.println("¡Miau!");
    }
}

// Fábrica
class AnimalFactory {
    public static Animal crearAnimal(String tipo) {
        if (tipo.equalsIgnoreCase("perro")) {
            return new Perro();
        } else if (tipo.equalsIgnoreCase("gato")) {
            return new Gato();
        }
        return null;
    }
}

// Ejemplo de uso:
class Main2 {
    public static void main(String[] args) {
        Animal animal1 = AnimalFactory.crearAnimal("perro");
        Animal animal2 = AnimalFactory.crearAnimal("gato");
        
        animal1.sonido(); // ¡Guau!
        animal2.sonido(); // ¡Miau!
    }
}
