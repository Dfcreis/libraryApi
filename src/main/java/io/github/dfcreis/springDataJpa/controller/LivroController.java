package io.github.dfcreis.springDataJpa.controller;

import io.github.dfcreis.springDataJpa.controller.dto.CadastroLivroDTO;
import io.github.dfcreis.springDataJpa.controller.dto.ErroResposta;
import io.github.dfcreis.springDataJpa.exeptions.RegistroDuplicadoException;
import io.github.dfcreis.springDataJpa.service.LivroServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("livros")
@RequiredArgsConstructor
public class LivroController {

    private final LivroServices services;

    @PostMapping
    public ResponseEntity<Object> salvar (@RequestBody @Valid CadastroLivroDTO dto){
         try{


             return null;
         }
         catch (RegistroDuplicadoException e) {
             ErroResposta erroResposta = ErroResposta.conflito(e.getMessage());
             return ResponseEntity.status(erroResposta.status()).body(erroResposta);
         }
    }

}
