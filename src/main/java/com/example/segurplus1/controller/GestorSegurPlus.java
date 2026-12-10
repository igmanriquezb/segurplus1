package com.example.segurplus1.controller;

import com.example.segurplus1.model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class GestorSegurPlus {

    public static final int MAX_CLIENTES_POR_SUCURSAL = 50;
    public static final int MAX_SEGUROS_CASA_POR_TITULAR = 1;

    private final List<Cliente> clientes = new ArrayList<>();

    public void validarReglasCliente(Cliente candidato, Cliente ignorarCliente) {
        int clientesSucursal = 0;
        int segurosCasaTitular = 0;

        for (Cliente actual : clientes) {
            if (ignorarCliente != null && actual.getId() == ignorarCliente.getId()) {
                continue;
            }
            if (candidato.getIdSucursal() > 0) {
                if (candidato.getIdSucursal().equals(actual.getIdSucursal())) {
                    clientesSucursal++;
                }
            }
            if (candidato.isSeguroHogarTodo()
                    && actual.isSeguroHogarTodo()
                    && candidato.getNombreTitular().equalsIgnoreCase(actual.getNombreTitular())) {
                segurosCasaTitular++;
            }
        }

        if (candidato.getIdSucursal() != null && clientesSucursal >= MAX_CLIENTES_POR_SUCURSAL) {
            throw new IllegalStateException("Se alcanzó el límite de clientes para la sucursal seleccionada.");
        }
        if (candidato.isSeguroHogarTodo() && segurosCasaTitular >= MAX_SEGUROS_CASA_POR_TITULAR) {
            throw new IllegalStateException("Solo se permite 1 seguro de casa que cubre todo por titular/vivienda.");
        }
    }

    public int obtenerCantidadClientes() {
        return clientes.size();
    }

    public double calcularGanancias() {
        double total = 0.0;
        for (Cliente c : clientes) {
            total += c.calcularPrecioSuscripcion();
        }
        return total;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }
}