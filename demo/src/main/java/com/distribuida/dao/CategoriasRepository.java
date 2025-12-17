package com.distribuida.dao;

import com.distribuida.model.Categorias;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriasRepository extends JpaRepository<Categorias,Integer> {
}
