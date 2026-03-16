package com.example.platilla.Service.influencer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.influencer.Influencer;
import com.example.platilla.Repository.influencer.InfluencerRepository;

@Service
public class InfluencerServiceImpl implements InfluencerService {

    @Autowired
    private InfluencerRepository repo;

    @Override
    public List<Influencer> getAll() {
        return repo.findAll();
    }

    @Override
    public Influencer getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void guardar(Influencer influencer) {
        repo.save(influencer);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
