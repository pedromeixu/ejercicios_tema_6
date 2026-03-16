package com.example.platilla.Controller.video;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import com.example.platilla.Model.video.Video;
import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Service.video.VideoService;
import com.example.platilla.Service.cursos.CursosOnlineService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/videos")
public class VideoController {
    @Autowired
    private VideoService videoService;
    @Autowired
    private CursosOnlineService cursoService;

    @GetMapping("/curso/{idCurso}")
    public String listarVideos(@PathVariable Long idCurso, Model model) {
        model.addAttribute("videos", videoService.getVideosByCurso(idCurso));
        model.addAttribute("curso", cursoService.getCursoById(idCurso));
        return "videos/listadoVideos";
    }

    @GetMapping("/nuevo/{idCurso}")
    public String nuevoVideo(@PathVariable Long idCurso, Model model) {
        Video video = new Video();
        Curso curso = cursoService.getCursoById(idCurso);
        video.setCurso(curso);
        model.addAttribute("video", video);
        return "videos/formVideo";
    }

    @PostMapping("/nuevo")
    public String guardarVideo(@Valid @ModelAttribute Video video, BindingResult result) {
        if (result.hasErrors()) {
            return "videos/formVideo";
        }
        videoService.guardarVideo(video);
        return "redirect:/videos/curso/" + video.getCurso().getId();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarVideo(@PathVariable Long id) {
        Video video = videoService.getVideoById(id);
        Long cursoId = video.getCurso().getId();
        videoService.eliminarVideo(id);
        return "redirect:/videos/curso/" + cursoId;
    }
}