package com.example.platilla.Controller.paciente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.platilla.Model.paciente.Paciente;
import com.example.platilla.Model.paciente.PacienteConsulta;
import com.example.platilla.Model.paciente.PacienteReceta;
import com.example.platilla.Model.paciente.PacienteRevision;
import com.example.platilla.Service.pacientes.PacienteService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.UUID;

@Controller
@RequestMapping("/pacientes")
public class PacientesController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/home")
    public String getHomePage(Model model) {
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        return "pacientes/pacientes";
    }

    @GetMapping("/nuevo")
    public String getNuevoPaciente() {
        return "pacientes/nuevoPaciente";
    }

    @GetMapping("/atender-siguiente")
    public String atenderPaciente() {
        pacienteService.atenderSiguientePaciente();
        return "redirect:/pacientes/home";
    }

    @PostMapping("/nuevo")
    public String postNuevoPaciente(
            @RequestParam String dni,
            @RequestParam String nombre,
            @RequestParam LocalDate fechaNacimiento,
            @RequestParam String motivoVisita,
            @RequestParam(required = false) String motivoConsulta,
            @RequestParam(required = false) String medicamentos,
            @RequestParam(required = false) LocalDate fechaVisitaAnterior,
            @RequestParam(required = false, defaultValue = "false") boolean esJubilado) {

        String id = UUID.randomUUID().toString();
        Paciente paciente;

        switch (motivoVisita.toLowerCase()) {
            case "consulta":
                paciente = new PacienteConsulta(id, dni, nombre, fechaNacimiento, motivoVisita, motivoConsulta);
                break;
            case "recetas":
                paciente = new PacienteReceta(id, dni, nombre, fechaNacimiento, motivoVisita, medicamentos);
                break;
            case "revision":
                paciente = new PacienteRevision(id, dni, nombre, fechaNacimiento, motivoVisita, fechaVisitaAnterior,
                        esJubilado);
                break;
            default:
                return "redirect:/pacientes/nuevo";
        }

        pacienteService.nuevoPaciente(paciente);
        return "redirect:/pacientes/home";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPaciente(@PathVariable String id) {
        pacienteService.eliminarPaciente(id);
        return "redirect:/pacientes/home";
    }
}