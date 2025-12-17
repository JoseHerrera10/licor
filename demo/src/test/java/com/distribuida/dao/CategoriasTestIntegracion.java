package com.distribuida.dao;

import com.distribuida.model.Categorias;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ContextConfiguration;
import jakarta.transaction.Transactional;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ContextConfiguration(classes = com.distribuida.demo.LicoreriaApplication.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
@Rollback(true)
public class CategoriasTestIntegracion {

    @Autowired
    private CategoriasRepository categoriasRepository;

    @Test
    public void testCategoriaFindAll() {
        List<Categorias> categorias = categoriasRepository.findAll();

        assertNotNull(categorias, "La lista no debe ser null");
        assertFalse(categorias.isEmpty(), "Debe existir al menos una categoría");

        categorias.forEach(categoria -> {
            System.out.println(categoria);
            assertTrue(categoria.getId_categoria() > 0);
        });
    }

    @Test
    public void testCategoriaFindById() {
        List<Categorias> categorias = categoriasRepository.findAll();
        assertFalse(categorias.isEmpty());

        int id = categorias.get(0).getId_categoria();

        Optional<Categorias> categoria = categoriasRepository.findById(id);

        assertTrue(categoria.isPresent(), "La categoría debe existir");
        assertEquals(id, categoria.get().getId_categoria());
    }

    @Test
    public void testGuardarCategoria() {
        Categorias categoria = new Categorias();
        categoria.setNombre("Test Categoria");
        categoria.setDescripcion("Categoria creada desde test");

        Categorias guardada = categoriasRepository.save(categoria);

        assertNotNull(guardada);
        assertTrue(guardada.getId_categoria() > 0);
    }

    @Test
    public void testActualizarCategoria() {
        Categorias categoria = new Categorias();
        categoria.setNombre("Original");
        categoria.setDescripcion("Descripcion original");

        Categorias guardada = categoriasRepository.save(categoria);

        guardada.setNombre("Actualizada");
        Categorias actualizada = categoriasRepository.save(guardada);

        assertEquals("Actualizada", actualizada.getNombre());
    }

    @Test
    public void testEliminarCategoria() {
        Categorias categoria = new Categorias();
        categoria.setNombre("Eliminar");
        categoria.setDescripcion("Categoria a eliminar");

        Categorias guardada = categoriasRepository.save(categoria);
        int id = guardada.getId_categoria();

        categoriasRepository.deleteById(id);

        Optional<Categorias> eliminada = categoriasRepository.findById(id);
        assertFalse(eliminada.isPresent());
    }
}

