package com.example.platilla.Service.autor;

import java.util.List;

import com.example.platilla.Model.autor.Autor;

public interface AutorService {

    List<Autor> getAllAutores();

    Autor getAutorById(Long id);

    void guardarAutor(Autor autor);

    void eliminarAutor(Long id);
}
