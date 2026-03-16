package com.example.platilla.Model.curso;

import java.util.List;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Model.libro.Libro;
import com.example.platilla.Model.promocion.Promocion;
import com.example.platilla.Model.video.Video;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "curso")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotNull(message = "El precio no puede estar vacío")
    @Min(value = 0, message = "El precio debe ser positivo")
    @Max(value = 5000, message = "El precio no puede exceder 5000")
    private Integer precio;

    @NotNull(message = "Debe seleccionar una temática")
    @Enumerated(EnumType.STRING)
    private Tematica tematica;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Video> videos;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Promocion> promociones;
    
    @OneToOne(mappedBy = "curso")
    private Libro libro;

}
