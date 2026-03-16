package com.example.platilla.Service.cursos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Model.curso.Tematica;
import com.example.platilla.Repository.autor.AutorRepository;
import com.example.platilla.Repository.curso.CursoRepository;
import com.example.platilla.Service.libro.LibroService;

@Service
public class CursosOnlineImpl implements CursosOnlineService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private LibroService libroService;

    @Autowired
    private AutorRepository autorRepository;
    @Override
    public void nuevoCurso(Curso curso) {

        Long autorId = curso.getAutor().getId();

        Double sumaActual = cursoRepository.sumaCosteCursosPorAutor(autorId);
        if (sumaActual == null) sumaActual = 0.0;

        Double nuevoTotal = sumaActual + curso.getPrecio();

        Double limite = curso.getAutor().getLimiteCosteTotalCursos();

        if (nuevoTotal > limite) {
            throw new IllegalArgumentException("El autor supera su límite de coste total de cursos");
        }

        cursoRepository.save(curso);
    }

    @Override
    public void eliminarCurso(Long idCurso) {

        if (libroService.cursoTieneLibro(idCurso)) {
            throw new IllegalArgumentException("No se puede eliminar un curso que tiene un libro asignado");
        }

        cursoRepository.deleteById(idCurso);
    }

    @Override
    public void modificarCurso(Long idCurso, Curso curso) {

        Long autorId = curso.getAutor().getId();

        Double sumaActual = cursoRepository.sumaCosteCursosPorAutor(autorId);
        if (sumaActual == null) sumaActual = 0.0;

        // Restar el precio anterior
        Curso cursoOriginal = cursoRepository.findById(idCurso).orElse(null);
        if (cursoOriginal != null) {
            sumaActual -= cursoOriginal.getPrecio();
        }

        Double nuevoTotal = sumaActual + curso.getPrecio();
        Double limite = curso.getAutor().getLimiteCosteTotalCursos();

        if (nuevoTotal > limite) {
            throw new IllegalArgumentException("El autor supera su límite de coste total de cursos");
        }

        curso.setId(idCurso);
        cursoRepository.save(curso);
    }


    @Override
    public ArrayList<Curso> getAllCursos() {
        List<Curso> lista = cursoRepository.findAll();
        return new ArrayList<>(lista);
    }

    @Override
    public Curso getCursoById(Long idCurso) {
        return cursoRepository.findById(idCurso).orElse(null);
    }

    @Override
    public ArrayList<Curso> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return getAllCursos();
        }
        List<Curso> lista = cursoRepository.findByNombreContainingIgnoreCase(nombre);
        return new ArrayList<>(lista);
    }

    @Override
    public ArrayList<Curso> filtrarPorTematica(Tematica tematica) {
        if (tematica == null) {
            return getAllCursos();
        }
        List<Curso> lista = cursoRepository.findByTematica(tematica);
        return new ArrayList<>(lista);
    }

    @Override
    public ArrayList<Curso> buscarYFiltrar(String nombre, Tematica tematica, Integer precioMax) {
        List<Curso> lista;

        boolean hasNombre = nombre != null && !nombre.trim().isEmpty();
        boolean hasTematica = tematica != null;
        boolean hasPrecio = precioMax != null;

        if (hasTematica && hasPrecio) {
            lista = cursoRepository.findByTematicaAndPrecioLessThanEqual(tematica, precioMax);
        } else if (hasTematica) {
            lista = cursoRepository.findByTematica(tematica);
        } else if (hasPrecio) {
            lista = cursoRepository.findByPrecioLessThanEqual(precioMax);
        } else if (hasNombre) {
            lista = cursoRepository.findByNombreContainingIgnoreCase(nombre);
        } else {
            lista = cursoRepository.findAll();
        }

        return new ArrayList<>(lista);
    }

    @Override
    public Autor getAutorPorDefecto() {
        return autorRepository.findAll().stream().findFirst().orElse(null);
    }

}
