package com.example.platilla.Repository.curso;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Model.curso.Tematica;
import com.example.platilla.Model.video.Video;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    List<Curso> findByNombreContainingIgnoreCase(String nombre);

    List<Curso> findByTematica(Tematica tematica);

    List<Curso> findByPrecioLessThanEqual(Integer precioMax);

    List<Curso> findByTematicaAndPrecioLessThanEqual(Tematica tematica, Integer precioMax);

    @Query("SELECT SUM(c.precio) FROM Curso c WHERE c.autor.id = :autorId")
    Double sumaCosteCursosPorAutor(Long autorId);
}
