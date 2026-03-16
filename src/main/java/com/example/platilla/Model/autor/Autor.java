package com.example.platilla.Model.autor;

import java.util.List;

import com.example.platilla.Model.curso.Curso;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "autor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotEmpty(message = "El email no puede estar vacío")
    @Email(message = "Debe introducir un email válido")
    private String email;

    @NotNull(message = "Debe indicar un límite de coste total")
    private Double limiteCosteTotalCursos;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL)
    private List<Curso> cursos;
}
