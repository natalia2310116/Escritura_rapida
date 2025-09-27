package org.example.escritura_rapida;

public class Jugador {

    private int nivel = 1;

    public int getNivel() {
        return nivel;
    }

    public void incrementarNivel() {
        nivel++;
    }

    public void reiniciarNivel() {
        nivel = 1;
    }

    // Tiempo dinámico según nivel
    public int calcularTiempoPorNivel() {
        int reducciones = (nivel - 1) / 5;  // cada 5 niveles
        int tiempo = 20 - (reducciones * 2);
        return Math.max(tiempo, 2); // nunca menor a 2s
    }
}
