package io.github.dfcreis.springDataJpa.exeptions;

public class OperacaoNaoPremitidaException extends RuntimeException {

    public OperacaoNaoPremitidaException(String message) {
        super(message);
    }
}
