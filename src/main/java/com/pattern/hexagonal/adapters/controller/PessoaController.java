package com.pattern.hexagonal.adapters.controller;

import com.pattern.hexagonal.adapters.controller.dto.PessoaRequestDTO;
import com.pattern.hexagonal.adapters.controller.dto.PessoaResponseDTO;
import com.pattern.hexagonal.domain.Pessoa;
import com.pattern.hexagonal.port.in.PessoaUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    private final PessoaUseCase pessoaUseCase;

    public PessoaController(PessoaUseCase pessoaUseCase) {
        this.pessoaUseCase = pessoaUseCase;
    }

    private Pessoa toDomain(PessoaRequestDTO dto) {
        return new Pessoa(null, dto.getNome(), dto.getIdade());
    }
    private PessoaResponseDTO toResponse(Pessoa pessoa) {
        return new PessoaResponseDTO(pessoa.getId(), pessoa.getNome(), pessoa.getIdade());
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> criar(@RequestBody PessoaRequestDTO dto) {
        Pessoa pessoa = pessoaUseCase.salvar(toDomain(dto));
        return ResponseEntity.ok(toResponse(pessoa));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaResponseDTO> buscarPorId(@PathVariable Long id) {
        return pessoaUseCase.buscarPorId(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<PessoaResponseDTO> buscarTodos() {
        return pessoaUseCase.buscarTodos().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PessoaResponseDTO> atualizar(@PathVariable Long id, @RequestBody PessoaRequestDTO dto) {
        try {
            Pessoa pessoa = pessoaUseCase.atualizar(id, toDomain(dto));
            return ResponseEntity.ok(toResponse(pessoa));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pessoaUseCase.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

