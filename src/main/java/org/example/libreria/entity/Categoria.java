package org.example.libreria.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Entity
@Data
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Size(min = 4, max = 20, message = "La categoría debe ser de 4 a 20 carácteres")
    @Column(nullable = false, unique = true)
    private String nombre;

    @NotNull(message = "El codigo no puede ser nulo")
    @Size(min = 3, max = 10, message = "3 a 10 carácteres")
    @Column(nullable = false, unique = true)
    private String codigo;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Libro> libros = new ArrayList<>();
    // Métodos de conveniencia para manejar la relación bidireccional
    public void addLibro(Libro libro) {
        libro.setCategoria(this);

        libros.add(libro);
    }
}