package com.example.segurplus1.dao;

import com.example.segurplus.model.Sucursal;
import java.util.List;

public interface SucursalDAO {
    List<Sucursal> obtenerTodas() throws PersistenciaException;
}