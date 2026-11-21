package io.github.dfcreis.springDataJpa.controller.dto;

public record ErroCampo(
        String campo,
        String erro
) {

}
