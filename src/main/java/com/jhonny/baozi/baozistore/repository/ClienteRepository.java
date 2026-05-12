package com.jhonny.baozi.baozistore.repository;

import com.jhonny.baozi.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}