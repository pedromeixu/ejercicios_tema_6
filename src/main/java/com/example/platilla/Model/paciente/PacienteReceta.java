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
public class PacienteReceta extends Paciente {

    private String medicamentos; // separados por comas

    public PacienteReceta(String id, String dni, String nombre, LocalDate fechaNacimiento, String motivoVisita,
            String medicamentos) {
        super(id, dni, nombre, fechaNacimiento, motivoVisita);
        this.medicamentos = medicamentos;
    }

    @Override
    public double calcularFactura() {
        if (medicamentos == null || medicamentos.trim().isEmpty()) {
            return 0.0;
        }
        // Contar medicamentos separados por comas
        String[] meds = medicamentos.split(",");
        int numMedicamentos = meds.length;
        return numMedicamentos * 5.0; // 5€ por medicamento
    }
}