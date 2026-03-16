package com.example.platilla.Service.promocion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.promocion.Promocion;
import com.example.platilla.Repository.promocion.PromocionRepository;

@Service
public class PromocionServiceImpl implements PromocionService {

    @Autowired
    private PromocionRepository repo;

    @Override
    public List<Promocion> getByCurso(Long cursoId) {
        return repo.findByCursoId(cursoId);
    }

    @Override
    public void guardar(Promocion promocion) {
        repo.save(promocion);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
