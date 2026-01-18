/**
 * Patrón Observer (Observador)
 * 
 * Propósito: Definir una dependencia uno-a-muchos entre objetos de modo que
 * cuando uno cambia de estado, todos sus dependientes son notificados automáticamente.
 * 
 * Uso: Cuando un cambio en un objeto debe reflejarse en otros (sistemas de eventos).
 */

import java.util.ArrayList;
import java.util.List;

// Interfaz Observador
interface Observador {
    void actualizar(String mensaje);
}

// Sujeto observable
class CanalNoticias {
    private List<Observador> observadores = new ArrayList<>();
    private String ultimaNoticia;
    
    public void suscribir(Observador observador) {
        observadores.add(observador);
    }
    
    public void desuscribir(Observador observador) {
        observadores.remove(observador);
    }
    
    public void publicarNoticia(String noticia) {
        this.ultimaNoticia = noticia;
        notificarObservadores();
    }
    
    private void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizar(ultimaNoticia);
        }
    }
}

// Observadores concretos
class Suscriptor implements Observador {
    private String nombre;
    
    public Suscriptor(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public void actualizar(String mensaje) {
        System.out.println(nombre + " recibió noticia: " + mensaje);
    }
}

// Ejemplo de uso:
class Main6 {
    public static void main(String[] args) {
        CanalNoticias canal = new CanalNoticias();
        
        Suscriptor suscriptor1 = new Suscriptor("Juan");
        Suscriptor suscriptor2 = new Suscriptor("María");
        
        canal.suscribir(suscriptor1);
        canal.suscribir(suscriptor2);
        
        canal.publicarNoticia("¡Últimas noticias!");
        
        canal.desuscribir(suscriptor1);
        canal.publicarNoticia("Segunda noticia");
    }
}
