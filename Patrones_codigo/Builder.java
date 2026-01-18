/**
 * Patrón Builder (Constructor)
 * 
 * Propósito: Construir objetos complejos paso a paso,
 *  permitiendo diferentes
 * configuraciones sin usar múltiples constructores.
 * 
 * Uso: Cuando un objeto tiene muchos parámetros opcionales
 *  o construcción compleja.
 */

class Casa {
    private String material;
    private int habitaciones;
    private int pisos;
    private boolean piscina;
    private boolean garage;
    
    // Constructor privado
    private Casa(Builder builder) {
        this.material = builder.material;
        this.habitaciones = builder.habitaciones;
        this.pisos = builder.pisos;
        this.piscina = builder.piscina;
        this.garage = builder.garage;
    }
    
    @Override
    public String toString() {
        return "Casa{" +
                "material='" + material + '\'' +
                ", habitaciones=" + habitaciones +
                ", pisos=" + pisos +
                ", piscina=" + piscina +
                ", garage=" + garage +
                '}';
    }
    
    // Clase Builder
    public static class Builder {
        private String material = "ladrillo";
        private int habitaciones = 3;
        private int pisos = 1;
        private boolean piscina = false;
        private boolean garage = false;
        
        public Builder conMaterial(String material) {
            this.material = material;
            return this;
        }
        
        public Builder conHabitaciones(int habitaciones) {
            this.habitaciones = habitaciones;
            return this;
        }
        
        public Builder conPisos(int pisos) {
            this.pisos = pisos;
            return this;
        }
        
        public Builder conPiscina(boolean piscina) {
            this.piscina = piscina;
            return this;
        }
        
        public Builder conGarage(boolean garage) {
            this.garage = garage;
            return this;
        }
        
        public Casa construir() {
            return new Casa(this);
        }
    }
}

// Ejemplo de uso:
class Main3 {
    public static void main(String[] args) {
        Casa casa1 = new Casa.Builder()
                .conMaterial("hormigón")
                .conHabitaciones(5)
                .conPisos(2)
                .conPiscina(true)
                .conGarage(true)
                .construir();
        
        Casa casa2 = new Casa.Builder()
                .conHabitaciones(4)
                .construir();
        
        System.out.println(casa1);
        System.out.println(casa2);
    }
}
