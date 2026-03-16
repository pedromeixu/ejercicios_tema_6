package com.example.platilla.Controller.curso;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Model.curso.Tematica;
import com.example.platilla.Service.autor.AutorService;
import com.example.platilla.Service.cursos.CursosOnlineService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;

@Controller
@RequestMapping("/cursos-online")
public class CursosOnlineController {

    @Autowired
    private CursosOnlineService cursosOnlineService;

    @Autowired
    private AutorService autorService;
    
    @ModelAttribute
    public void addAttributes(Model model) {
        model.addAttribute("cursos", cursosOnlineService.getAllCursos());
        model.addAttribute("curso", new Curso());
        model.addAttribute("tematicas", Tematica.values());
        model.addAttribute("autores", autorService.getAllAutores());
    }

    @GetMapping("/home")
    public String getHomePage() {
        return "cursos/cursosOnline";
    }

    @GetMapping("/nuevo-curso")
    public String getNuevoCurso() {
        return "cursos/nuevoCurso";
    }

   @PostMapping("/nuevo-curso")
    public String postNuevoCurso(@ModelAttribute Curso curso, BindingResult result, Model model) {

        if (result.hasErrors()) {
            return "cursos/nuevoCurso";
        }

        // 🔥 Si el autor viene solo con ID, hay que cargarlo de la BD
        if (curso.getAutor() != null && curso.getAutor().getId() != null) {
            Autor autorReal = autorService.getAutorById(curso.getAutor().getId());
            curso.setAutor(autorReal);
        } else {
            model.addAttribute("errorLimite", "Debe seleccionar un autor");
            return "cursos/nuevoCurso";
        }

        try {
            cursosOnlineService.nuevoCurso(curso);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorLimite", e.getMessage());
            return "cursos/nuevoCurso";
        }

        return "redirect:/cursos-online/home";
    }

    @GetMapping("/editar/{id}")
    public String getEditarCurso(@PathVariable Long id, Model model) {
        Curso curso = cursosOnlineService.getCursoById(id);
        if (curso == null) {
            return "redirect:/cursos-online/home";
        }
        model.addAttribute("curso", curso);
        return "cursos/editarCurso";
    }
    
    @PostMapping("/editar/{id}")
    public String postEditarCurso(@PathVariable Long id,
                                @ModelAttribute Curso curso,
                                BindingResult result,
                                Model model) {

        if (result.hasErrors()) {
            return "cursos/editarCurso";
        }

        if (curso.getAutor() != null && curso.getAutor().getId() != null) {
            Autor autorReal = autorService.getAutorById(curso.getAutor().getId());
            curso.setAutor(autorReal);
        } else {
            model.addAttribute("errorLimite", "Debe seleccionar un autor");
            return "cursos/editarCurso";
        }

        try {
            cursosOnlineService.modificarCurso(id, curso);
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorLimite", e.getMessage());
            return "cursos/editarCurso";
        }

        return "redirect:/cursos-online/home";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursosOnlineService.eliminarCurso(id);
        return "redirect:/cursos-online/home";
    }

    @GetMapping("/buscar")
    public String buscarYFiltrar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Tematica tematica,
            @RequestParam(required = false) Integer precioMax,
            Model model) {

        ArrayList<Curso> resultados = cursosOnlineService.buscarYFiltrar(nombre, tematica, precioMax);
        model.addAttribute("cursos", resultados);
        model.addAttribute("nombreBusqueda", nombre);
        model.addAttribute("tematicaFiltro", tematica);
        model.addAttribute("precioMax", precioMax);

        return "cursos/cursosOnline";
    }

}
