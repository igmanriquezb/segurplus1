package com.example.segurplus1.dao;

import com.example.segurplus1.conexion.ConexionBD;
import com.example.segurplus1.model.Sucursal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SucursalDAOImpl implements SucursalDAO {

    @Override
    public List<Sucursal> obtenerTodas() throws PersistenciaException {
        String sql = "SELECT id, codigo_sucursal, nombre, ciudad, telefono, activa FROM sucursal ORDER BY nombre ASC";
        List<Sucursal> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Sucursal s = new Sucursal(
                        rs.getString("codigo_sucursal"),
                        rs.getString("nombre"),
                        rs.getString("ciudad"),
                        rs.getString("telefono"),
                        rs.getBoolean("activa")
                );
                s.setId(rs.getInt("id"));
                lista.add(s);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar sucursales: " + e.getMessage(), e);
        }
        return lista;
    }
}