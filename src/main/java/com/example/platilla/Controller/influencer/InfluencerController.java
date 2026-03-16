package com.example.platilla.Controller.influencer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.example.platilla.Model.influencer.Influencer;
import com.example.platilla.Service.influencer.InfluencerService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/influencers")
public class InfluencerController {

    @Autowired
    private InfluencerService service;

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("influencers", service.getAll());
        return "influencers/listadoInfluencers";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("influencer", new Influencer());
        return "influencers/formInfluencer";
    }

    @PostMapping("/nuevo")
    public String guardar(@Valid @ModelAttribute Influencer influencer, BindingResult result) {
        if (result.hasErrors()) return "influencers/formInfluencer";
        service.guardar(influencer);
        return "redirect:/influencers/listado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/influencers/listado";
    }
}
