package com.example.platilla.Repository.promocion;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.platilla.Model.promocion.Promocion;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {

    List<Promocion> findByCursoId(Long cursoId);

    List<Promocion> findByInfluencerId(Long influencerId);
}
