package com.pattern.hexagonal.adapters.persistence;

import com.pattern.hexagonal.port.out.PessoaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public class PessoaRepositoryImpl implements PessoaRepository {
    private final JpaPessoaRepository jpaPessoaRepository;

    public PessoaRepositoryImpl(JpaPessoaRepository jpaPessoaRepository) {
        this.jpaPessoaRepository = jpaPessoaRepository;
    }

    @Override
    public PessoaEntity salvar(PessoaEntity pessoa) {
        return jpaPessoaRepository.save(pessoa);
    }

    @Override
    public Optional<PessoaEntity> buscarPorId(Long id) {
        return jpaPessoaRepository.findById(id);
    }

    @Override
    public List<PessoaEntity> buscarTodos() {
        return jpaPessoaRepository.findAll();
    }

    @Override
    public void deletar(Long id) {
        jpaPessoaRepository.deleteById(id);
    }
}

