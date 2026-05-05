package com.pattern.hexagonal.adapters.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaPessoaRepository extends JpaRepository<PessoaEntity, Long> {}

