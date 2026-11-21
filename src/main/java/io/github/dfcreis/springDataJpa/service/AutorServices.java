package io.github.dfcreis.springDataJpa.service;

import io.github.dfcreis.springDataJpa.exeptions.OperacaoNaoPremitidaException;
import io.github.dfcreis.springDataJpa.model.Autor;
import io.github.dfcreis.springDataJpa.repository.AutorRepository;
import io.github.dfcreis.springDataJpa.repository.LivroRepository;
import io.github.dfcreis.springDataJpa.validator.AutorValidator;
import org.springframework.stereotype.Service;

import javax.xml.validation.Validator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AutorServices {

    private final AutorRepository repository;
    private final AutorValidator validator;
    private final LivroRepository livroRepository;

    public AutorServices(AutorRepository repository, AutorValidator validator, LivroRepository livroRepository) {
        this.repository = repository;
        this.validator = validator;
        this.livroRepository = livroRepository;
    }

    public Autor salvar(Autor autor){
        validator.validar(autor);
        return repository.save(autor);
    }

    public void atualizar(Autor autor) {

        if (autor.getId() == null) {
            throw new IllegalArgumentException("Para atualizar e necessario que o autor esteja salvo na base");
        }
        validator.validar(autor);
        repository.save(autor);
    }

    public Optional<Autor> obterPorId(UUID id){
        return repository.findById(id);
    }

    public void deletar(Autor autor){

            if (possuiLivro(autor)) {
                throw new OperacaoNaoPremitidaException("Nao e possivel excluir autores com livro cadastrado! ");
            }
            repository.delete(autor);

    }

    public List<Autor> pesquisa(String nome, String nacionalidade) {

        if (nome != null && nacionalidade != null) {
            return repository.findByNomeAndNacionalidade(nome, nacionalidade);
        }
        if (nome != null){
            return repository.findByNome(nome);
        }
        if (nacionalidade != null) {
            return repository.findByNacionalidade(nacionalidade);
        }

        return repository.findAll();


    }

    public boolean possuiLivro(Autor autor) {
        return livroRepository.existsByAutor(autor);
    }

}
