package org.example.libreria.service;

import jakarta.validation.Valid;
import org.example.libreria.dto.CategoriaDto;

import java.util.List;

public interface CategoriaService {

    public List<CategoriaDto> findAll();
    public CategoriaDto findById(Integer id);
    public CategoriaDto save(CategoriaDto categoriaDto);
    public void deleteById(Integer id);
    public CategoriaDto update(CategoriaDto categoriaDto);
    List<CategoriaDto> obtenerTodosLasCategorias();
}
