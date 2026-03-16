package com.example.platilla.Model.paciente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.Period;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class PacienteRevision extends Paciente {

    private LocalDate fechaVisitaAnterior;
    private boolean esJubilado;

    public PacienteRevision(String id, String dni, String nombre, LocalDate fechaNacimiento, String motivoVisita,
            LocalDate fechaVisitaAnterior, boolean esJubilado) {
        super(id, dni, nombre, fechaNacimiento, motivoVisita);
        this.fechaVisitaAnterior = fechaVisitaAnterior;
        this.esJubilado = esJubilado;
    }

    @Override
    public double calcularFactura() {
        if (esJubilado) {
            return 30.0; // 30€ si es jubilado
        } else {
            return 50.0; // 50€ si no es jubilado
        }
    }

    // Método auxiliar para calcular edad (puede ser útil)
    public int calcularEdad() {
        if (getFechaNacimiento() == null) {
            return 0;
        }
        return Period.between(getFechaNacimiento(), LocalDate.now()).getYears();
    }
}