package com.example.segurplus1.dao;

import com.example.segurplus1.model.Cliente;
import java.util.List;

public interface ClienteDAO {
    void insertar(Cliente cliente) throws PersistenciaException;
    void actualizar(Cliente cliente) throws PersistenciaException;
    void eliminar(int id) throws PersistenciaException;
    List<Cliente> obtenerTodos() throws PersistenciaException;
}