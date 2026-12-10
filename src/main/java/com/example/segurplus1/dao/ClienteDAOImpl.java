package com.example.segurplus1.dao;

import com.example.segurplus1.conexion.ConexionBD;
import com.example.segurplus1.model.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO segurplus_registro ("
                + "codigo, tipo, nombre_titular, estado, precio_base, id_sucursal, "
                + "tipo_cobertura, monto_asegurado, cantidad_cargas, es_seguro_hogar_todo"
                + ") VALUES (?, 'CLIENTE', ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, cliente);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {
        String sql = "UPDATE segurplus_registro SET "
                + "codigo = ?, nombre_titular = ?, estado = ?, precio_base = ?, id_sucursal = ?, "
                + "tipo_cobertura = ?, monto_asegurado = ?, cantidad_cargas = ?, es_seguro_hogar_todo = ? "
                + "WHERE id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, cliente);
            ps.setInt(10, cliente.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM segurplus_registro WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT r.*, s.nombre AS nombre_sucursal "
                + "FROM segurplus_registro r "
                + "LEFT JOIN sucursal s ON r.id_sucursal = s.id "
                + "WHERE r.tipo = 'CLIENTE' "
                + "ORDER BY r.id DESC";

        List<Cliente> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int idSucursalRaw = rs.getInt("id_sucursal");
                Integer idSucursal = rs.wasNull() ? null : idSucursalRaw;

                Cliente cliente = new Cliente(
                        rs.getString("codigo"),
                        rs.getString("nombre_titular"),
                        rs.getString("estado"),
                        rs.getDouble("precio_base"),
                        idSucursal,
                        rs.getString("tipo_cobertura"),
                        rs.getDouble("monto_asegurado"),
                        rs.getInt("cantidad_cargas"),
                        rs.getBoolean("es_seguro_hogar_todo")
                );
                cliente.setId(rs.getInt("id"));
                cliente.setNombreSucursal(rs.getString("nombre_sucursal"));
                lista.add(cliente);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al cargar clientes: " + e.getMessage(), e);
        }
        return lista;
    }

    private void cargarParametros(PreparedStatement ps, Cliente cliente) throws SQLException {
        ps.setString(1, cliente.getCodigo());
        ps.setString(2, cliente.getNombreTitular());
        ps.setString(3, cliente.getEstado());
        ps.setDouble(4, cliente.getPrecioBase());

        if (cliente.getIdSucursal() != null) {
            ps.setInt(5, cliente.getIdSucursal());
        } else {
            ps.setNull(5, Types.INTEGER);
        }

        ps.setString(6, cliente.getTipoCobertura());
        ps.setDouble(7, cliente.getMontoAsegurado());
        ps.setInt(8, cliente.getCantidadCargas());
        ps.setBoolean(9, cliente.isSeguroHogarTodo());
    }
}