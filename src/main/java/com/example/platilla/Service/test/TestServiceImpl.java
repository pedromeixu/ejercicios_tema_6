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
public class TestServiceImpl implements TestService {

    private List<Pregunta> preguntas;
    private int indicePreguntaActual;
    private int puntuacion;

    public TestServiceImpl() {
        cargarPreguntas();
    }

    private void cargarPreguntas() {
        preguntas = new ArrayList<>();
        try {
            ClassPathResource resource = new ClassPathResource("preguntas.csv");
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
    public void iniciarTest() {
        indicePreguntaActual = 0;
        puntuacion = 0;
    }

    @Override
    public Pregunta getPreguntaActual() {
        if (indicePreguntaActual < preguntas.size()) {
            return preguntas.get(indicePreguntaActual);
        }
        return null;
    }

    @Override
    public boolean procesarRespuesta(int respuestaUsuario) {
        Pregunta preguntaActual = getPreguntaActual();
        if (preguntaActual != null && preguntaActual.getRespuestaCorrecta() == respuestaUsuario) {
            puntuacion++;
            indicePreguntaActual++;
            return true;
        }
        indicePreguntaActual++;
        return false;
    }

    @Override
    public boolean hayMasPreguntas() {
        return indicePreguntaActual < preguntas.size();
    }

    @Override
    public int getPuntuacion() {
        return puntuacion;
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
    public void resetTest() {
        indicePreguntaActual = 0;
        puntuacion = 0;
    }
}
