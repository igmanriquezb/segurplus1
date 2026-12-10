package com.example.segurplus1.model;

public abstract class SegurPlus {

    private int id;
    private String codigo;
    private String nombreTitular;
    private String estado;
    private double precioBase;
    private Integer idSucursal;
    private String nombreSucursal;

    protected SegurPlus(String codigo, String nombreTitular, String estado,
                        double precioBase, Integer idSucursal) {
        setCodigo(codigo);
        setNombreTitular(nombreTitular);
        setEstado(estado);
        setPrecioBase(precioBase);
        this.idSucursal = idSucursal;
    }

    public abstract String getTipo();

    public double calcularPrecioSuscripcion() {
        double factorEstado = 1.00;
        if ("EN_PROCESO".equalsIgnoreCase(estado)) {
            factorEstado = 1.05;
        } else if ("REALIZADO".equalsIgnoreCase(estado)) {
            factorEstado = 1.10;
        }
        return precioBase * factorEstado;
    }

    public static int ordenEstado(String estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        switch (estado.trim().toUpperCase()) {
            case "PENDIENTE":
                return 1;
            case "EN_PROCESO":
                return 2;
            case "REALIZADO":
                return 3;
            default:
                throw new IllegalArgumentException("Estado no válido. Use: PENDIENTE, EN_PROCESO o REALIZADO.");
        }
    }

    public static boolean puedeAvanzarEstado(String estadoActual, String estadoNuevo) {
        return ordenEstado(estadoNuevo) >= ordenEstado(estadoActual);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.trim().matches("^C\\d{1,8}$")) {
            throw new IllegalArgumentException("El código debe tener formato 'C' seguido de número (ej. C1001).");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        if (nombreTitular == null || nombreTitular.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        this.nombreTitular = nombreTitular.trim();
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        ordenEstado(estado);
        this.estado = estado.trim().toUpperCase();
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        }
        this.precioBase = precioBase;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public String getNombreSucursal() {
        return nombreSucursal;
    }

    public void setNombreSucursal(String nombreSucursal) {
        this.nombreSucursal = nombreSucursal;
    }
}