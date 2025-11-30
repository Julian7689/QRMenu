package com.frankenstein.frankeinstein.Business;


import com.frankenstein.frankeinstein.Dto.RestauranteDto;
import com.frankenstein.frankeinstein.Repository.RestauranteRepository;
import com.frankenstein.frankeinstein.Service.RestauranteService;
import com.frankenstein.frankeinstein.entity.Restaurante;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class RestauranteBusinnes {

    private final RestauranteService restauranteService;
    private final RestauranteRepository restauranteRepository;

    public RestauranteBusinnes(RestauranteService restauranteService, RestauranteRepository restauranteRepository) {
        this.restauranteService = restauranteService;
        this.restauranteRepository = restauranteRepository;
    }

    public Page<Restaurante> findAll(int page, int size) {
        try{
            PageRequest pageRequest = PageRequest.of(page, size);
            Page<Restaurante> restaurantes = restauranteService.findAll(pageRequest);
            return restaurantes.map(restaurante -> restaurante);
        }catch (Exception e){
            throw new RuntimeException("Error fetching restaurantes", e);
        }
    }
   public List<Restaurante> getById(Long id) {
        try{
            Restaurante restaurante = restauranteService.getById(id);
            if (restaurante == null) {
                throw new RuntimeException("Restaurante not found");
            }
            return List.of(restaurante);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching restaurante by ID", e);
        }
   }
    public RestauranteDto create(RestauranteDto restauranteDto) {
        try {
            Restaurante restaurante = new Restaurante();

            restaurante.setNombre(restauranteDto.getNombre());
            restaurante.setEmail(restauranteDto.getEmail());
            restaurante.setTelefono(restauranteDto.getTelefono());
            restaurante.setLogoUrl(restauranteDto.getLogoUrl());
            restaurante.setDireccion(restauranteDto.getDireccion());
            restaurante.setEstado(restauranteDto.getEstado());
            restaurante.setFechaCreacion(restauranteDto.getFechaCreacion());

            Restaurante saved = restauranteRepository.save(restaurante);

            return new RestauranteDto(
                    saved.getId(),
                    saved.getNombre(),
                    saved.getTelefono(),
                    saved.getEmail(),
                    saved.getLogoUrl(),
                    saved.getFechaCreacion(),
                    saved.getEstado(),
                    saved.getDireccion()
            );

        } catch (Exception e) {
            throw new RuntimeException("Error creating restaurant", e);
        }
    }
    public RestauranteDto update(RestauranteDto restauranteDto)
    {
        try{
            Restaurante restaurante = restauranteService.getById(restauranteDto.getId());
            if(restaurante == null){
                throw new RuntimeException("Restaurante not found");
            }
            restaurante.setNombre(restauranteDto.getNombre());
            restaurante.setEmail(restauranteDto.getEmail());
            restaurante.setTelefono(restauranteDto.getTelefono());
            restaurante.setLogoUrl(restauranteDto.getLogoUrl());
            restaurante.setDireccion(restauranteDto.getDireccion());
            restaurante.setEstado(restauranteDto.getEstado());
            restaurante.setFechaCreacion(restauranteDto.getFechaCreacion());
            Restaurante updated = restauranteRepository.save(restaurante);

            return new RestauranteDto(
                    updated.getId(),
                    updated.getNombre(),
                    updated.getTelefono(),
                    updated.getEmail(),
                    updated.getLogoUrl(),
                    updated.getFechaCreacion(),
                    updated.getEstado(),
                    updated.getDireccion()
            );
        }
        catch (Exception e) {
            throw new RuntimeException("Error updating restaurant", e);
        }
    }
    public RestauranteDto delete(Long id) {
        try{
            Restaurante restaurante = restauranteService.getById(id);
            if(restaurante == null){
                throw new RuntimeException("Restaurante not found");
            }
            restauranteRepository.delete(restaurante);

            return new RestauranteDto(
                    restaurante.getId(),
                    restaurante.getNombre(),
                    restaurante.getTelefono(),
                    restaurante.getEmail(),
                    restaurante.getLogoUrl(),
                    restaurante.getFechaCreacion(),
                    restaurante.getEstado(),
                    restaurante.getDireccion()
            );
        } catch (Exception e) {
            throw new RuntimeException("Error deleting restaurant", e);
        }
    }

}

