package com.example.platilla.Controller.libro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.platilla.Model.libro.Libro;
import com.example.platilla.Service.libro.LibroService;
import com.example.platilla.Service.cursos.CursosOnlineService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private CursosOnlineService cursoService;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("libros", libroService.getAll());
        model.addAttribute("cursos", cursoService.getAllCursos());
        return "libros/listadoLibros";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("cursos", cursoService.getAllCursos());
        return "libros/formLibro";
    }

    @PostMapping("/nuevo")
    public String guardar(@Valid @ModelAttribute Libro libro, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("cursos", cursoService.getAllCursos());
            return "libros/formLibro";
        }

        if (libroService.tituloExiste(libro.getTitulo())) {
            model.addAttribute("errorTitulo", "El título ya está asignado a otro libro");
            model.addAttribute("cursos", cursoService.getAllCursos());
            return "libros/formLibro";
        }

        if (libro.getCurso() != null && libroService.cursoTieneLibro(libro.getCurso().getId())) {
            model.addAttribute("errorCurso", "Ese curso ya tiene un libro asignado");
            model.addAttribute("cursos", cursoService.getAllCursos());
            return "libros/formLibro";
        }

        libroService.guardar(libro);
        return "redirect:/libros/listado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
        return "redirect:/libros/listado";
    }
}
