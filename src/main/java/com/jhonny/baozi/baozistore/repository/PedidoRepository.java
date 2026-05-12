package com.jhonny.baozi.baozistore.repository;

import com.jhonny.baozi.baozistore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}