package org.example.libreria.mapper;


import org.example.libreria.dto.CategoriaDto;
import org.example.libreria.entity.Categoria;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LibroMapper.class})
public interface CategoriaMapper {
    CategoriaMapper INSTANCE = Mappers.getMapper(CategoriaMapper.class);

    @Mapping(source = "libros", target = "libros")
    CategoriaDto categoriaToCategoriaDto(Categoria categoria);

    @Mapping(source = "libros", target = "libros")
    @Mapping(target = "id", ignore = true)
    Categoria categoriaDtoToCategoria(CategoriaDto categoriaDto);

}