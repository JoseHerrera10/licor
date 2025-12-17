package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CategoriasTestUnitario {

   private Categorias categorias;

    @BeforeEach
    public void setUp(){
        categorias= new Categorias(1,"fuerte","trago_frutas");


    }
    @Test
    public void testCategoriasConstructor() {
        assertAll("Validar datos - Constructor",
                () -> assertEquals(1, categorias.getId_categoria()),
                () -> assertEquals("fuerte", categorias.getNombre()),
                () -> assertEquals("trago_frutas", categorias.getDescripcion())


        );
    }

    @Test
    public void testCatrgoriasSetters(){
        categorias.setId_categoria(1);
        categorias.setNombre("fuete");
        categorias.setDescripcion("trago_frutas");





        assertAll("Validar datos cliente - constructor",
                () -> assertEquals(1, categorias.getId_categoria()) ,
                () -> assertEquals("fuete", categorias.getNombre()) ,
                () -> assertEquals("trago_frutas", categorias.getDescripcion())



        );

    }

    @Test
    public void categoriasTestToString(){
        String str =categorias.toString();
        assertAll("Validar datos client - to String",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue (str.contains("fuerte")),
                () -> assertTrue(str.contains("trago_frutas"))


        );
    }


}
