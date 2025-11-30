package com.frankenstein.frankeinstein.Repository;

import com.frankenstein.frankeinstein.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
}
