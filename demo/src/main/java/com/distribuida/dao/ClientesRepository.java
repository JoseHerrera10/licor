package com.distribuida.dao;

import com.distribuida.model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes,Integer> {
}
