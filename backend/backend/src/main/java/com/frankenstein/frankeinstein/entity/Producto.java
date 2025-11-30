package com.frankenstein.frankeinstein.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "productos")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "descripcion", nullable = false, length = 255)
    private String descripcion;
    @Column(name = "precio", nullable = false)
    private Double precio;
    @Column(name = "estado", nullable = false, columnDefinition = "boolean default true")
    private Boolean estado;
    @Column(name = "imagenUrl", nullable = false, length = 255)
    private String imagenUrl;
    @ManyToOne
    @JoinColumn(name = "restauranteId", nullable = false)
    private Restaurante restaurante;
    @ManyToMany(mappedBy = "productos")
    private Set<Pedido> pedidos = new HashSet<>();
    @ManyToMany
    @JoinTable(
            name = "producto_ingrediente",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private Set<Ingrediente> ingredientes = new HashSet<>();


}
