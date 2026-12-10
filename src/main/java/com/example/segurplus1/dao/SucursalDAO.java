package com.example.segurplus1.dao;

import com.example.segurplus1.model.Sucursal;

import java.util.List;

public interface SucursalDAO {
    List<com.example.segurplus1.model.Sucursal> obtenerTodas() throws PersistenciaException;
}