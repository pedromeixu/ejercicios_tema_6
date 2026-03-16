package com.example.platilla.Service.libro;

import java.util.List;

import com.example.platilla.Model.libro.Libro;

public interface LibroService {

    List<Libro> getAll();

    Libro getById(Long id);

    void guardar(Libro libro);

    void eliminar(Long id);

    boolean tituloExiste(String titulo);

    boolean cursoTieneLibro(Long cursoId);
}
