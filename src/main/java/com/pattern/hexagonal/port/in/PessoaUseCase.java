package com.pattern.hexagonal.port.in;

import com.pattern.hexagonal.domain.Pessoa;

import java.util.List;
import java.util.Optional;

public interface PessoaUseCase {
    Pessoa salvar(Pessoa pessoa);

    Optional<Pessoa> buscarPorId(Long id);

    List<Pessoa> buscarTodos();

    Pessoa atualizar(Long id, Pessoa pessoa);

    void deletar(Long id);
}

