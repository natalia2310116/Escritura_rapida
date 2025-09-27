
package org.example.escritura_rapida;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

public class HelloController {

    @FXML
    private Label lblPalabra, lblTiempo, lblNivel, lblMensaje;

    @FXML
    private TextField txtRespuesta;

    @FXML
    private Button btnIniciar;

    private final Juego juego = new Juego();
    private final Jugador jugador = new Jugador();
    private Timeline temporizador;
    private int tiempoRestante;
    private String palabraActual;

    @FXML
    protected void iniciarNivel() {
        // Reiniciar temporizador si existía
        if (temporizador != null) temporizador.stop();

        // Configuración inicial del nivel
        palabraActual = juego.obtenerPalabraAleatoria();
        lblPalabra.setText(palabraActual);
        txtRespuesta.clear();
        lblMensaje.setText("");

        // Mostrar nivel actual
        lblNivel.setText("Nivel: " + jugador.getNivel());

        // Calcular tiempo según nivel
        tiempoRestante = jugador.calcularTiempoPorNivel();
        lblTiempo.setText("Tiempo: " + tiempoRestante + "s");

        // Iniciar temporizador
        temporizador = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            tiempoRestante--;
            lblTiempo.setText("Tiempo: " + tiempoRestante + "s");

            if (tiempoRestante <= 0) {
                temporizador.stop();
                manejarFinDeTiempo();
            }
        }));
        temporizador.setCycleCount(Timeline.INDEFINITE);
        temporizador.play();
    }

    @FXML
    protected void validarRespuesta() {
        if (temporizador != null) temporizador.stop();

        String respuesta = txtRespuesta.getText();
        if (respuesta.equals(palabraActual)) {
            lblMensaje.setText("¡Correcto!");
            jugador.incrementarNivel();
            iniciarNivel(); // comienza el siguiente nivel con el tiempo correcto
        } else {
            manejarErrorOrtografia();
        }
    }

    private void manejarFinDeTiempo() {
        // El jugador no alcanzó a responder → se considera incorrecto
        lblMensaje.setText("Se acabó el tiempo. Fin de la partida.\nNiveles completados: "
                + (jugador.getNivel() - 1));
        finalizarPartida();
    }

    private void manejarErrorOrtografia() {
        // El jugador escribió mal la palabra
        lblMensaje.setText("Fallaste en la ortografía. Fin de la partida.\nNiveles completados: "
                + (jugador.getNivel() - 1));
        finalizarPartida();
    }

    private void finalizarPartida() {
        if (temporizador != null) temporizador.stop();
        btnIniciar.setText("Reiniciar");
        jugador.reiniciarNivel();
    }
}
