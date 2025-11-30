package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.PedidoBusiness;
import com.frankenstein.frankeinstein.Dto.PedidoDto;
import com.frankenstein.frankeinstein.entity.EstadoPedido;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoBusiness pedidoBusiness;

    // ✅ Crear pedido desde QR
    @PostMapping("/qr/{qrMenuId}")
    public ResponseEntity<PedidoDto> crearPedidoDesdeQR(@PathVariable Long qrMenuId) {
        try {
            PedidoDto pedido = pedidoBusiness.crearPedidoDesdeQR(qrMenuId);
            return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // ✅ Obtener pedido por ID
    @GetMapping("/{pedidoId}")
    public ResponseEntity<PedidoDto> obtenerPedido(@PathVariable Long pedidoId) {
        try {
            PedidoDto pedido = pedidoBusiness.obtenerPedido(pedidoId);
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Actualizar estado del pedido
    @PatchMapping("/{pedidoId}/estado")
    public ResponseEntity<PedidoDto> actualizarEstado(
            @PathVariable Long pedidoId,
            @RequestParam EstadoPedido estado) {
        try {
            PedidoDto pedido = pedidoBusiness.ActualizarEstadoPedido(pedidoId, estado);
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Actualizar total del pedido
    @PatchMapping("/{pedidoId}/total")
    public ResponseEntity<PedidoDto> actualizarTotal(
            @PathVariable Long pedidoId,
            @RequestParam Double total) {
        try {
            PedidoDto pedido = pedidoBusiness.ActualizarTotalPedido(pedidoId, total);
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Obtener pedidos por mesa
    @GetMapping("/mesa/{mesaNumero}")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosPorMesa(@PathVariable String mesaNumero) {
        try {
            List<PedidoDto> pedidos = pedidoBusiness.obtenerPedidosPorMesa(mesaNumero);
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Obtener pedidos por estado - CORRECTO
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosPorEstado(@PathVariable EstadoPedido estado) {
        try {
            // ✅ Pasar EstadoPedido directamente, NO convertir a String
            List<PedidoDto> pedidos = pedidoBusiness.obtenerPedidosPorEstado(estado);
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Obtener pedidos activos
    @GetMapping("/activos")
    public ResponseEntity<List<PedidoDto>> obtenerPedidosActivos() {
        try {
            List<PedidoDto> pedidos = pedidoBusiness.obtenerPedidosActivos();
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Obtener todos los pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDto>> obtenerTodosPedidos() {
        try {
            List<PedidoDto> pedidos = pedidoBusiness.obtenerTodosPedidos();
            return ResponseEntity.ok(pedidos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Cancelar pedido
    @DeleteMapping("/{pedidoId}")
    public ResponseEntity<PedidoDto> cancelarPedido(@PathVariable Long pedidoId) {
        try {
            PedidoDto pedido = pedidoBusiness.cancelarPedido(pedidoId);
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // ✅ Completar pedido (marcar como entregado)
    @PatchMapping("/{pedidoId}/completar")
    public ResponseEntity<PedidoDto> completarPedido(@PathVariable Long pedidoId) {
        try {
            PedidoDto pedido = pedidoBusiness.completarPedido(pedidoId);
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}