package org.example.escritura_rapida;

import java.util.List;
import java.util.Random;

public class Juego {

    private final List<String> palabras = List.of(
            "Computadora",
            "JavaFX",
            "Juego rápido",
            "Programación",
            "Desafío",
            "Universidad",
            "Escritura veloz",
            "Nivel difícil",
            "Desafío al límite",
            "Código",
            "Profesor",
            "Fundamentos",
            "Orientada a eventos",
            "El doctor salva vidas",
            "El dinero se ahorra"
    );

    private final Random random = new Random();

    public String obtenerPalabraAleatoria() {
        return palabras.get(random.nextInt(palabras.size()));
    }
}
