package com.nicolas.exercicio2.repository;

import com.nicolas.exercicio2.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
