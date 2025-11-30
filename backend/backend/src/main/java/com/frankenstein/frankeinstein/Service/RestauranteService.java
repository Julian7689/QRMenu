package com.frankenstein.frankeinstein.Service;

import com.frankenstein.frankeinstein.Repository.RestauranteRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.Restaurante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestauranteService implements Metodos_globales<Restaurante, Long> {

    @Autowired
    private final RestauranteRepository restauranteRepository;
    public RestauranteService(RestauranteRepository restauranteRepository) {
        this.restauranteRepository = restauranteRepository;
    }

    @Override
    public Page<Restaurante> findAll(PageRequest pageable) {
        return restauranteRepository.findAll(pageable);
    }

    @Override
    public List<Restaurante> getAll() {
        return restauranteRepository.findAll();
    }

    @Override
    public Restaurante getById(Long aLong) {
        return restauranteRepository.findById(aLong).orElse(null);
    }

    @Override
    public Restaurante create(Restaurante entity) {
        return restauranteRepository.save(entity);
    }

    @Override
    public Restaurante update(Restaurante entity) {
        return restauranteRepository.save(entity);
    }

    @Override
    public void delete(Long aLong) {
        restauranteRepository.deleteById(aLong);
    }
}
