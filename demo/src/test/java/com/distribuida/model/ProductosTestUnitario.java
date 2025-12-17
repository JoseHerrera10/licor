package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProductosTestUnitario {

    private Productos productos;
    private  Categorias categorias;

    @BeforeEach
    public void setUp(){
        categorias=new Categorias(1,"red","wisky");
        productos=new Productos();

        productos.setId_producto(1);
        productos.setNombre("blue");
        productos.setMarca("vodka");
        productos.setPrecio(100.00);
        productos.setStock(10);


        productos.setId_categoria(categorias.getId_categoria());
    }

    @Test

    public void productosTestConstructor(){
        assertAll ("Validar Constructor - Productos",
                ()-> assertEquals (1, productos.getId_producto()),
                ()-> assertEquals("blue", productos.getNombre()),
                ()-> assertEquals("vodka",productos.getMarca()),
                ()->assertEquals(100.0,productos.getPrecio()),
                ()-> assertEquals(10,productos.getStock())



        );
    }

    @Test
    public void ProductosTEStToSting(){
        String str =productos.toString();
        assertAll("Validar to String - productos",
                ()->assertTrue(str.contains("1")),
                ()->assertTrue(str.contains("blue")),
                ()->assertTrue(str.contains("vodka")),
                ()->assertTrue(str.contains("100.0")),
                ()->assertTrue(str.contains("10"))

        );
    }

    @Test
    public void TestProductosSetters(){

        categorias = new Categorias(2, "Juegos", "hiervas");
        productos =new Productos();

        categorias.setId_categoria(2);
        categorias.setNombre("juegos");
        categorias.setDescripcion("hiervas");


        assertAll("Validar datos Categorias- Setters",
                ()-> assertEquals(2,categorias.getId_categoria()),
                ()-> assertEquals("juegos",categorias.getNombre()),
                ()-> assertEquals("hiervas",categorias.getDescripcion())
        );
    }




}
