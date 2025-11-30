package com.frankenstein.frankeinstein.Business;


import com.frankenstein.frankeinstein.Dto.DetallePedidoDto;
import com.frankenstein.frankeinstein.Repository.DetallePedidoRepository;
import com.frankenstein.frankeinstein.Service.DetallesPedidoService;
import com.frankenstein.frankeinstein.entity.DetallePedido;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DetallePedidoBussines {

    private final DetallePedidoRepository detallePedidoRepository;
    private final DetallesPedidoService detallesPedidoService;

    public DetallePedidoBussines(DetallePedidoRepository detallePedidoRepository, DetallesPedidoService detallesPedidoService) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.detallesPedidoService = detallesPedidoService;
    }

    public Page <DetallePedido> findAll(int page, int size) {
        try{
            Page<DetallePedido> detallePedidos = detallePedidoRepository.findAll(org.springframework.data.domain.PageRequest.of(page, size));
            return detallePedidos.map(detallePedido -> detallePedido);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<DetallePedidoDto> getById(Long id)
    {
     try{
         DetallePedido detallePedido = detallesPedidoService.getById(id);
         if(detallePedido == null){
                throw new RuntimeException("DetallePedido not found");
         }
         return List.of(new DetallePedidoDto());
     } catch (Exception e) {
         throw new RuntimeException(e);
     }
    }
    public DetallePedido create(DetallePedidoDto detallePedidoDto) {
        try {
            DetallePedido detallePedido = new DetallePedido();

            detallePedido.setCantidad(detallePedidoDto.getCantidad());
            detallePedido.setPrecioUnitario(detallePedidoDto.getPrecioUnitario());
            detallePedido.setSubtotal(detallePedidoDto.getSubtotal());

            DetallePedido saved = detallePedidoRepository.save(detallePedido);
            return saved;
        } catch (Exception e) {
            throw new RuntimeException("Error creating DetallePedido", e);
        }
    }
    public DetallePedido update(DetallePedidoDto detallePedidoDto)
    {
        if(detallePedidoDto == null || detallePedidoDto.getId() == null){
            throw new RuntimeException("DetallePedido id not found");
        }
        Long id = detallePedidoDto.getId();
        return  detallePedidoRepository.findById(id)
                .map(detallePedido -> {
                    detallePedido.setCantidad(detallePedidoDto.getCantidad());
                    detallePedido.setPrecioUnitario(detallePedidoDto.getPrecioUnitario());
                    detallePedido.setSubtotal(detallePedidoDto.getSubtotal());
                    return detallePedidoRepository.save(detallePedido);
                })
                .orElseThrow(()-> new RuntimeException ("DetallePedido not found"));
    }

    public DetallePedidoDto delete(DetallePedidoDto detallePedidoDto)
    {
        if(detallePedidoDto == null || detallePedidoDto.getId() == null){
            throw new RuntimeException("DetallePedido id not found");
        }
        Long id = detallePedidoDto.getId();
        return detallePedidoRepository.findById(id)
                .map(detallePedido -> {
                    detallePedidoRepository.delete(detallePedido);
                    return detallePedidoDto;
                })
                .orElseThrow(()-> new RuntimeException ("DetallePedido not found"));
    }
}
