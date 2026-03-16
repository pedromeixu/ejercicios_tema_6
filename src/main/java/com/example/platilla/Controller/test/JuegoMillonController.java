package com.example.platilla.Controller.test;

import com.example.platilla.Model.test.Pregunta;
import com.example.platilla.Service.test.JuegoMillonService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/juego-millon")
public class JuegoMillonController {

    @Autowired
    private JuegoMillonService juegoMillonService;

    @GetMapping("/inicio")
    public String mostrarInicio() {
        return "preguntas/inicioJuegoMillon";
    }

    @GetMapping("/empezar")
    public String empezarJuego(Model model) {
        juegoMillonService.iniciarJuego();
        Pregunta pregunta = juegoMillonService.getPreguntaActual();
        model.addAttribute("pregunta", pregunta);
        model.addAttribute("numeroPregunta", juegoMillonService.getNumeroPreguntaActual());
        model.addAttribute("totalPreguntas", juegoMillonService.getTotalPreguntas());
        model.addAttribute("dineroDisponible", juegoMillonService.getDineroDisponible());
        return "preguntas/preguntaJuegoMillon";
    }

    @PostMapping("/apostar")
    public String procesarApuestas(
            @RequestParam double apuesta1,
            @RequestParam double apuesta2,
            @RequestParam double apuesta3,
            @RequestParam double apuesta4,
            Model model) {

        // Validar que la suma de apuestas sea igual al dinero disponible
        if (!juegoMillonService.validarApuestas(apuesta1, apuesta2, apuesta3, apuesta4)) {
            model.addAttribute("error",
                    "Debes apostar todo tu dinero. Suma actual: " + (apuesta1 + apuesta2 + apuesta3 + apuesta4));
            Pregunta pregunta = juegoMillonService.getPreguntaActual();
            model.addAttribute("pregunta", pregunta);
            model.addAttribute("numeroPregunta", juegoMillonService.getNumeroPreguntaActual());
            model.addAttribute("totalPreguntas", juegoMillonService.getTotalPreguntas());
            model.addAttribute("dineroDisponible", juegoMillonService.getDineroDisponible());
            return "preguntas/preguntaJuegoMillon";
        }

        juegoMillonService.procesarApuestas(apuesta1, apuesta2, apuesta3, apuesta4);

        if (juegoMillonService.getDineroDisponible() <= 0) {
            model.addAttribute("dineroFinal", 0.0);
            model.addAttribute("mensaje", "¡Has perdido todo el dinero! Game Over 😢");
            return "preguntas/resultadoJuegoMillon";
        }

        if (juegoMillonService.hayMasPreguntas()) {
            Pregunta pregunta = juegoMillonService.getPreguntaActual();
            model.addAttribute("pregunta", pregunta);
            model.addAttribute("numeroPregunta", juegoMillonService.getNumeroPreguntaActual());
            model.addAttribute("totalPreguntas", juegoMillonService.getTotalPreguntas());
            model.addAttribute("dineroDisponible", juegoMillonService.getDineroDisponible());
            return "preguntas/preguntaJuegoMillon";
        } else {
            model.addAttribute("dineroFinal", juegoMillonService.getDineroDisponible());
            double porcentaje = (juegoMillonService.getDineroDisponible() / 1000000.0) * 100;

            if (porcentaje >= 80) {
                model.addAttribute("mensaje", "¡Increíble! Eres un genio 🏆");
            } else if (porcentaje >= 50) {
                model.addAttribute("mensaje", "¡Excelente resultado! 🎉");
            } else if (porcentaje >= 25) {
                model.addAttribute("mensaje", "¡Buen trabajo! 👏");
            } else {
                model.addAttribute("mensaje", "Puedes mejorar 💪");
            }

            return "preguntas/resultadoJuegoMillon";
        }
    }

    @GetMapping("/reiniciar")
    public String reiniciarJuego() {
        juegoMillonService.resetJuego();
        return "redirect:/juego-millon/inicio";
    }
}
