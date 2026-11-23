package io.github.dfcreis.springDataJpa.controller.dto;

import io.github.dfcreis.springDataJpa.model.Autor;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.UUID;

public record AutorDTO(
        UUID id,
        @NotBlank(message = "Campo Obrigatorio ")
        @Size(min = 2, max = 100, message = "Campo fora do tamanho padrao! ")
        String nome,
        @NotNull(message = "Campo Obrigatorio ")
        @Past(message = "nao pode ser uma data futura!")
        LocalDate dataNascimento,
        @NotBlank(message = "Campo Obrigatorio ")
        String nacionalidade
) {

    public Autor mapearParaAutor(){
        Autor autor = new Autor();

        autor.setNome(this.nome);
        autor.setDataNascimento(this.dataNascimento);
        autor.setNacionalidade(this.nacionalidade);

        return autor;
    }



}
