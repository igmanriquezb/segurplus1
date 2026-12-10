package com.example.segurplus1;

import com.example.segurplus1.dao.SegurPlusDAO;
import com.example.segurplus1.model.SegurPlus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

import java.sql.SQLException;
import java.util.List;

public class HelloController {

    // Pestaña Registro
    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtPrecio;

    @FXML
    private Label lblMensaje;

    // Pestaña Consulta
    @FXML
    private TextField txtBuscarId;

    @FXML
    private TableView<SegurPlus> tablaSegurPlus;

    @FXML
    private TableColumn<SegurPlus, Number> colId;

    @FXML
    private TableColumn<SegurPlus, String> colNombre;

    @FXML
    private TableColumn<SegurPlus, String> colDescripcion;

    @FXML
    private TableColumn<SegurPlus, Number> colPrecio;

    @FXML
    private Label lblConsulta;

    private final SegurPlusDAO dao = new SegurPlusDAO();
    private final ObservableList<SegurPlus> datos = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getId()));
        colNombre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombre()));
        colDescripcion.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDescripcion()));
        colPrecio.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getPrecio()));
        tablaSegurPlus.setItems(datos);
    }

    @FXML
    protected void onGuardar() {
        String nombre = txtNombre.getText();
        String descripcion = txtDescripcion.getText();
        String precioTexto = txtPrecio.getText();

        if (nombre == null || nombre.trim().isEmpty()
                || descripcion == null || descripcion.trim().isEmpty()
                || precioTexto == null || precioTexto.trim().isEmpty()) {
            lblMensaje.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblMensaje.setText("Completa todos los campos.");
            return;
        }

        try {
            double precio = Double.parseDouble(precioTexto.trim());
            SegurPlus segurPlus = new SegurPlus(0, nombre.trim(), descripcion.trim(), precio);
            int filas = dao.insertar(segurPlus);
            if (filas > 0) {
                lblMensaje.setStyle("-fx-text-fill: #2e7d32; -fx-font-size: 13px;");
                lblMensaje.setText("Registro guardado correctamente.");
                onLimpiar();
            } else {
                lblMensaje.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
                lblMensaje.setText("No se pudo guardar el registro.");
            }
        } catch (NumberFormatException e) {
            lblMensaje.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblMensaje.setText("El precio debe ser un número válido.");
        } catch (SQLException e) {
            lblMensaje.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblMensaje.setText("Error de BD: " + e.getMessage());
        }
    }

    @FXML
    protected void onLimpiar() {
        txtNombre.clear();
        txtDescripcion.clear();
        txtPrecio.clear();
    }

    @FXML
    protected void onListar() {
        try {
            List<SegurPlus> lista = dao.listar();
            datos.setAll(lista);
            lblConsulta.setStyle("-fx-text-fill: #444444; -fx-font-size: 13px;");
            lblConsulta.setText("Se cargaron " + lista.size() + " registro(s).");
        } catch (SQLException e) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("Error de BD: " + e.getMessage());
        }
    }

    @FXML
    protected void onBuscar() {
        String idTexto = txtBuscarId.getText();
        if (idTexto == null || idTexto.trim().isEmpty()) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("Ingresa un ID para buscar.");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto.trim());
            SegurPlus resultado = dao.buscarPorId(id);
            datos.clear();
            if (resultado != null) {
                datos.add(resultado);
                lblConsulta.setStyle("-fx-text-fill: #2e7d32; -fx-font-size: 13px;");
                lblConsulta.setText("Registro encontrado.");
            } else {
                lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
                lblConsulta.setText("No se encontró el registro con ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("El ID debe ser un número entero.");
        } catch (SQLException e) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("Error de BD: " + e.getMessage());
        }
    }

    @FXML
    protected void onEliminar() {
        String idTexto = txtBuscarId.getText();
        if (idTexto == null || idTexto.trim().isEmpty()) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("Ingresa un ID para eliminar.");
            return;
        }
        try {
            int id = Integer.parseInt(idTexto.trim());
            int filas = dao.eliminar(id);
            if (filas > 0) {
                datos.removeIf(s -> s.getId() == id);
                lblConsulta.setStyle("-fx-text-fill: #2e7d32; -fx-font-size: 13px;");
                lblConsulta.setText("Registro eliminado correctamente.");
            } else {
                lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
                lblConsulta.setText("No existe un registro con ID " + id + ".");
            }
        } catch (NumberFormatException e) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("El ID debe ser un número entero.");
        } catch (SQLException e) {
            lblConsulta.setStyle("-fx-text-fill: #b23b3b; -fx-font-size: 13px;");
            lblConsulta.setText("Error de BD: " + e.getMessage());
        }
    }
}
