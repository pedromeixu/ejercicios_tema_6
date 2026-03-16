package com.example.platilla.Model.libro;

import com.example.platilla.Model.curso.Curso;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Entity
@Table(name = "libro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El título no puede estar vacío")
    @Column(unique = true)
    private String titulo;

    @OneToOne
    @JoinColumn(name = "curso_id", unique = true)
    private Curso curso;
}
