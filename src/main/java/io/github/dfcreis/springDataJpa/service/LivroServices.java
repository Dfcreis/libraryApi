package io.github.dfcreis.springDataJpa.service;

import io.github.dfcreis.springDataJpa.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroServices {
    private final LivroRepository repository;



}
