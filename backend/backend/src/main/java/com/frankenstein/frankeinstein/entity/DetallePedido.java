package com.frankenstein.frankeinstein.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "detallePedidos")
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;
    @Column(name = "precioUnitario", nullable = false)
    private Double precioUnitario;
    @Column(name = "subtotal", nullable = false)
    private Double subtotal;
    @ManyToOne
    @JoinColumn(name = "pedidoId", nullable = false)
    private Pedido pedido;
    @ManyToOne
    @JoinColumn(name = "productoId", nullable = false)
    private Producto producto;
}
