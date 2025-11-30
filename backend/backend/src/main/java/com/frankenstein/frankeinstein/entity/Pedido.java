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
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pedidos")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha", nullable = false)
    private Date fecha;
    @Enumerated(EnumType.STRING)
    @Column(name = "estadoPedido", nullable = false, length = 20)
    private EstadoPedido estado;
    @Column(name = "total", nullable = false)
    private Double total;


    @ManyToMany
    @JoinTable(
            name = "pedidoProducto",
            joinColumns = @JoinColumn(name = "pedidoId"),
            inverseJoinColumns = @JoinColumn(name = "productoId")
    )
    private Set<Producto> productos = new HashSet<>();
    @ManyToOne
    @JoinColumn(name = "qr_menu_id", nullable = false)
    private QR_Menu qrMenu;
    @ManyToOne
    @JoinColumn(name = "restaurante_id", nullable = false)
    private Restaurante restaurante;
}
