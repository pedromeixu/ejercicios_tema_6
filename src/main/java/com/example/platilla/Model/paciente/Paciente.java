package com.example.platilla.Model.paciente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Paciente {
    private String id;
    private String dni;
    private String nombre;
    private LocalDate fechaNacimiento;
    private String motivoVisita; // consulta, recetas, revision

    public abstract double calcularFactura();
}