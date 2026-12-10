package com.example.segurplus1.model;

public class Sucursal {

    private int id;
    private String codigoSucursal;
    private String nombre;
    private String ciudad;
    private String telefono;
    private boolean activa;

    public Sucursal(String codigoSucursal, String nombre, String ciudad, String telefono, boolean activa) {
        this.codigoSucursal = codigoSucursal;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.activa = activa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoSucursal() {
        return codigoSucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean isActiva() {
        return activa;
    }

    @Override
    public String toString() {
        return codigoSucursal + " - " + nombre;
    }
}