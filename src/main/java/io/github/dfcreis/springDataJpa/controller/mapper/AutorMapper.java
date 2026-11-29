package io.github.dfcreis.springDataJpa.controller.mapper;

import io.github.dfcreis.springDataJpa.controller.dto.AutorDTO;
import io.github.dfcreis.springDataJpa.model.Autor;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface AutorMapper {


    Autor toEntity (AutorDTO dto);

    AutorDTO toDTO(Autor autor);


}
