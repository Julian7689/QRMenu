package com.frankenstein.frankeinstein.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "inventarios")
public class Inventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha_actualizacion", nullable = false)
    private Date fechaActualizacion;
    @OneToOne
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;
    @OneToMany(mappedBy = "inventario", cascade = CascadeType.ALL)
    private List<Ingrediente> ingredientes;

}
