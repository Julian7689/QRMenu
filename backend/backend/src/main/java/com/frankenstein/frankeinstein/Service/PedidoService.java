package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.PedidoRepository;
import com.frankenstein.frankeinstein.Repository.QR_MenuRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.EstadoPedido;
import com.frankenstein.frankeinstein.entity.Pedido;
import com.frankenstein.frankeinstein.entity.QR_Menu;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService implements Metodos_globales<Pedido, Long> {
    @Autowired
    private final PedidoRepository pedidoRepository;
    @Autowired
    private final QR_MenuRepository qrMenuRepository;
    public PedidoService(PedidoRepository pedidoRepository, QR_MenuRepository qrMenuRepository) {
        this.pedidoRepository = pedidoRepository;
        this.qrMenuRepository = qrMenuRepository;
    }

    @Override
    public Page<Pedido> findAll(PageRequest pageable) {
        return pedidoRepository.findAll(pageable);
    }

    @Override
    public List<Pedido> getAll() {
        Optional <List<Pedido> > pedidoOptional = Optional.ofNullable(pedidoRepository.findAll());
        return pedidoOptional.orElseThrow(() -> new RuntimeException("No se encontraron pedidos"));
    }

    @Override
    public Pedido getById(Long id) {
        Optional<Pedido> pedidoOptional = pedidoRepository.findById(id);
        return pedidoOptional.orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
    }

    @Transactional
    @Override
    public Pedido create(Pedido entity) {
        try{
            return pedidoRepository.save(entity);
        } catch (Exception e){
            throw new RuntimeException("Error al crear el pedido: " + e.getMessage());

        }
    }
    @Transactional
    @Override
    public Pedido update(Pedido entity) {
        try {
            return pedidoRepository.save(entity);
        }catch (Exception e){
            throw new RuntimeException("Error al actualizar el pedido: " + e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        pedidoRepository.deleteById(id);
    }

    @Transactional
    public Pedido crearPedidoDesdeQR(String codigoQR) {
        Long qrId;
        try {
            qrId = Long.valueOf(codigoQR);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Código QR inválido: no es un id numérico");
        }

        Optional<QR_Menu> opt = qrMenuRepository.findById(qrId);
        if (opt.isEmpty() || !Boolean.TRUE.equals(opt.get().getActivo())) {
            throw new RuntimeException("Código QR inválido o inactivo");
        }

        QR_Menu qrMenu = opt.get();
        Pedido pedido = new Pedido();
        pedido.setQrMenu(qrMenu);
        pedido.setEstado(EstadoPedido.PREPARACION);
        pedido.setTotal(0.0);
        pedido.setFecha(new Date());
        return pedidoRepository.save(pedido);
    }

}
