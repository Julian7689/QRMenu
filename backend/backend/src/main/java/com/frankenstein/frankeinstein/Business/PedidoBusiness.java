package com.frankenstein.frankeinstein.Business;

import com.frankenstein.frankeinstein.Dto.PedidoDto;
import com.frankenstein.frankeinstein.Repository.PedidoRepository;
import com.frankenstein.frankeinstein.Service.PedidoService;
import com.frankenstein.frankeinstein.Service.QR_MenuService;
import com.frankenstein.frankeinstein.entity.EstadoPedido;
import com.frankenstein.frankeinstein.entity.Pedido;
import com.frankenstein.frankeinstein.entity.QR_Menu;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PedidoBusiness {

    private final PedidoService pedidoService;
    private final PedidoRepository pedidoRepository;
    private final QR_MenuService qrMenuService;

    public PedidoBusiness(PedidoService pedidoService, PedidoRepository pedidoRepository, QR_MenuService qrMenuService) {
        this.pedidoService = pedidoService;
        this.pedidoRepository = pedidoRepository;
        this.qrMenuService = qrMenuService;
    }

    public PedidoDto crearPedidoDesdeQR(Long qrMenuId) {
        try {
            QR_Menu qrMenu = qrMenuService.getById(qrMenuId);
            if (!qrMenu.getActivo()) {
                throw new RuntimeException("El codigo QR no esta activo");
            }
            Pedido pedido = new Pedido();
            pedido.setQrMenu(qrMenu);
            pedido.setFecha(new Date());
            pedido.setEstado(EstadoPedido.PREPARACION);
            pedido.setTotal(0.0);

            Pedido pedidoCreado = pedidoService.create(pedido);
            return mapearPedidoADto(pedidoCreado);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public PedidoDto ActualizarEstadoPedido(Long pedidoId, EstadoPedido nuevoEstado) {
        try {
            Pedido pedido = pedidoService.getById(pedidoId);
            pedido.setEstado(nuevoEstado);

            Pedido pedidoActualizado = pedidoService.update(pedido);
            return mapearPedidoADto(pedidoActualizado);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public PedidoDto ActualizarTotalPedido(Long pedidoId, Double nuevoTotal) {
        try {
            Pedido pedido = pedidoService.getById(pedidoId);
            pedido.setTotal(nuevoTotal);

            Pedido pedidoActualizado = pedidoService.update(pedido);
            return mapearPedidoADto(pedidoActualizado);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public List<PedidoDto> obtenerPedidosPorMesa(String mesaNumero) {
        List<Pedido> pedidos = pedidoRepository.findAll().stream()
                .filter(p -> p.getQrMenu() != null && mesaNumero.equals(p.getQrMenu().getMesaNumero()))
                .collect(Collectors.toList());

        return pedidos.stream()
                .map(this::mapearPedidoADto)
                .collect(Collectors.toList());
    }

    // ✅ BUGFIX: Cambiar de String a EstadoPedido
    public List<PedidoDto> obtenerPedidosPorEstado(EstadoPedido estado) {
        List<Pedido> pedidos = pedidoRepository.findAll().stream()
                .filter(p -> p.getEstado() == estado)
                .collect(Collectors.toList());
        return pedidos.stream()
                .map(this::mapearPedidoADto)
                .collect(Collectors.toList());
    }

    // ✅ BUGFIX: Incluir LISTO además de PREPARACION
    public List<PedidoDto> obtenerPedidosActivos() {
        List<Pedido> pedidos = pedidoRepository.findAll().stream()
                .filter(p -> p.getEstado() == EstadoPedido.PREPARACION ||
                        p.getEstado() == EstadoPedido.ENTREGADO)
                .collect(Collectors.toList());

        return pedidos.stream()
                .map(this::mapearPedidoADto)
                .collect(Collectors.toList());
    }

    public PedidoDto cancelarPedido(Long pedidoId) {
        Pedido pedido = pedidoService.getById(pedidoId);

        if (pedido.getEstado() == EstadoPedido.ENTREGADO) {
            throw new RuntimeException("No se puede cancelar un pedido ya entregado");
        }

        pedido.setEstado(EstadoPedido.CANCELADO);
        Pedido pedidoActualizado = pedidoService.update(pedido);
        return mapearPedidoADto(pedidoActualizado);
    }

    public PedidoDto completarPedido(Long pedidoId) {
        Pedido pedido = pedidoService.getById(pedidoId);
        pedido.setEstado(EstadoPedido.ENTREGADO);

        Pedido pedidoActualizado = pedidoService.update(pedido);
        return mapearPedidoADto(pedidoActualizado);
    }

    public PedidoDto obtenerPedido(Long pedidoId) {
        Pedido pedido = pedidoService.getById(pedidoId);
        return mapearPedidoADto(pedido);
    }

    public List<PedidoDto> obtenerTodosPedidos() {
        return pedidoService.getAll().stream()
                .map(this::mapearPedidoADto)
                .collect(Collectors.toList());
    }

    // ✅ Método único de mapeo (eliminé convertirADto)
    private PedidoDto mapearPedidoADto(Pedido pedido) {
        PedidoDto dto = new PedidoDto();
        dto.setId(pedido.getId());
        dto.setFecha(pedido.getFecha());
        dto.setEstado(pedido.getEstado());
        dto.setTotal(pedido.getTotal());
        return dto;
    }
}