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
import org.byronpineda.model.Compras;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import org.byronpineda.model.Compras;
import org.byronpineda.model.Proveedores;


/**
 * FXML Controller class
 *
 * @author Klopez
 */
public class CompraController implements Initializable {
    
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Compras> tablaCompras;
    @FXML private TableColumn colId, colFechaCompra, colTotal, colDetalle, colIdProveedor;
    @FXML private TextField txtId, txtTotal, txtDetalle, txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Proveedores> cbxProveedor;
    
    private ObservableList<Compras> listaCompras;
    private Main principal;
    private Proveedores proveedores;    
    private Compras modeloCompras;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         cargarProveedorComboBox();
        cargarTablaCompras();
        cargarComprasFormularios();
       
        configurarColumnas();
        tablaCompras.setOnMouseClicked(eventHnadler -> cargarComprasFormularios());
        txtTotal.setDisable(true);
        dpFecha.setDisable(true);
        txtDetalle.setDisable(true);
        cbxProveedor.setDisable(true);
    }
    
    public void configurarColumnas(){
        colId.setCellValueFactory(new PropertyValueFactory<Compras, Integer>("id"));
        colFechaCompra.setCellValueFactory(new PropertyValueFactory<Compras, LocalDate>("fechaCompra"));
        colTotal.setCellValueFactory(new PropertyValueFactory<Compras, Double>("total"));
        colDetalle.setCellValueFactory(new PropertyValueFactory<Compras, String>("detalle"));
        colIdProveedor.setCellValueFactory(new PropertyValueFactory<Compras, Integer>("idProveedor"));    
    }
    
    public void cargarTablaCompras(){
        listaCompras = FXCollections.observableArrayList(listarCompras());
        tablaCompras.setItems(listaCompras);
        tablaCompras.getSelectionModel().selectFirst();
        cargarComprasFormularios();
    }
    
    public void cargarComprasFormularios(){
        Compras comprasSeleccionado = tablaCompras.getSelectionModel().getSelectedItem();
        if(comprasSeleccionado != null){
            txtId.setText(String.valueOf(comprasSeleccionado.getId()));
            dpFecha.setValue(comprasSeleccionado.getFechaCompra());
            txtTotal.setText(String.valueOf(comprasSeleccionado.getTotal()));
            txtDetalle.setText(comprasSeleccionado.getDetalle());
            for (Proveedores proveedor: cbxProveedor.getItems()) {
                if (proveedor.getId()== comprasSeleccionado.getIdProveedor()) {
                    cbxProveedor.setValue(proveedor);
                    break;
                }
            }
        }
    }
    
    private void cargarProveedorComboBox(){
        ObservableList<Proveedores> listaProveedor = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarProveedores()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaProveedor.add(new Proveedores(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5)));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxProveedor.setItems(listaProveedor);
    }
    
    public ArrayList<Compras> listarCompras(){
        ArrayList<Compras> compras = new ArrayList<>();
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarCompras()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                compras.add(new Compras(
                        resultado.getInt(1), 
                        resultado.getDate(2).toLocalDate(), 
                        resultado.getDouble(3),
                        resultado.getString(4),
                        resultado.getInt(5)));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return compras;
    }
    
    private Compras cargarModeloCompras(){
        int id = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Proveedores proveedorSeleccionado = cbxProveedor.getValue();
        
        return new Compras(id, dpFecha.getValue(), 
                Double.parseDouble(txtTotal.getText()),txtDetalle.getText(), 
                proveedorSeleccionado.getId());
    }
    
    public void btnRegresarActionEvent (ActionEvent evento){
        principal.getMenuPrincipalView();
    }
    
     public void agregarCompras(){
        modeloCompras = cargarModeloCompras();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarCompra(?,?,?,?)}");
            enunciado.setDate(1, Date.valueOf(modeloCompras.getFechaCompra()));
            enunciado.setDouble(2, modeloCompras.getTotal());
            enunciado.setString(3, modeloCompras.getDetalle());
            enunciado.setInt(4, modeloCompras.getIdProveedor());
            int registroAgregado = enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Mascota Agregada correctamente");
                cargarTablaCompras();
                tablaCompras.getSelectionModel().selectFirst();
            }
            System.out.println("Cliente agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }
        
    }
    
    public void editarCompras(){
        modeloCompras = cargarModeloCompras();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarCompra(?,?,?,?,?)}");
            enunciado.setInt(1, modeloCompras.getId());
            enunciado.setDate(2, Date.valueOf(modeloCompras.getFechaCompra()));
            enunciado.setDouble(3, modeloCompras.getTotal());
            enunciado.setString(4, modeloCompras.getDetalle());
            enunciado.setInt(5, modeloCompras.getIdProveedor());
            enunciado.execute();
            cargarTablaCompras();
            tablaCompras.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al actualizar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    
    public void eliminarCompras(){
        modeloCompras = cargarModeloCompras();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarCompra(?)}");
            enunciado.setInt(1, modeloCompras.getId());
            enunciado.execute();
            cargarTablaCompras();
            tablaCompras.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al eliminar:"+ e.getMessage());
            e.printStackTrace();                  
        }
    }
    public void limpiarTexto(){
        txtId.clear();
        dpFecha.setValue(null);
        txtTotal.clear();
        txtDetalle.clear();
        cbxProveedor.getSelectionModel().clearSelection();
    }
    
    @FXML
    public void cambiarNuevoCompras(){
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
                    agregarCompras();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                }else {
                    System.out.println("Por favor, llena todos los campos antes de guardar.");
                }
                break;
            case Editar:
                if (validarCampos()) {
                    editarCompras();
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
    private void cambiarEdicionCompras(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarCompras();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
            tablaCompras.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaCompras.getSelectionModel().getSelectedIndex();
        if (indice < listarCompras().size()-1) {
            tablaCompras.getSelectionModel().select(indice+1);
            cargarComprasFormularios();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaCompras.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaCompras.getSelectionModel().select(indice-1);
            cargarComprasFormularios();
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
        dpFecha.setDisable(estado);
        txtTotal.setDisable(estado);
        txtTotal.setDisable(estado);
        txtDetalle.setDisable(estado);
        cbxProveedor.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtTotal.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaCompras.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Compras> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Compras compra : listaCompras) {
                if (String.valueOf(compra.getId()).contains(nombreBuscado)) {
                    resultadoBusqueda.add(compra);
                }
            }
            tablaCompras.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaCompras.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaCompras.setItems(FXCollections.observableArrayList(listaCompras));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
    @FXML
    private boolean validarCampos() {
        if (txtDetalle.getText().isEmpty() ||
            txtTotal.getText().isEmpty() ||
            cbxProveedor.getValue() == null ||
            dpFecha.getValue() == null) {
        
            return false;
        }
        return true;
    }
    
}