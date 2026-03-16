package com.example.platilla.DTO;

import com.example.platilla.Model.curso.Tematica;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CursoDTO {

    private Long id;
    private String nombre;
    private Integer precio;
    private Tematica tematica;

    private String nombreAutor;
}
