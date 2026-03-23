package org.example.libreria.service;


import org.example.libreria.dto.CategoriaDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    @Override
    public List<CategoriaDto> findAll() {
        return List.of();
    }

    @Override
    public CategoriaDto findById(Integer id) {
        return null;
    }

    @Override
    public CategoriaDto save(CategoriaDto categoriaDto) {
        return null;
    }

    @Override
    public void deleteById(Integer id) {

    }

    @Override
    public CategoriaDto update(CategoriaDto categoriaDto) {
        return null;
    }

    @Override
    public List<CategoriaDto> obtenerTodosLasCategorias() {
        return List.of();
    }
}