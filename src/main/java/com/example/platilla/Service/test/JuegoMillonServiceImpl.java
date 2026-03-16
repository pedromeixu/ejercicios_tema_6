package com.example.platilla.Service.test;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.test.Pregunta;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class JuegoMillonServiceImpl implements JuegoMillonService {

    private List<Pregunta> preguntas;
    private int indicePreguntaActual;
    private double dineroDisponible;
    private static final double DINERO_INICIAL = 1000000.0;

    public JuegoMillonServiceImpl() {
        cargarPreguntas();
    }

    private void cargarPreguntas() {
        preguntas = new ArrayList<>();
        try {
            ClassPathResource resource = new ClassPathResource("preguntasMillon.csv");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8));

            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 7) {
                    Pregunta pregunta = new Pregunta(
                            Integer.parseInt(datos[0]),
                            datos[1],
                            datos[2],
                            datos[3],
                            datos[4],
                            datos[5],
                            Integer.parseInt(datos[6]));
                    preguntas.add(pregunta);
                }
            }
            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void iniciarJuego() {
        indicePreguntaActual = 0;
        dineroDisponible = DINERO_INICIAL;
    }

    @Override
    public Pregunta getPreguntaActual() {
        if (indicePreguntaActual < preguntas.size()) {
            return preguntas.get(indicePreguntaActual);
        }
        return null;
    }

    @Override
    public boolean validarApuestas(double apuesta1, double apuesta2, double apuesta3, double apuesta4) {
        double total = apuesta1 + apuesta2 + apuesta3 + apuesta4;
        return Math.abs(total - dineroDisponible) < 0.01; // Tolerancia para decimales
    }

    @Override
    public boolean procesarApuestas(double apuesta1, double apuesta2, double apuesta3, double apuesta4) {
        Pregunta preguntaActual = getPreguntaActual();
        if (preguntaActual == null) {
            return false;
        }

        // Determinar qué apuesta corresponde a la respuesta correcta
        double apuestaGanadora = 0;
        switch (preguntaActual.getRespuestaCorrecta()) {
            case 1:
                apuestaGanadora = apuesta1;
                break;
            case 2:
                apuestaGanadora = apuesta2;
                break;
            case 3:
                apuestaGanadora = apuesta3;
                break;
            case 4:
                apuestaGanadora = apuesta4;
                break;
        }

        // El dinero que conserva es solo la apuesta ganadora
        dineroDisponible = apuestaGanadora;
        indicePreguntaActual++;

        return apuestaGanadora > 0;
    }

    @Override
    public boolean hayMasPreguntas() {
        return indicePreguntaActual < preguntas.size();
    }

    @Override
    public double getDineroDisponible() {
        return dineroDisponible;
    }

    @Override
    public int getTotalPreguntas() {
        return preguntas.size();
    }

    @Override
    public int getNumeroPreguntaActual() {
        return indicePreguntaActual + 1;
    }

    @Override
    public void resetJuego() {
        indicePreguntaActual = 0;
        dineroDisponible = DINERO_INICIAL;
    }
}
