package com.frankenstein.frankeinstein.Service;


import com.frankenstein.frankeinstein.Repository.UsuarioRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService implements Metodos_globales<Usuario,Long> {


    @Autowired
    private final UsuarioRepository usuarioRepository;
    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Page<Usuario> findAll(PageRequest pageable) {
        return usuarioRepository.findAll(pageable);
    }

    @Override
    public List<Usuario> getAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario getById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    @Override
    public Usuario create(Usuario entity) {
        return usuarioRepository.save(entity);
    }

    @Override
    public Usuario update(Usuario entity) {
        return usuarioRepository.save(entity);
    }

    @Override
    public void delete(Long id) {
        usuarioRepository.deleteById(id);
    }
}
