package org.byronpineda.controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.sql.Date;


import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;


import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Facturas;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import org.byronpineda.database.Conexion;
import org.byronpineda.model.Facturas;
import org.byronpineda.model.Cliente;
import org.byronpineda.model.Empleados;

/**
 * FXML Controller class
 *
 * @author Klopez
 */

public class FacturaController implements Initializable {
    
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Facturas> tablaFacturas;
    @FXML private TableColumn colId, colFechaEmision, colTotal, colMetodoPago, colIdCliente, colIdEmpleado;
    @FXML private TextField txtId, txtTotal, txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private RadioButton rbEfectivo, rbTarjeta, rbTransferencia;
    @FXML private ComboBox<Cliente> cbxCliente;
    @FXML private ComboBox<Empleados> cbxEmpleado;
    
    private ObservableList<Facturas> listaFactura;
    private Main principal;
    private Cliente cliente;    
    private Empleados empleado;
    private Facturas modeloFactura;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 

    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarClienteComboBox();
        cargarEmpleadoComboBox();
        cargarTablaFacturas();
        cargaFacturasFormularios();
        configurarColumnas();
        tablaFacturas.setOnMouseClicked(eventHnadler -> cargaFacturasFormularios());
        dpFecha.setDisable(true);
        txtTotal.setDisable(true);
        cbxCliente.setDisable(true);
        cbxEmpleado.setDisable(true);
        rbEfectivo.setDisable(true);
        rbTarjeta.setDisable(true);
        rbTransferencia.setDisable(true);
    }    
    
    public void configurarColumnas(){
        colId.setCellValueFactory(new PropertyValueFactory<Facturas, Integer>("id"));
        colFechaEmision.setCellValueFactory(new PropertyValueFactory<Facturas, LocalDate>("fechaEmision"));
        colTotal.setCellValueFactory(new PropertyValueFactory<Facturas, Double>("total"));
        colMetodoPago.setCellValueFactory(new PropertyValueFactory<Facturas, String>("metodoPago"));
        colIdCliente.setCellValueFactory(new PropertyValueFactory<Facturas, Integer>("idCliente"));
        colIdEmpleado.setCellValueFactory(new PropertyValueFactory<Facturas, Integer>("idEmpleado"));
    }
    
    public void cargarTablaFacturas(){
        listaFactura = FXCollections.observableArrayList(listarFactura());
        tablaFacturas.setItems(listaFactura);
        tablaFacturas.getSelectionModel().selectFirst();
        cargaFacturasFormularios();
    }
    
    private void cargaFacturasFormularios(){
        Facturas facturasSeleccionada = tablaFacturas.getSelectionModel().getSelectedItem();
        if(facturasSeleccionada != null){
            txtId.setText(String.valueOf(facturasSeleccionada.getId()));
            dpFecha.setValue(facturasSeleccionada.getFechaEmision());
            txtTotal.setText(String.valueOf(facturasSeleccionada.getTotal()));
            for (Cliente cliente : cbxCliente.getItems()) {
                if (cliente.getId() == facturasSeleccionada.getIdCliente()) {
                    cbxCliente.setValue(cliente);
                    break;
                }
            }
            for (Empleados empleado : cbxEmpleado.getItems()) {
                if (empleado.getId() == facturasSeleccionada.getIdEmpleado()) {
                    cbxEmpleado.setValue(empleado);
                    break;
                }
            }
            if (facturasSeleccionada.getMetodoPago().equalsIgnoreCase("efectivo")) {
                rbEfectivo.setSelected(true);
            }else if (facturasSeleccionada.getMetodoPago().equalsIgnoreCase("tarjeta")) {
                rbTarjeta.setSelected(true);
            }else { 
                rbTransferencia.setSelected(true);
            }
        }
    }
    
    private void cargarClienteComboBox(){
        ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarClientes()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaClientes.add(new Cliente(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getString(6),
                        resultado.getDate(7).toLocalDate()));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxCliente.setItems(listaClientes);
    }
    
    private void cargarEmpleadoComboBox(){
        ObservableList<Empleados> listaEmpleado = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarEmpleados ()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaEmpleado.add(new Empleados(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getString(6)));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxEmpleado.setItems(listaEmpleado);
    }
    
    public ArrayList<Facturas> listarFactura(){
        ArrayList<Facturas> facturas = new ArrayList<>();
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarFacturas()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                facturas.add(new Facturas(
                        resultado.getInt(1), 
                        resultado.getDate(2).toLocalDate(), 
                        resultado.getFloat(3),
                        resultado.getString(4),
                        resultado.getInt(5),
                        resultado.getInt(6)));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
            e.printStackTrace();
        }
        return facturas;
    }
    
    public void btnRegresarActionEvent (ActionEvent evento){
        principal.getMenuPrincipalView();
    }
    
    private Facturas cargarModeloFactura(){
        int id = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Cliente clienteSeleccionado = cbxCliente.getValue();
        Empleados empleadoSeleccionado = cbxEmpleado.getValue();
        String metodoPago = rbEfectivo.isSelected() ? "efectivo" : 
                            rbTarjeta.isSelected() ? "tarjeta" : "transferencia";
        
        return new Facturas(id, dpFecha.getValue(), Double.parseDouble(txtTotal.
            getText()), metodoPago, clienteSeleccionado.getId(), 
            empleadoSeleccionado.getId());
    }
    
    public void agregarFacturas(){
        modeloFactura = cargarModeloFactura();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarFactura(?,?,?,?,?)}");
            enunciado.setDate(1, Date.valueOf(modeloFactura.getFechaEmision()));
            enunciado.setDouble(2, modeloFactura.getTotal());
            enunciado.setString(3, modeloFactura.getMetodoPago());
            enunciado.setInt(4, modeloFactura.getIdCliente());
            enunciado.setInt(5, modeloFactura.getIdEmpleado());
            int registroAgregado = enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Mascota Agregada correctamente");
                cargarTablaFacturas();
                tablaFacturas.getSelectionModel().selectFirst();
            }
            System.out.println("Cliente agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }
        
    }
    
    public void editarFacturas(){
        modeloFactura = cargarModeloFactura();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarFactura(?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloFactura.getId());
            enunciado.setDate(2, Date.valueOf(modeloFactura.getFechaEmision()));
            enunciado.setDouble(3, modeloFactura.getTotal());
            enunciado.setString(4, modeloFactura.getMetodoPago());
            enunciado.setInt(5, modeloFactura.getIdCliente());
            enunciado.setInt(6, modeloFactura.getIdEmpleado());
            enunciado.execute();
            cargarTablaFacturas();
            tablaFacturas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al actualizar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    public void eliminarMascota(){
        modeloFactura = cargarModeloFactura();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarFactura(?)}");
            enunciado.setInt(1, modeloFactura.getId());
            enunciado.execute();
            cargarTablaFacturas();
            tablaFacturas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al eliminar:"+ e.getMessage());
            e.printStackTrace();                  
        }
    }
    public void limpiarTexto(){
        txtId.clear();
        dpFecha.setValue(null);
        txtTotal.clear();
        rbEfectivo.setSelected(false);
        rbTarjeta.setSelected(false);
        rbTransferencia.setSelected(false);
        cbxCliente.getSelectionModel().clearSelection();
        cbxEmpleado.getSelectionModel().clearSelection();
    }
    
    @FXML
    public void cambiarNuevoFactura(){
        if (null != accion) 
            switch (accion) {
            case Ninguna:
                cambiarGuardarEditar();
                accion = Acciones.Agregar;
                limpiarTexto();
                habilitarDeshabilitarNodo();
                break;
            case Agregar:
                if (validarCampos()) {
                    agregarFacturas();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                }else {
                    System.out.println("Por favor, llena todos los campos antes de guardar.");
                }
                break;
            case Editar:
                if (validarCampos()) {
                    editarFacturas();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                } else {
                    System.out.println("Por favor, llena todos los campos antes de editar.");
                }
                break;
            default:
                break;
        }
    }
    
    @FXML
    private void cambiarEdicionFacturas(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarMascota();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
            tablaFacturas.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaFacturas.getSelectionModel().getSelectedIndex();
        if (indice < listarFactura().size()-1) {
            tablaFacturas.getSelectionModel().select(indice+1);
            cargaFacturasFormularios();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaFacturas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaFacturas.getSelectionModel().select(indice-1);
            cargaFacturasFormularios();
        }
    }
    private void cambiarGuardarEditar(){
            btnNuevo.setText("Guardar");
            btnEliminar.setText("Cancelar");
            btnEditar.setDisable(true);
    }
    private void cambiarOriginal(){
            btnNuevo.setText("Nuevo");
            btnEliminar.setText("Eliminar");
            btnEditar.setDisable(false);
            accion = Acciones.Ninguna;
    }
    
    private void cambiarEstado(boolean estado){
        txtTotal.setDisable(estado);
        dpFecha.setDisable(estado);
        cbxCliente.setDisable(estado);
        cbxEmpleado.setDisable(estado);
        rbEfectivo.setDisable(estado);
        rbTarjeta.setDisable(estado);
        rbTransferencia.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtTotal.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaFacturas.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Facturas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Facturas factura : listaFactura) {
                if (String.valueOf(factura.getId()).contains(nombreBuscado)) {
                    resultadoBusqueda.add(factura);
                }
            }
            tablaFacturas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaFacturas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaFacturas.setItems(FXCollections.observableArrayList(listaFactura));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
    @FXML
    private boolean validarCampos() {
        if (txtTotal.getText().isEmpty() ||
            cbxEmpleado.getValue() == null ||
            cbxCliente.getValue() == null ||
            dpFecha.getValue() == null) {
        
            return false;
        }
        return true;
    }
    
}

