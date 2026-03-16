package com.example.platilla.Service.test;

import com.example.platilla.Model.test.Pregunta;

public interface JuegoMillonService {
    void iniciarJuego();

    Pregunta getPreguntaActual();

    boolean procesarApuestas(double apuesta1, double apuesta2, double apuesta3, double apuesta4);

    boolean hayMasPreguntas();

    double getDineroDisponible();

    int getTotalPreguntas();

    int getNumeroPreguntaActual();

    void resetJuego();

    boolean validarApuestas(double apuesta1, double apuesta2, double apuesta3, double apuesta4);
}
