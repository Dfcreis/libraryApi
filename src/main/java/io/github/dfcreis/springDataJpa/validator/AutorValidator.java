package io.github.dfcreis.springDataJpa.validator;

import io.github.dfcreis.springDataJpa.exeptions.RegistroDuplicadoException;
import io.github.dfcreis.springDataJpa.model.Autor;
import io.github.dfcreis.springDataJpa.repository.AutorRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AutorValidator {

    private AutorRepository repository;

    public AutorValidator(AutorRepository repository) {
        this.repository = repository;
    }

    public void validar(Autor autor) {
        if (existeAutorCadastrado(autor)) {
            throw new RegistroDuplicadoException("Autor ja cadastrado! ");
        }
    }

    private boolean existeAutorCadastrado(Autor autor){
        Optional<Autor> encontrado = repository.findByNomeAndDataNascimentoAndNacionalidade(
                autor.getNome(),
                autor.getDataNascimento(),
                autor.getNacionalidade()
        );

        if (autor.getId() == null) {
            return encontrado.isPresent();
        }

        return autor.getId().equals(encontrado.get().getId()) && encontrado.isPresent();
    }

}
