/*
El patrón Adapter permite que clases con interfaces incompatibles trabajen juntas.

- EnchufeAmericano define la interfaz que el cliente espera usar.
- EnchufeEuropeo es una clase existente que no cumple esa interfaz y no se modifica.
- AdaptadorEuropeoAmericano implementa EnchufeAmericano y contiene un EnchufeEuropeo,
  delegando la llamada al método compatible.

Beneficios:
- Permite reutilizar código existente sin modificarlo.
- Reduce el acoplamiento entre el cliente y clases concretas.
- Facilita el mantenimiento y la extensibilidad del sistema.
*/



class EnchufeEuropeo {
    public void conectarEuropeo() {
        System.out.println("Conectado a enchufe europeo");
    }
}

interface EnchufeAmericano {
    void conectar();
}

class AdaptadorEuropeoAmericano implements EnchufeAmericano {
    private EnchufeEuropeo enchufeEuropeo;

    public AdaptadorEuropeoAmericano(EnchufeEuropeo enchufeEuropeo) {
        this.enchufeEuropeo = enchufeEuropeo;
    }

    @Override
    public void conectar() {
        enchufeEuropeo.conectarEuropeo();
    }
}

public class Main {
    public static void main(String[] args) {
        EnchufeEuropeo europeo = new EnchufeEuropeo();
        EnchufeAmericano adaptador = new AdaptadorEuropeoAmericano(europeo);

        adaptador.conectar();
    }
}
