package com.pattern.hexagonal.application;

import com.pattern.hexagonal.adapters.persistence.PessoaEntity;
import com.pattern.hexagonal.domain.Pessoa;
import com.pattern.hexagonal.port.in.PessoaUseCase;
import com.pattern.hexagonal.port.out.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PessoaService implements PessoaUseCase {
    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    private PessoaEntity toEntity(Pessoa pessoa) {
        return new PessoaEntity(pessoa.getId(), pessoa.getNome(), pessoa.getIdade());
    }

    private Pessoa toDomain(PessoaEntity entity) {
        return new Pessoa(entity.getId(), entity.getNome(), entity.getIdade());
    }

    @Override
    public Pessoa salvar(Pessoa pessoa) {
        PessoaEntity entity = pessoaRepository.salvar(toEntity(pessoa));
        return toDomain(entity);
    }

    @Override
    public Optional<Pessoa> buscarPorId(Long id) {
        return pessoaRepository.buscarPorId(id).map(this::toDomain);
    }

    @Override
    public List<Pessoa> buscarTodos() {
        return pessoaRepository.buscarTodos().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public Pessoa atualizar(Long id, Pessoa pessoa) {
        Optional<PessoaEntity> existente = pessoaRepository.buscarPorId(id);
        if (existente.isPresent()) {
            PessoaEntity entity = existente.get();
            entity.setNome(pessoa.getNome());
            entity.setIdade(pessoa.getIdade());
            return toDomain(pessoaRepository.salvar(entity));
        } else {
            throw new RuntimeException("Pessoa não encontrada");
        }
    }

    @Override
    public void deletar(Long id) {
        pessoaRepository.deletar(id);
    }
}

