package com.example.platilla.Model.test;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JuegoMillon {
    private Pregunta preguntaActual;
    private int numeroPregunta;
    private int totalPreguntas;
    private double dineroDisponible;
    private double apuesta1;
    private double apuesta2;
    private double apuesta3;
    private double apuesta4;
}
