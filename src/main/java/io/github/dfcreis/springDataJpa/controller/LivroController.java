package io.github.dfcreis.springDataJpa.controller;

import io.github.dfcreis.springDataJpa.controller.dto.CadastroLivroDTO;
import io.github.dfcreis.springDataJpa.controller.dto.ErroResposta;
import io.github.dfcreis.springDataJpa.controller.mapper.LivroMapper;
import io.github.dfcreis.springDataJpa.exeptions.RegistroDuplicadoException;
import io.github.dfcreis.springDataJpa.model.Livro;
import io.github.dfcreis.springDataJpa.service.LivroServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
public class LivroController implements GenericController {

    private final LivroServices services;
    private final LivroMapper mapper;

    @PostMapping
    public ResponseEntity<Object> salvar (@RequestBody @Valid CadastroLivroDTO dto){

             Livro livro = mapper.toEntity(dto);

             services.salva(livro);
             URI uri = gerarHeaderLocation(livro.getId());


             return ResponseEntity.created(uri).build();

    }

}
