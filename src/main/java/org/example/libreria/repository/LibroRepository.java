package org.example.libreria.repository;


import org.example.libreria.entity.Categoria;
import org.example.libreria.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


public interface LibroRepository extends JpaRepository<Libro,Integer> {
    // Buscar por código (único)
    Optional<Libro> findByCodigo(String codigo);

    //
    List<Libro> findByCategoria(Categoria categoria);

    // Buscar por ID de categoría
    List<Libro> findByCategoriaId(Integer categoriaId);

    // Buscar por nombre (contiene - ignorando mayúsculas/minúsculas)
    List<Libro> findByTituloContainingIgnoreCase(String titulo);


}