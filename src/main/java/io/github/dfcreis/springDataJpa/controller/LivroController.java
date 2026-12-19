package io.github.dfcreis.springDataJpa.controller;

import io.github.dfcreis.springDataJpa.controller.dto.CadastroLivroDTO;
import io.github.dfcreis.springDataJpa.controller.dto.ResultadoPesquisaLivroDTO;
import io.github.dfcreis.springDataJpa.controller.mapper.LivroMapper;
import io.github.dfcreis.springDataJpa.model.GeneroLivro;
import io.github.dfcreis.springDataJpa.model.Livro;
import io.github.dfcreis.springDataJpa.service.LivroServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
public class LivroController implements GenericController {

    private final LivroServices services;
    private final LivroMapper mapper;

    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid CadastroLivroDTO dto) {

        Livro livro = mapper.toEntity(dto);

        services.salva(livro);
        URI uri = gerarHeaderLocation(livro.getId());


        return ResponseEntity.created(uri).build();

    }

    @GetMapping("{id}")
    public ResponseEntity<ResultadoPesquisaLivroDTO> obterDetalhes(@PathVariable("id") String id) {
        return services.obterPorId(UUID.fromString(id)).map(livro -> {
            var dto = mapper.toDTO(livro);
            return ResponseEntity.ok(dto);
        }).orElseGet(() -> ResponseEntity.notFound().build());

    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> deletar(@PathVariable("id") String id) {

        return services.obterPorId(UUID.fromString(id))
                .map(livro -> {
                    services.deletar(livro);
                    return ResponseEntity.noContent().build();
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<ResultadoPesquisaLivroDTO>> pesquisa(

            @RequestParam(value = "isbn", required = false)
            String isbn,

            @RequestParam(value = "titulo", required = false)
            String titulo,

            @RequestParam(value = "nomeAutor", required = false)
            String nomeAutor,

            @RequestParam(value = "genero", required = false)
            GeneroLivro genero,

            @RequestParam(value = "anoPublicacao", required = false)
            Integer anoPublicacao,

            @RequestParam(value = "pagina", defaultValue = "0")
            Integer pagina,

            @RequestParam(value = "tamanho-pagina", defaultValue = "10")
            Integer tamanhoPagina

    ) {

        Page<Livro> paginaResultado = services.pesquisa(
                isbn,
                titulo,
                nomeAutor,
                genero,
                anoPublicacao,
                pagina,
                tamanhoPagina
        );

        Page<ResultadoPesquisaLivroDTO> resultado =
                paginaResultado.map(mapper::toDTO);

        return ResponseEntity.ok(resultado);
    }

    @PutMapping
    public ResponseEntity<Object> atualizar(@PathVariable("id") String id, @RequestBody @Valid CadastroLivroDTO dto) {

        return services.obterPorId(UUID.fromString(id))
                .map(livro -> {

                    Livro entity = mapper.toEntity(dto);

                    livro.setDataPublicacao(entity.getDataPublicacao());
                    livro.setIsbn(entity.getIsbn());
                    livro.setPreco(entity.getPreco());
                    livro.setGenero(entity.getGenero());
                    livro.setTitulo(entity.getTitulo());
                    livro.setAutor(entity.getAutor());

                    services.atualizar(livro);

                    return ResponseEntity.noContent().build();

                }).orElseGet(() -> ResponseEntity.notFound().build());
    }


}
