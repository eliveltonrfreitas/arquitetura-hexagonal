package com.pattern.hexagonal.port.out;

import com.pattern.hexagonal.adapters.persistence.PessoaEntity;

import java.util.List;
import java.util.Optional;

public interface PessoaRepository {
    PessoaEntity salvar(PessoaEntity pessoa);
    Optional<PessoaEntity> buscarPorId(Long id);
    List<PessoaEntity> buscarTodos();
    void deletar(Long id);
}


