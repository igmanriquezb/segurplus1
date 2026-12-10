package com.example.segurplus1.dao.dao;

import com.example.segurplus1.model.SegurPlus;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO específico para la entidad SegurPlus.
 * Hereda de DAO para usar la comunicación centralizada con la base de datos.
 */
public class SegurPlusDAO extends DAO implements ISegurPlusDAO {

    @Override
    public int insertar(SegurPlus segurPlus) throws SQLException {
        String sql = "INSERT INTO segurplus (nombre, descripcion, precio) VALUES (?, ?, ?)";
        return ejecutarActualizacion(sql,
                segurPlus.getNombre(),
                segurPlus.getDescripcion(),
                segurPlus.getPrecio());
    }

    @Override
    public List<SegurPlus> listar() throws SQLException {
        String sql = "SELECT id, nombre, descripcion, precio FROM segurplus";
        ResultSet rs = null;
        List<SegurPlus> lista = new ArrayList<SegurPlus>();
        try {
            rs = ejecutarConsulta(sql);
            while (rs.next()) {
                lista.add(mapear(rs));
            }
            return lista;
        } finally {
            cerrar(rs);
        }
    }

    @Override
    public SegurPlus buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombre, descripcion, precio FROM segurplus WHERE id = ?";
        ResultSet rs = null;
        try {
            rs = ejecutarConsulta(sql, id);
            if (rs.next()) {
                return mapear(rs);
            }
            return null;
        } finally {
            cerrar(rs);
        }
    }

    @Override
    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM segurplus WHERE id = ?";
        return ejecutarActualizacion(sql, id);
    }

    private SegurPlus mapear(ResultSet rs) throws SQLException {
        return new SegurPlus(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getDouble("precio")
        );
    }
}
