package com.distribuida.model;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "ventas")

public class Ventas {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta")
    private int idVenta;
    @Column(name = "id_producto")
    private int idProducto;
    @Column(name = "id_cliente")
    private int idCliente;
    @Column(name = "cantidad")
    private int cantidad;
    @Column(name = "fecha")
    private Date fecha;
    @Column(name = "total")
    private Double total;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Productos productos;

    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Clientes clientes;

    public Ventas() {
    }

    public Ventas(int idVenta, int idProducto, int idCliente, int cantidad, Date fecha, Double total) {
        this.idVenta = idVenta;
        this.idProducto = idProducto;
        this.idCliente = idCliente;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.total = total;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Ventas{" +
                "idVenta=" + idVenta +
                ", idProducto=" + idProducto +
                ", idCliente=" + idCliente +
                ", cantidad=" + cantidad +
                ", fecha=" + fecha +
                ", total=" + total +
                '}';
    }
}


