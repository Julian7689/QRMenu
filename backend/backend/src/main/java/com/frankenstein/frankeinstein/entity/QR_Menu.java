package com.frankenstein.frankeinstein.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "qr_menus")
public class QR_Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "codigo_qr", nullable = false, length = 255)
    private String codigoQR;
    @Column(name = "mesa_numero", nullable = false)
    private String mesaNumero;
    @Column(name = "activo", nullable = false)
    private Boolean activo;
    @OneToMany
    @JoinColumn(name = "qr_menu_id")
    private java.util.List<Pedido> pedidos;

}
