package com.frankenstein.frankeinstein.Service;

import com.frankenstein.frankeinstein.Repository.QR_MenuRepository;
import com.frankenstein.frankeinstein.Service.Idao.Metodos_globales;
import com.frankenstein.frankeinstein.entity.QR_Menu;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QR_MenuService implements Metodos_globales<QR_Menu, Long> {

    private final QR_MenuRepository qrMenuRepository;

    public QR_MenuService(QR_MenuRepository qrMenuRepository) {
        this.qrMenuRepository = qrMenuRepository;
    }

    @Override
    public Page<QR_Menu> findAll(PageRequest pageable) {
        return qrMenuRepository.findAll(pageable);
    }

    @Override
    public List<QR_Menu> getAll() {
        Optional<List<QR_Menu>> qrMenuOptional = Optional.ofNullable(qrMenuRepository.findAll());
        return qrMenuOptional.orElseThrow(() -> new RuntimeException("No se encontraron menus"));
    }

    @Override
    public QR_Menu getById(Long id) {
        Optional<QR_Menu> qrMenuOptional = qrMenuRepository.findById(id);
        return qrMenuOptional.orElseThrow(() -> new RuntimeException("Menu no encontrado con id: " + id));
    }

    @Transactional
    @Override
    public QR_Menu create(QR_Menu entity) {
        try {
            return qrMenuRepository.save(entity);
        } catch (Exception e) {
            throw new RuntimeException("Error al crear el menu: " + e.getMessage());
        }
    }

    @Transactional
    @Override
    public QR_Menu update(QR_Menu entity) {
        try {
            return qrMenuRepository.save(entity);
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar el menu: " + e.getMessage());
        }
    }

    @Override
    public void delete(Long id) {
        qrMenuRepository.deleteById(id);
    }
}