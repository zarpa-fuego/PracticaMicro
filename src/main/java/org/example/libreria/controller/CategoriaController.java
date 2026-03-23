package org.example.libreria.controller;
import jakarta.validation.Valid;

import org.example.libreria.dto.CategoriaDto;
import org.example.libreria.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    public CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }
    // Crear nueva venta
    @PostMapping
    public ResponseEntity<CategoriaDto> crearCategoria(@Valid @RequestBody CategoriaDto categoriaDto) {
        System.out.println("Creando Categoria");
        System.out.println("Categoria: " + categoriaDto.getNombre());
        System.out.println("Categoria: " + categoriaDto.getLibros());
        CategoriaDto categoriaCreado = categoriaService.save(categoriaDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaCreado);
    }

    // Obtener todas las ventas
    @GetMapping
    public List<CategoriaDto> ObtenerCategorias() {
        return categoriaService.obtenerTodosLasCategorias();
    }

    // Obtener venta por ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDto> obtenerCategoria(@PathVariable Integer id) {
        CategoriaDto categoria = categoriaService.findById(id);
        return ResponseEntity.ok(categoria);
    }

    // Eliminar venta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Integer id) {
        categoriaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}