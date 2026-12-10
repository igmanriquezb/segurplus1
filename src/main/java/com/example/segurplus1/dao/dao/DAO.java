package com.example.segurplus1.dao.dao;

import com.example.segurplus1.db.ConexionDB;

import java.sql.*;

/**
 * Clase DAO que aísla y centraliza la comunicación con la base de datos.
 * Las clases DAO específicas deben extender esta clase para reutilizar la lógica de acceso a datos.
 */
public class DAO {

    /**
     * Obtiene la conexión a la base de datos desde ConexionDB.
     */
    protected Connection getConexion() throws SQLException {
        return ConexionDB.getConexion();
    }

    /**
     * Ejecuta una consulta SELECT y devuelve el ResultSet.
     * El llamador debe cerrar el ResultSet (y su Statement) usando cerrar(rs).
     */
    protected ResultSet ejecutarConsulta(String sql, Object... parametros) throws SQLException {
        Connection conexion = getConexion();
        PreparedStatement ps = conexion.prepareStatement(sql);
        cargarParametros(ps, parametros);
        return ps.executeQuery();
    }

    /**
     * Ejecuta una sentencia INSERT, UPDATE o DELETE y devuelve el número de filas afectadas.
     */
    protected int ejecutarActualizacion(String sql, Object... parametros) throws SQLException {
        PreparedStatement ps = null;
        try {
            Connection conexion = getConexion();
            ps = conexion.prepareStatement(sql);
            cargarParametros(ps, parametros);
            return ps.executeUpdate();
        } finally {
            cerrar(ps);
        }
    }

    /**
     * Carga los parámetros en el PreparedStatement.
     */
    private void cargarParametros(PreparedStatement ps, Object... parametros) throws SQLException {
        if (parametros != null) {
            for (int i = 0; i < parametros.length; i++) {
                ps.setObject(i + 1, parametros[i]);
            }
        }
    }

    /**
     * Cierra un ResultSet y su Statement asociado.
     */
    protected void cerrar(ResultSet rs) {
        if (rs != null) {
            try {
                Statement st = rs.getStatement();
                rs.close();
                if (st != null) {
                    st.close();
                }
            } catch (SQLException e) {
                System.err.println("Error al cerrar ResultSet: " + e.getMessage());
            }
        }
    }

    /**
     * Cierra un Statement de forma segura.
     */
    protected void cerrar(Statement st) {
        if (st != null) {
            try {
                st.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar Statement: " + e.getMessage());
            }
        }
    }
}
