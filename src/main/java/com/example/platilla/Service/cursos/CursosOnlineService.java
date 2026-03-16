package com.example.platilla.Service.cursos;

import java.util.ArrayList;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Model.curso.Tematica;

public interface CursosOnlineService {

    void nuevoCurso(Curso curso);

    void eliminarCurso(Long idCurso);

    void modificarCurso(Long idCurso, Curso curso);

    ArrayList<Curso> getAllCursos();

    Curso getCursoById(Long idCurso);

    ArrayList<Curso> buscarPorNombre(String nombre);

    ArrayList<Curso> filtrarPorTematica(Tematica tematica);

    ArrayList<Curso> buscarYFiltrar(String nombre, Tematica tematica, Integer precioMax);

    Autor getAutorPorDefecto();

}
