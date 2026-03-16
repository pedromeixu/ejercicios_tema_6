package com.example.platilla.Service.influencer;

import java.util.List;

import com.example.platilla.Model.influencer.Influencer;

public interface InfluencerService {

    List<Influencer> getAll();

    Influencer getById(Long id);

    void guardar(Influencer influencer);

    void eliminar(Long id);
}
