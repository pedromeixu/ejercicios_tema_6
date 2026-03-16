package com.example.platilla.Service.test;

import com.example.platilla.Model.test.Pregunta;

public interface TestService {
    void iniciarTest();

    Pregunta getPreguntaActual();

    boolean procesarRespuesta(int respuestaUsuario);

    boolean hayMasPreguntas();

    int getPuntuacion();

    int getTotalPreguntas();

    int getNumeroPreguntaActual();

    void resetTest();
}
