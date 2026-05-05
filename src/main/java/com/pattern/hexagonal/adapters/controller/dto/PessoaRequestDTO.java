package com.pattern.hexagonal.adapters.controller.dto;

public class PessoaRequestDTO {
    private String nome;
    private Integer idade;

    public PessoaRequestDTO() {}
    public PessoaRequestDTO(String nome, Integer idade) {
        this.nome = nome;
        this.idade = idade;
    }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }
}

