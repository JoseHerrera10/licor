package com.distribuida.model;

import org.assertj.core.util.Strings;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ClientesTestUnitario {


    private Clientes clientes;


    @BeforeEach
    public void setUp(){
        clientes= new Clientes(1,"jose","herrera","0998385513","jose@correo.com");

    }
    @Test
    public void testClienteConstructor() {
        assertAll("Validar datos - Constructor",
                () -> assertEquals(1, clientes.getId_cliente()),
                () -> assertEquals("jose", clientes.getNombre()),
                () -> assertEquals("herrera", clientes.getApellido()),
                () -> assertEquals("0998385513", clientes.getTelefono()),
                () -> assertEquals("jose@correo.com", clientes.getCorreo())

        );
    }

    @Test
    public void testClientesSetters(){
        clientes.setId_cliente(2);
        clientes.setNombre("jose2");
        clientes.setApellido("herrera2");
        clientes.setTelefono("09983855132");
        clientes.setCorreo("jose@correo.com2");




        assertAll("Validar datos cliente - constructor",
                () -> assertEquals(2, clientes.getId_cliente()) ,
                () -> assertEquals("jose2", clientes.getNombre()) ,
                () -> assertEquals("herrera2", clientes.getApellido()) ,
                () -> assertEquals("09983855132", clientes.getTelefono()),
                () -> assertEquals("jose@correo.com2", clientes.getCorreo())



        );

    }

    @Test
    public void clienteTestToString(){
        String str =clientes.toString();
        assertAll("Validar datos client - to String",
                () -> assertTrue(str.contains("1")),
                () -> assertTrue (str.contains("jose")),
                () -> assertTrue(str.contains("herrera")),
                () -> assertTrue(str.contains("0998385513")),
                () -> assertTrue(str.contains("jose@correo.com"))


        );
    }




}
