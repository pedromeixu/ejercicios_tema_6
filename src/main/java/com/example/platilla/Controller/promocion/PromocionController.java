package com.example.platilla.Controller.promocion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.platilla.Model.promocion.Promocion;
import com.example.platilla.Service.promocion.PromocionService;
import com.example.platilla.Service.cursos.CursosOnlineService;
import com.example.platilla.Service.influencer.InfluencerService;

@Controller
@RequestMapping("/promociones")
public class PromocionController {

    @Autowired
    private PromocionService promocionService;

    @Autowired
    private CursosOnlineService cursoService;

    @Autowired
    private InfluencerService influencerService;

    @GetMapping("/curso/{idCurso}")
    public String listado(@PathVariable Long idCurso, Model model) {
        model.addAttribute("curso", cursoService.getCursoById(idCurso));
        model.addAttribute("promociones", promocionService.getByCurso(idCurso));
        return "promociones/listadoPromociones";
    }

    @GetMapping("/nuevo/{idCurso}")
    public String nuevo(@PathVariable Long idCurso, Model model) {
        Promocion p = new Promocion();
        p.setCurso(cursoService.getCursoById(idCurso));

        model.addAttribute("promocion", p);
        model.addAttribute("influencers", influencerService.getAll());
        return "promociones/formPromocion";
    }

    @PostMapping("/nuevo")
    public String guardar(@ModelAttribute Promocion promocion) {
        promocionService.guardar(promocion);
        return "redirect:/promociones/curso/" + promocion.getCurso().getId();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        Promocion p = promocionService.getByCurso(id).get(0);
        Long cursoId = p.getCurso().getId();
        promocionService.eliminar(id);
        return "redirect:/promociones/curso/" + cursoId;
    }
}
    