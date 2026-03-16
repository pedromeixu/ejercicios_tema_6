package com.example.platilla.Model.paciente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class PacienteConsulta extends Paciente {

    private String motivoConsulta;

    public PacienteConsulta(String id, String dni, String nombre, LocalDate fechaNacimiento, String motivoVisita,
            String motivoConsulta) {
        super(id, dni, nombre, fechaNacimiento, motivoVisita);
        this.motivoConsulta = motivoConsulta;
    }

    @Override
    public double calcularFactura() {
        return 100.0; // Tarifa fija de 100€
    }
}