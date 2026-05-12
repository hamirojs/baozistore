package com.jhonny.baozi.baozistore.repository;

import com.jhonny.baozi.baozistore.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}