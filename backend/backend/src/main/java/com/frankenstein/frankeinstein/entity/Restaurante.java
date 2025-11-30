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
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "restaurantes")
public class Restaurante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;
    @Column(name = "telefono", nullable = false, length = 12)
    private String telefono;
    @Column(name = "email", nullable = false, length = 200)
    private String email;
    @Column(name = "logoUrl", nullable = false, length = 255)
    private String logoUrl;
    @Column(name = "fechaCreacion", nullable = false)
    private Date fechaCreacion;
    @Column(name = "estado", nullable = false, columnDefinition = "boolean default true")
    private Boolean estado;
    @OneToMany(mappedBy = "restaurante",cascade = CascadeType.ALL)
    private List<Usuario> usuarios;
    @OneToMany(mappedBy = "restaurante",cascade = CascadeType.ALL)
    private List<Producto> productos;
    @OneToMany(mappedBy = "restaurante",cascade = CascadeType.ALL)
    private List<Pedido> pedidos;
    @OneToOne(mappedBy = "restaurante", cascade = CascadeType.ALL)
    private Inventario inventario;

}
