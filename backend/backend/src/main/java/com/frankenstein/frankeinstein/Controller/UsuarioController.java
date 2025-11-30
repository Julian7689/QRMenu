package com.frankenstein.frankeinstein.Controller;

import com.frankenstein.frankeinstein.Business.UsuarioBusiness;
import com.frankenstein.frankeinstein.Dto.UsuarioDto;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioBusiness usuarioBusiness;

    @GetMapping
    public ResponseEntity<List<UsuarioDto>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size)
    {
        Page<UsuarioDto> usuariosPage = usuarioBusiness.findAll(page, size);
        List<UsuarioDto> usuarios = usuariosPage.getContent();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDto> getById(@PathVariable Long id)
    {
        UsuarioDto usuarioDto = (UsuarioDto) usuarioBusiness.getById(id);
        return ResponseEntity.ok(usuarioDto);
    }
    @PostMapping
    public ResponseEntity<UsuarioDto> create(@RequestBody UsuarioDto usuarioDto)
    {
        UsuarioDto created = usuarioBusiness.create(usuarioDto);
        return ResponseEntity.ok(created);
    }
    @PutMapping
    public ResponseEntity<UsuarioDto> update(@RequestBody UsuarioDto usuarioDto)
    {
        UsuarioDto updated = usuarioBusiness.update(usuarioDto);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usuarioBusiness.delete(id);
        return ResponseEntity.noContent().build();
    }

}
