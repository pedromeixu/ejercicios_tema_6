package com.example.platilla.Controller.test;

import com.example.platilla.Model.test.Pregunta;
import com.example.platilla.Service.test.TestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/test")
public class TestController {

    @Autowired
    private TestService testService;

    @GetMapping("/inicio")
    public String mostrarInicio() {
        return "preguntas/inicioTest";
    }

    @GetMapping("/empezar")
    public String empezarTest(Model model) {
        testService.iniciarTest();
        Pregunta pregunta = testService.getPreguntaActual();
        model.addAttribute("pregunta", pregunta);
        model.addAttribute("numeroPregunta", testService.getNumeroPreguntaActual());
        model.addAttribute("totalPreguntas", testService.getTotalPreguntas());
        return "preguntas/preguntaTest";
    }

    @PostMapping("/responder")
    public String procesarRespuesta(@RequestParam int respuesta, Model model) {
        testService.procesarRespuesta(respuesta);

        if (testService.hayMasPreguntas()) {
            Pregunta pregunta = testService.getPreguntaActual();
            model.addAttribute("pregunta", pregunta);
            model.addAttribute("numeroPregunta", testService.getNumeroPreguntaActual());
            model.addAttribute("totalPreguntas", testService.getTotalPreguntas());
            return "preguntas/preguntaTest";
        } else {
            model.addAttribute("puntuacion", testService.getPuntuacion());
            model.addAttribute("totalPreguntas", testService.getTotalPreguntas());
            return "preguntas/resultadoTest";
        }
    }

    @GetMapping("/reiniciar")
    public String reiniciarTest() {
        testService.resetTest();
        return "redirect:/test/inicio";
    }
}
