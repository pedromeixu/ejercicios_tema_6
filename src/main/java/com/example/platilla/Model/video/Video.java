package com.example.platilla.Model.video;

import com.example.platilla.Model.curso.Curso;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "video")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "La descripción no puede estar vacía")
    private String descripcion;

    @NotNull(message = "La duración no puede estar vacía")
    private Integer duracionSegundos;

    @NotEmpty(message = "Debe indicar el ID de YouTube")
    private String idYoutube;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;
}
