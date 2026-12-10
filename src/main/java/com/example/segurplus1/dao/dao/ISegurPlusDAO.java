package com.example.segurplus1.dao.dao;

import com.example.segurplus1.model.SegurPlus;

import java.sql.SQLException;
import java.util.List;

/**
 * Interfaz que define las operaciones de acceso a datos para SegurPlus.
 */
public interface ISegurPlusDAO {

    int insertar(SegurPlus segurPlus) throws SQLException;

    List<SegurPlus> listar() throws SQLException;

    SegurPlus buscarPorId(int id) throws SQLException;

    int eliminar(int id) throws SQLException;
}
