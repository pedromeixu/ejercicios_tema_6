package com.example.platilla.Service.pacientes;

import org.springframework.stereotype.Service;

import com.example.platilla.Model.paciente.Paciente;

import java.util.ArrayList;
import java.util.UUID;

@Service
public class PacienteServiceImpl implements PacienteService {

    private ArrayList<Paciente> pacientes = new ArrayList<>();

    @Override
    public ArrayList<Paciente> getAllPacientes() {
        return pacientes;
    }

    @Override
    public Paciente getPacienteById(String id) {
        return pacientes.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void nuevoPaciente(Paciente paciente) {
        if (paciente.getId() == null || paciente.getId().isEmpty()) {
            paciente.setId(UUID.randomUUID().toString());
        }
        pacientes.add(paciente);
    }

    @Override
    public void eliminarPaciente(String id) {
        pacientes.removeIf(p -> p.getId().equals(id));
    }

    @Override
    public void atenderSiguientePaciente() {
        if (!pacientes.isEmpty()) {
            pacientes.removeFirst();
        }
    }
}