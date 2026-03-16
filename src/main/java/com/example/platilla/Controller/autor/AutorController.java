package com.example.platilla.Controller.autor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Service.autor.AutorService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @GetMapping("/listado")
    public String listadoAutores(Model model) {
        model.addAttribute("autores", autorService.getAllAutores());
        return "autores/listadoAutores";
    }

    @GetMapping("/nuevo")
    public String nuevoAutor(Model model) {
        model.addAttribute("autor", new Autor());
        return "autores/formAutor";
    }

    @PostMapping("/nuevo")
    public String guardarAutor(@Valid @ModelAttribute Autor autor, BindingResult result) {
        if (result.hasErrors()) {
            return "autores/formAutor";
        }
        autorService.guardarAutor(autor);
        return "redirect:/autores/listado";
    }

    @GetMapping("/editar/{id}")
    public String editarAutor(@PathVariable Long id, Model model) {
        Autor autor = autorService.getAutorById(id);
        if (autor == null) return "redirect:/autores/listado";

        model.addAttribute("autor", autor);
        return "autores/formAutor";
    }

    @PostMapping("/editar/{id}")
    public String actualizarAutor(@PathVariable Long id, @Valid @ModelAttribute Autor autor, BindingResult result) {
        if (result.hasErrors()) {
            return "autores/formAutor";
        }
        autor.setId(id);
        autorService.guardarAutor(autor);
        return "redirect:/autores/listado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarAutor(@PathVariable Long id) {
        autorService.eliminarAutor(id);
        return "redirect:/autores/listado";
    }
}
