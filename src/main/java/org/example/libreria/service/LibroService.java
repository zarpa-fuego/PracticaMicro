package org.example.libreria.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;

import org.example.libreria.dto.LibroDto;
import org.example.libreria.entity.Libro;
import org.example.libreria.mapper.LibroMapper;
import org.example.libreria.repository.CategoriaRepository;
import org.example.libreria.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LibroMapper libroMapper;


    public LibroDto save(LibroDto libroDto) {
        if (libroDto.getCategoriaId() != null) {
            if(!categoriaRepository.existsById(libroDto.getCategoriaId())) {
                throw new EntityNotFoundException("Categoria con ID" + libroDto.getCategoriaId() + " no encontrada");
            }
        }
        Libro libro = libroMapper.libroDTOToLibro(libroDto);
        Libro libroSaved = libroRepository.save(libro);
        return libroMapper.libroToLibroDTO(libroSaved);
    }

    public List<LibroDto> obtenerTodosLosLibros() {
        List<Libro> libros = libroRepository.findAll();
        return libros.stream().map(libroMapper::libroToLibroDTO).collect(Collectors.toList());
    }

    public LibroDto obtenerLibroPorId(Integer id) {
        Optional<Libro> libro = libroRepository.findById(id);
        return libro.map(libroMapper::libroToLibroDTO).orElseThrow(() -> new EntityNotFoundException("Libro con ID" + id + " no encontrada"));
    }

    public LibroDto obtenerLibroPorCodigo(String codigo) {
        Optional<Libro> libro = libroRepository.findByCodigo(codigo);
        return libro.map(libroMapper::libroToLibroDTO).orElseThrow(() -> new EntityNotFoundException("Libro con ID" + codigo + " no encontrada"));
    }

    public List<LibroDto> obtenerLibrosPorCategoria(Integer categoriaId) {
        List<Libro> libros = libroRepository.findByCategoriaId(categoriaId);
        return libros.stream().map(libroMapper::libroToLibroDTO).collect(Collectors.toList());
    }

    public List<LibroDto> obtenerLibrosPorNombre(String titulo) {
        List<Libro> libros = libroRepository.findByTituloContainingIgnoreCase(titulo);
        return libros.stream().map(libroMapper::libroToLibroDTO).collect(Collectors.toList());
    }

    public void eliminarLibro(Integer id) {
        if (!libroRepository.existsById(id)) {
            throw new EntityNotFoundException("Libro no encontrado");
        }
        libroRepository.deleteById(id);
    }
}