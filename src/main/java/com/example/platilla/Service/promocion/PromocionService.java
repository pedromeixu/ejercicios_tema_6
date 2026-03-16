package com.example.platilla.Service.promocion;

import java.util.List;

import com.example.platilla.Model.promocion.Promocion;

public interface PromocionService {

    List<Promocion> getByCurso(Long cursoId);

    void guardar(Promocion promocion);

    void eliminar(Long id);
}
