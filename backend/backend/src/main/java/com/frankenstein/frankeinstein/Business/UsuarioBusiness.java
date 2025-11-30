package com.frankenstein.frankeinstein.Business;


import com.frankenstein.frankeinstein.Dto.UsuarioDto;
import com.frankenstein.frankeinstein.Repository.RestauranteRepository;
import com.frankenstein.frankeinstein.Repository.UsuarioRepository;
import com.frankenstein.frankeinstein.Service.UsuarioService;
import com.frankenstein.frankeinstein.entity.Restaurante;
import com.frankenstein.frankeinstein.entity.Rol;
import com.frankenstein.frankeinstein.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
public class UsuarioBusiness {

    private final RestauranteRepository restauranteRepository;
    private final UsuarioService usuarioService;
    private final UsuarioRepository usuarioRepository;

    public UsuarioBusiness(
            UsuarioService usuarioService,
            UsuarioRepository usuarioRepository,
            RestauranteRepository restauranteRepository) {

        this.usuarioService = usuarioService;
        this.usuarioRepository = usuarioRepository;
        this.restauranteRepository = restauranteRepository;
    }
    public Page<UsuarioDto> findAll(int page, int size) {
        try {
            PageRequest pageRequest = PageRequest.of(page, size);
            Page<Usuario> userEntityPage = usuarioService.findAll(pageRequest);
            return userEntityPage.map(usuario -> new UsuarioDto());
        } catch (Exception e) {
            throw new RuntimeException("Error fetching users", e);
        }
    }

    public List<UsuarioDto> getById(Long id) {
        try{
            Usuario usuario = usuarioService.getById(id);
            if (usuario == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
            }
            return List.of(new UsuarioDto());
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error fetching user by ID", e);
        }
    }



    public UsuarioDto create(UsuarioDto usuarioDto) {
        try {

            Long restauranteId = usuarioDto.getRestauranteId();

            Restaurante restaurante = restauranteRepository.findById(restauranteId)
                    .orElseThrow(() -> new RuntimeException("Restaurante not found with ID: " + restauranteId));

            Usuario usuario = new Usuario();

            usuario.setNombre(usuarioDto.getNombre());
            usuario.setEmail(usuarioDto.getEmail());
            usuario.setPassword(usuarioDto.getPassword());
            usuario.setEstado(usuarioDto.getEstado());
            usuario.setFechaCreacion(usuarioDto.getFechaCreacion());
            usuario.setRol(Rol.valueOf(usuarioDto.getRol()));

            usuario.setRestaurante(restaurante);

            Usuario savedUsuario = usuarioRepository.save(usuario);

            return convertToDto(savedUsuario);

        } catch (Exception e) {
            throw new RuntimeException("Error creating user: " + e.getMessage(), e);
        }
    }
    public UsuarioDto update(UsuarioDto usuarioDto){
        try{
            Usuario usuario = usuarioService.getById(usuarioDto.getId());
            if(usuario == null){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
            }
            usuario.setNombre(usuarioDto.getNombre());
            usuario.setPassword(usuarioDto.getPassword());
            usuario.setEstado(usuarioDto.getEstado());
            usuario.setFechaCreacion(usuarioDto.getFechaCreacion());
            usuario.setEmail(usuarioDto.getEmail());
            Usuario updated = usuarioRepository.save(usuario);

            UsuarioDto response = new UsuarioDto();
            response.setId(updated.getId());
            response.setNombre(updated.getNombre());
            response.setEmail(updated.getEmail());
            response.setEstado(updated.getEstado());

            return response;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public UsuarioDto delete(Long id){
        try{

            Usuario usuario = usuarioService.getById(id);

            if(usuario == null){
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
            }
            usuarioRepository.delete(usuario);
            
            UsuarioDto dtoBorrado = convertToDto(usuario); // Necesitarías este método.
            return dtoBorrado;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private UsuarioDto convertToDto(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        UsuarioDto dto = new UsuarioDto();

        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        return dto;
    }

}
