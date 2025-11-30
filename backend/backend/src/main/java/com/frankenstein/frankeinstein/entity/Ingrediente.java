package com.frankenstein.frankeinstein.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ingredientes")
public class Ingrediente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false)
    private String nombre;
    @Column(name = "cantidadDisponible", nullable = false)
    private String cantidadDisponible;
    @Column(name = "unidadMedida", nullable = false)
    private String unidadmedida;
    @Column(name = "stock", nullable = false)
    private String stock;
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoStock estado;
    @ManyToOne
    @JoinColumn(name = "productoId", nullable = false)
    private Producto producto;
    @ManyToOne
    @JoinColumn(name = "inventario_id", nullable = false)
    private Inventario inventario;
    @ManyToMany(mappedBy = "ingredientes")
    private Set<Producto> productos = new HashSet<>();

}
