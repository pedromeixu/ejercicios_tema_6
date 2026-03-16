package com.example.platilla.Service.libro;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.libro.Libro;
import com.example.platilla.Repository.libro.LibroRepository;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibroRepository repo;

    @Override
    public List<Libro> getAll() {
        return repo.findAll();
    }

    @Override
    public Libro getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(Libro libro) {
        repo.save(libro);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public boolean tituloExiste(String titulo) {
        return repo.existsByTitulo(titulo);
    }

    @Override
    public boolean cursoTieneLibro(Long cursoId) {
        return repo.existsByCursoId(cursoId);
    }
}
