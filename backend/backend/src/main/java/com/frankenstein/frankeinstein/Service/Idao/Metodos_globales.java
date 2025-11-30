package com.frankenstein.frankeinstein.Service.Idao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

public interface Metodos_globales<T, ID>{

    Page<T> findAll(PageRequest pageable);

    List<T> getAll();

    T getById(ID id);

    T create(T entity);

    T update(T entity);

    void delete(ID id);
}
