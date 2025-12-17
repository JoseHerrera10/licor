package com.distribuida.dao;

import com.distribuida.model.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentasRepository extends JpaRepository<Ventas,Integer> {
}
