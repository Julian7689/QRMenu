package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.ProductoRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductoService implements Metodos_globales<Producto, Long> {

    @Autowired
    private final ProductoRepository productoRepository;
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public org.springframework.data.domain.Page<Producto> findAll(org.springframework.data.domain.PageRequest pageable) {
        try{
            return productoRepository.findAll(pageable);
        } catch (Exception e){
            throw new RuntimeException("Error al obtener los productos: " + e.getMessage());
        }
    }

    @Override
    public java.util.List<Producto> getAll() {
        return productoRepository.findAll();
    }

    @Override
    public Producto getById(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @Override
    public Producto create(Producto entity) {
        try{
            return productoRepository.save(entity);
        } catch (Exception e){
            throw new RuntimeException("Error al crear el producto: " + e.getMessage());
        }
    }

    @Override
    public Producto update(Producto entity) {
        try{
            return productoRepository.save(entity);
        }catch (Exception e){
            throw new RuntimeException("Error al actualizar el producto: " + e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        productoRepository.deleteById(id);
    }
}
