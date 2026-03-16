package com.example.platilla.Model.promocion;

import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Model.influencer.Influencer;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "promocion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Promocion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @ManyToOne
    @JoinColumn(name = "influencer_id")
    private Influencer influencer;

    @NotNull(message = "Debe indicar la remuneración")
    private Double remuneracion;
}
    