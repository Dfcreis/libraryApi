package io.github.dfcreis.springDataJpa.controller;

import io.github.dfcreis.springDataJpa.controller.dto.AutorDTO;
import io.github.dfcreis.springDataJpa.controller.dto.ErroResposta;
import io.github.dfcreis.springDataJpa.controller.mappers.AutorMapper;
import io.github.dfcreis.springDataJpa.exeptions.OperacaoNaoPremitidaException;
import io.github.dfcreis.springDataJpa.exeptions.RegistroDuplicadoException;
import io.github.dfcreis.springDataJpa.model.Autor;
import io.github.dfcreis.springDataJpa.service.AutorServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/autores")
//http://localhost:8080/autores
@RequiredArgsConstructor
public class AutorController {

    private final AutorServices services;
    private final AutorMapper mapper;



    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid AutorDTO dto) {

        try {
            Autor autor = mapper.toEntity(dto);
            services.salvar(autor);

            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(autor.getId())
                    .toUri();

            return ResponseEntity.created(location).build();
        }
        catch (RegistroDuplicadoException e) {
            ErroResposta conflito = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(conflito.status()).body(conflito);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<AutorDTO> obterDetalhes(@PathVariable("id") String id) {

        UUID idAutor = UUID.fromString(id);

        return services.obterPorId(idAutor).map(autor -> {
            AutorDTO dto = mapper.toDTO(autor);
            return ResponseEntity.ok(dto);
        }).orElseGet( () -> ResponseEntity.notFound().build());


    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> deletarPorId (@PathVariable String id) {
    try {
        UUID idAutor = UUID.fromString(id);
        Optional<Autor> autorOptional = services.obterPorId(idAutor);

        if (autorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        services.deletar(autorOptional.get());

        return ResponseEntity.noContent().build();
    }
    catch (OperacaoNaoPremitidaException e) {
        ErroResposta errorResposta = ErroResposta.respostaPadrao(e.getMessage());
        return ResponseEntity.status(errorResposta.status()).body(errorResposta);
    }

    }


    @GetMapping
    public ResponseEntity<List<AutorDTO>> pesquisar (@RequestParam(value = "nome",required = false) String nome,
                                                             @RequestParam(value = "nacionalidade", required = false) String nacionalidade){

     List<Autor> result = services.pesquisaByExample(nome, nacionalidade);
     List<AutorDTO> list = result.stream()
             .map(mapper::toDTO)
             .collect(Collectors.toList());

     return ResponseEntity.ok(list);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> atualizar(@PathVariable("id") @Valid String id,@RequestBody AutorDTO autorDto) {

        UUID idAutor = UUID.fromString(id);
        Optional<Autor> autorOptional = services.obterPorId(idAutor);

        if (autorOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Autor autor = autorOptional.get();
        autor.setNome(autorDto.nome());
        autor.setNacionalidade(autorDto.nacionalidade());
        autor.setDataNascimento(autorDto.dataNascimento());

        services.atualizar(autor);

        return ResponseEntity.noContent().build();

    }





}
