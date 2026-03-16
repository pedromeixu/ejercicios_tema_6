package com.example.platilla.Service.pacientes;

import java.util.ArrayList;

import com.example.platilla.Model.paciente.Paciente;

public interface PacienteService {

    ArrayList<Paciente> getAllPacientes();

    Paciente getPacienteById(String id);

    void nuevoPaciente(Paciente paciente);

    void eliminarPaciente(String id);

    void atenderSiguientePaciente();
}