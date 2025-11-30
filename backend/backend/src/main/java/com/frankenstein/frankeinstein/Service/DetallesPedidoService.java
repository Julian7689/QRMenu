package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.DetallePedidoRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.DetallePedido;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DetallesPedidoService implements Metodos_globales<DetallePedido, Long> {

    private final DetallePedidoRepository detallePedidoRepository;

    public DetallesPedidoService(DetallePedidoRepository detallePedidoRepository) {
        this.detallePedidoRepository = detallePedidoRepository;
    }

    @Override
    public Page<DetallePedido> findAll(PageRequest pageable) {
        return detallePedidoRepository.findAll(pageable) ;
    }

    @Override
    public List<DetallePedido> getAll() {
        return detallePedidoRepository.findAll() ;
    }

    @Override
    public DetallePedido getById(Long id) {
        Optional<DetallePedido> detallePedido = detallePedidoRepository.findById(id) ;
        return detallePedido.orElse(null);
    }

    @Transactional
    @Override
    public DetallePedido create(DetallePedido entity) {
        if (entity.getId() != null && detallePedidoRepository.existsById(entity.getId())) {
            throw new IllegalArgumentException("el pedido ya existe " + entity.getId() + " ya existe.");
        }
        return detallePedidoRepository.save(entity);
    }
    @Transactional
    @Override
    public DetallePedido update(DetallePedido entity) {
        if(entity.getId() != null && detallePedidoRepository.existsById(entity.getId())) {
            throw new IllegalArgumentException("No se puede actualizar tu pedido que no existe o sin ID.");
        }
        return detallePedidoRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        detallePedidoRepository.deleteById(id);
    }
}
