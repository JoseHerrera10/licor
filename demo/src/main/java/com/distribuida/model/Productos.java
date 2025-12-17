package com.distribuida.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")

public class Productos {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id_producto")
    private int id_producto;
@Column(name = "nombre")
    private String nombre;
@Column(name = "marca")
    private String marca;
@Column(name = "precio")
    private double precio;
@Column(name = "stock")
    private int stock;
@Column(name = "id_categoria")
    private int id_categoria;

     @ManyToOne
     @JoinColumn(name ="id_categoria" )
     private Categorias categorias;


    public Productos() {
    }

    public Productos(int id_producto, String nombre, String marca, double precio, int stock, int id_categoria) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.marca = marca;
        this.precio = precio;
        this.stock = stock;
        this.id_categoria = id_categoria;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(int id_categoria) {
        this.id_categoria = id_categoria;
    }

    @Override
    public String toString() {
        return "Productos{" +
                "id_producto=" + id_producto +
                ", nombre='" + nombre + '\'' +
                ", marca='" + marca + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                ", id_categoria=" + id_categoria +
                '}';
    }
}





