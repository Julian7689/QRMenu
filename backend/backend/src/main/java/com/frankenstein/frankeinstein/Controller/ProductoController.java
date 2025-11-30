package com.frankenstein.frankeinstein.Controller;


import com.frankenstein.frankeinstein.Business.ProductoBusiness;
import com.frankenstein.frankeinstein.Dto.ProductoDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoBusiness productoBusiness;

    @GetMapping
    public ResponseEntity<List<ProductoDto>> getAllProductos
            (
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "10") int size
            ) {
        Page<ProductoDto> productoPage = productoBusiness.findAll(page,size);
        return ResponseEntity.ok(productoPage.getContent());
    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductoDto> getProductoById(@PathVariable int id)
    {
        List<ProductoDto> productoDtos = productoBusiness.getById((long) id);
        return ResponseEntity.ok(productoDtos.get(0));
    }
    @PostMapping
    public ResponseEntity<ProductoDto> create(@RequestBody ProductoDto productoDto)
    {
        ProductoDto created = productoBusiness.create(productoDto);
        return ResponseEntity.ok(created);
    }
    @PutMapping
    public ResponseEntity<ProductoDto> update(@RequestBody ProductoDto productoDto)
    {
        ProductoDto updated = productoBusiness.create(productoDto);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productoBusiness.delete(id);
        return ResponseEntity.noContent().build();
    }

}
