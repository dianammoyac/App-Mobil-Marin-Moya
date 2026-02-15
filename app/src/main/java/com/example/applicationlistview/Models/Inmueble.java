package com.example.applicationlistview.Models;

import java.io.Serializable;

public class Inmueble implements Serializable {

    private final String titulo;
    private final String ciudad;
    private final String precio;
    private final String estatus;
    private final String descripcion;

    public Inmueble(String titulo, String ciudad, String precio, String estatus, String descripcion) {
        this.titulo = titulo;
        this.ciudad = ciudad;
        this.precio = precio;
        this.estatus = estatus;
        this.descripcion = descripcion;
    }

    public String getTitulo() { return titulo; }
    public String getCiudad() { return ciudad; }
    public String getPrecio() { return precio; }
    public String getEstatus() { return estatus; }
    public String getDescripcion() { return descripcion; }
}
