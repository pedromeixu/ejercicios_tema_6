package com.example.platilla.Model.influencer;

import java.util.List;

import com.example.platilla.Model.promocion.Promocion;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@Entity
@Table(name = "influencer")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Influencer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El nombre de usuario no puede estar vacío")
    private String usernameInstagram;

    @OneToMany(mappedBy = "influencer", cascade = CascadeType.ALL)
    private List<Promocion> promociones;
}
