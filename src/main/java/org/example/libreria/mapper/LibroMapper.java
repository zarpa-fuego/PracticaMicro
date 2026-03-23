package org.example.libreria.mapper;


import org.example.libreria.dto.LibroDto;
import org.example.libreria.entity.Categoria;
import org.example.libreria.entity.Libro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LibroMapper {
    LibroMapper INSTANCE = Mappers.getMapper(LibroMapper.class);

    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "categoria.nombre", target = "categoriaNombre")
    @Mapping(source = "categoria.codigo", target = "categoriaCodigo")
    LibroDto libroToLibroDTO(Libro libro);

    @Mapping(source = "categoriaId", target = "categoria", qualifiedByName = "idToCategoria")
    Libro libroDTOToLibro(LibroDto libroDTO);

    @Named("idToCategoria")
    default Categoria idToCategoria(Integer categoriaId) {
        if (categoriaId == null) {
            return null;
        }
        // Solo crear referencia con el ID para JPA
        Categoria categoria = new Categoria();
        categoria.setId(categoriaId);
        return categoria;
    }
}