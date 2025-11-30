package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.DetallePedidoBussines;
import com.frankenstein.frankeinstein.Dto.DetallePedidoDto;
import com.frankenstein.frankeinstein.entity.DetallePedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detallepedido")
public class DetallePedidoController {

    private final DetallePedidoBussines detallePedidoBussines;

    @Autowired // Spring handles dependency injection
    public DetallePedidoController(DetallePedidoBussines detallePedidoBussines) {
        this.detallePedidoBussines = detallePedidoBussines;
    }

    @GetMapping
    public ResponseEntity<Page<DetallePedido>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<DetallePedido> detallePedidos = detallePedidoBussines.findAll(page, size);
        return ResponseEntity.ok(detallePedidos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<DetallePedidoDto>> getById(@PathVariable Long id) {
        List<DetallePedidoDto> detallePedido = detallePedidoBussines.getById(id);
        return ResponseEntity.ok(detallePedido);
    }

    @PostMapping
    public ResponseEntity<DetallePedido> create(@RequestBody DetallePedidoDto detallePedidoDto) {
        DetallePedido createdDetalle = detallePedidoBussines.create(detallePedidoDto);
        return new ResponseEntity<>(createdDetalle, HttpStatus.CREATED);
    }


    @PutMapping
    public ResponseEntity<DetallePedido> update(@RequestBody DetallePedidoDto detallePedidoDto) {
        DetallePedido updatedDetalle = detallePedidoBussines.update(detallePedidoDto);
        return ResponseEntity.ok(updatedDetalle);
    }

    @DeleteMapping
    public ResponseEntity<DetallePedidoDto> delete(@RequestBody DetallePedidoDto detallePedidoDto) {
        DetallePedidoDto deletedDto = detallePedidoBussines.delete(detallePedidoDto);
        return ResponseEntity.ok(deletedDto);
    }
}