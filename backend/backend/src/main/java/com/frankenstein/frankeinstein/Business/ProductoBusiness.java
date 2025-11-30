package com.frankenstein.frankeinstein.Business;

import com.frankenstein.frankeinstein.Dto.ProductoDto;
import com.frankenstein.frankeinstein.Repository.ProductoRepository;
import com.frankenstein.frankeinstein.Service.ProductoService;
import com.frankenstein.frankeinstein.Service.RestauranteService;
import com.frankenstein.frankeinstein.entity.Producto;
import com.frankenstein.frankeinstein.entity.Restaurante;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductoBusiness {

    private final RestauranteService restauranteService;
    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    public ProductoBusiness(RestauranteService restauranteService, ProductoRepository productoRepository, ProductoService productoService) {
        this.restauranteService = restauranteService;
        this.productoRepository = productoRepository;
        this.productoService = productoService;
    }

    public Page<ProductoDto> findAll(int page, int size) {
        try {
            PageRequest pageRequest = PageRequest.of(page, size);
            Page<Producto> productPage = productoService.findAll(pageRequest);
            return productPage.map(producto -> new ProductoDto(
                    producto.getId(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getPrecio(),
                    producto.getEstado(),
                    producto.getImagenUrl(),
                    producto.getRestaurante().getId()
            ));
        } catch (Exception e) {
            throw new RuntimeException("Error fetching products", e);
        }
    }

    public List<ProductoDto> getById(Long id) {
        try {
            Producto producto = productoService.getById(id);
            if (producto == null) {
                throw new RuntimeException("Product not found");
            }
            return List.of(new ProductoDto(
                    producto.getId(),
                    producto.getNombre(),
                    producto.getDescripcion(),
                    producto.getPrecio(),
                    producto.getEstado(),
                    producto.getImagenUrl(),
                    producto.getRestaurante().getId()
            ));
        } catch (Exception e) {
            throw new RuntimeException("Error fetching product by ID", e);
        }
    }

    public ProductoDto create(ProductoDto productoDto) {
        try {
            Producto producto;

            if (productoDto.getId() != null && productoDto.getId() > 0) {
                producto = productoService.getById(productoDto.getId());
                if (producto == null) {
                    throw new RuntimeException("Producto not found");
                }
            } else {

                producto = new Producto();
                if (productoDto.getRestauranteId() != null) {
                    Restaurante restaurante = restauranteService.getById(productoDto.getRestauranteId());
                    if (restaurante == null) {
                        throw new RuntimeException("Restaurante not found");
                    }
                    producto.setRestaurante(restaurante);
                } else {
                    throw new RuntimeException("restauranteId is required");
                }
            }

            producto.setNombre(productoDto.getNombre());
            producto.setDescripcion(productoDto.getDescripcion());
            producto.setPrecio(productoDto.getPrecio());
            producto.setEstado(productoDto.getEstado());
            producto.setImagenUrl(productoDto.getImagenUrl());

            Producto saved = productoRepository.save(producto);

            return new ProductoDto(
                    saved.getId(),
                    saved.getNombre(),
                    saved.getDescripcion(),
                    saved.getPrecio(),
                    saved.getEstado(),
                    saved.getImagenUrl(),
                    saved.getRestaurante().getId()
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ProductoDto update(ProductoDto productoDto) {
        try {
            Producto producto = productoService.getById(productoDto.getId());
            if (producto == null) {
                throw new RuntimeException("Product not found");
            }
            producto.setNombre(productoDto.getNombre());
            producto.setDescripcion(productoDto.getDescripcion());
            producto.setPrecio(productoDto.getPrecio());
            producto.setEstado(productoDto.getEstado());
            producto.setImagenUrl(productoDto.getImagenUrl());

            Producto update = productoRepository.save(producto);

            return new ProductoDto(
                    update.getId(),
                    update.getNombre(),
                    update.getDescripcion(),
                    update.getPrecio(),
                    update.getEstado(),
                    update.getImagenUrl(),
                    update.getRestaurante().getId()
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(Long id) {
        Producto producto = productoService.getById(id);
        if (producto == null) {
            throw new RuntimeException("Product not found");
        }
        productoRepository.delete(producto);
    }
}