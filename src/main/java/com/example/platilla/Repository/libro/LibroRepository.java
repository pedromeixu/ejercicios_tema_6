package com.example.platilla.Repository.libro;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.platilla.Model.libro.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByTitulo(String titulo);

    boolean existsByCursoId(Long cursoId);
}
