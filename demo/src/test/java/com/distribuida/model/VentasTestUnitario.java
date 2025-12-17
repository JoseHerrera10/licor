package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VentasTestUnitario {


    private Ventas ventas;

    private  Clientes clientes;

    @BeforeEach
    public void setUp(){
        clientes= new Clientes(1,"joss","achig","09983855133","joss@correo.com");
        ventas=new Ventas();

        ventas.setIdVenta(1);
        ventas.setIdCliente(1);
        ventas.setCantidad(100);
        ventas.setFecha(new Date());
        ventas.setTotal(9.00);


        ventas.setIdCliente(clientes.getId_cliente());
    }

    @Test

    public void ventasTestConstructor(){
        assertAll ("Validar Constructor - Ventas",
                ()-> assertEquals (1, ventas.getIdVenta()),
                ()-> assertEquals(1, ventas.getIdCliente()),
                ()-> assertEquals(100,ventas.getCantidad()),
                ()->assertNotNull(ventas.getFecha()),
                ()-> assertEquals(9,ventas.getTotal())



        );
    }

    @Test
    public void VentasTEStToSting(){
        String str =ventas.toString();
        assertAll("Validar to String - productos",
                ()->assertTrue(str.contains("1")),
                ()->assertTrue(str.contains("1")),
                ()->assertTrue(str.contains("100")),
                ()->assertTrue(str.contains("10")),
                ()->assertTrue(str.contains("9"))

        );
    }

    @Test
    public void TestVentasSetters(){

        clientes = new Clientes(1,"joss","achig","09983855133","joss@correo.com");
        ventas =new Ventas();

        clientes.setId_cliente(2);
        clientes.setNombre("joss");
        clientes.setApellido("achig");
        clientes.setTelefono("09983855133");
        clientes.setCorreo("joss@correo.com");


        assertAll("Validar datos clientes- Setters",
                ()-> assertEquals(2,clientes.getId_cliente()),
                ()-> assertEquals("joss",clientes.getNombre()),
                ()-> assertEquals("achig",clientes.getApellido()),
                ()-> assertEquals("09983855133",clientes.getTelefono()),
                ()-> assertEquals("joss@correo.com",clientes.getCorreo())
        );
    }




}
