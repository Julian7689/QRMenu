package com.frankenstein.frankeinstein.Repository;

import com.frankenstein.frankeinstein.entity.QR_Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QR_MenuRepository extends JpaRepository<QR_Menu, Long> {
    List<QR_Menu> findByActivoTrue();

}
