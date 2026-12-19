package io.github.dfcreis.springDataJpa.validator;

import io.github.dfcreis.springDataJpa.exeptions.CampoInvalidoExeption;
import io.github.dfcreis.springDataJpa.exeptions.RegistroDuplicadoException;
import io.github.dfcreis.springDataJpa.model.Livro;
import io.github.dfcreis.springDataJpa.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LivroValidator {


    private final LivroRepository repository;
    private static final int ANO_EXIGENTE = 2020;

    public void validar (Livro livro) {
        if (existeLivroIsbn(livro)){
            throw new RegistroDuplicadoException("ISBN ja cadastrada! ");
        }

        if (isPrecoObrigtorio(livro)) {
            throw new CampoInvalidoExeption("campo", "para livros apartir de 2020 o preco e obrigatorio! ");
        }
    }

    private boolean existeLivroIsbn(Livro livro) {

        Optional<Livro> byIsbn = repository.findByIsbn(livro.getIsbn());

        if (livro.getId() == null) {
            return byIsbn.isPresent();
        }

        return byIsbn.map(Livro::getId)
                .stream()
                .anyMatch(id -> !id.equals(livro.getId()));

    }

    private boolean isPrecoObrigtorio(Livro livro) {
        return livro.getPreco() == null &&
                livro.getDataPublicacao().getYear() >= ANO_EXIGENTE;
    }

}
