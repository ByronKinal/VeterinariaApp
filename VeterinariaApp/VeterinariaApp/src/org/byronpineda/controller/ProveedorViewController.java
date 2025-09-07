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
import org.byronpineda.model.Proveedores;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class ProveedorViewController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Proveedores> tablaProveedor;
    @FXML private TableColumn colId,colNombre, colCorreo,colTelefono,colDireccion;
    @FXML private TextField txtNombre, txtTelefono,txtCorreo,txtId,txtBuscar,txtDireccion;
    @FXML private Label labelMensaje;
    
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Proveedores> listaProveedoreses;
    private Main principal;
    private Proveedores modeloProveedores;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
        tablaProveedor.setOnMouseClicked(eventHnadler -> getProveedoresTextFiel());
        txtNombre.setDisable(true);
        txtDireccion.setDisable(true);
        txtTelefono.setDisable(true);
        txtCorreo.setDisable(true);
    }
    
    public void setFormatoColumnaModelo(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Proveedores, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Proveedores, String>("nombre"));
        colDireccion.setCellValueFactory(new PropertyValueFactory <Proveedores, String>("direccion"));
        colTelefono.setCellValueFactory(new PropertyValueFactory <Proveedores, String>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory <Proveedores, String>("correo"));
        
    }
    
    public void cargarDatos(){
        listaProveedoreses = FXCollections.observableArrayList(listarProveedores());
        tablaProveedor.setItems(listaProveedoreses);
        tablaProveedor.getSelectionModel().selectFirst();
        getProveedoresTextFiel();
    }
    
    public void getProveedoresTextFiel(){
        Proveedores proveedoreSeleccionado = tablaProveedor.getSelectionModel().getSelectedItem();
        if (proveedoreSeleccionado != null) {
            txtId.setText(String.valueOf(proveedoreSeleccionado.getId()));
            txtNombre.setText(proveedoreSeleccionado.getNombre());
            txtDireccion.setText(proveedoreSeleccionado.getDireccion());
            txtTelefono.setText(proveedoreSeleccionado.getTelefono());
            txtCorreo.setText(proveedoreSeleccionado.getCorreo());
        }
    }
    
    public ArrayList<Proveedores> listarProveedores(){
        ArrayList<Proveedores> proveedores = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarProveedores()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                proveedores.add(new Proveedores(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getString(5)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return proveedores;
    }
    private Proveedores getModeloProveedore(){
        int id;
        if (txtId.getText().isEmpty() || txtId == null) {
            id = 1;
        }else{
            id = Integer.parseInt(txtId.getText());
        }
        String nombre = txtNombre.getText();
        String direccion = txtDireccion.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();
        
        Proveedores proveedores = new Proveedores(id, nombre,direccion, telefono, correo);
        return proveedores;
    }
    
    public boolean agregarProveedore(){
        modeloProveedores = getModeloProveedore();
        try {
            if (validarTelefono(txtTelefono) == true && validarCorreo(txtCorreo) == true) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarProveedor(?,?,?,?)}");
            enunciado.setString(1, modeloProveedores.getNombre());
            enunciado.setString(2, modeloProveedores.getDireccion());
            enunciado.setString(3, modeloProveedores.getTelefono());
            enunciado.setString(4, modeloProveedores.getCorreo());
            enunciado.execute();
            cargarDatos();
            System.out.println("Producto agregado correctamente");
            labelMensaje.setVisible(false);
            return true;
          } else {
              labelMensaje.setVisible(true);
          }
        } catch (SQLException ex) {
            System.out.println("Error al agregar proveedores "+ ex.getSQLState());
        }
        return false;
    }
    
            public static boolean validarTelefono(TextField txtTelefono) {
    String telefono = txtTelefono.getText().trim();

        // Verificar si tiene exactamente 8 caracteres y todos son dígitos
        if (telefono.length() == 8) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean validarCorreo(TextField txtCorreo) {
    String correo = txtCorreo.getText().trim();
        if (correo.contains("@")) {
            return true;
        } else {
            return false;
        }
    }

    
    public void editarProveedores(){
        modeloProveedores = getModeloProveedore();
        try{
            if (validarTelefono(txtTelefono) && validarCorreo(txtCorreo)) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarProveedor(?,?,?,?,?)}");
            enunciado.setInt(1, modeloProveedores.getId());
            enunciado.setString(2, modeloProveedores.getNombre());
            enunciado.setString(3, modeloProveedores.getDireccion());
            enunciado.setString(4, modeloProveedores.getTelefono());
            enunciado.setString(5, modeloProveedores.getCorreo());
            enunciado.execute();
            cargarDatos();
             labelMensaje.setVisible(false);
          } else {
              labelMensaje.setVisible(true);
          }
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarProveedores(){
        modeloProveedores = getModeloProveedore();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarProveedor(?)}");
            enunciado.setInt(1, modeloProveedores.getId());
            enunciado.execute();
            cargarDatos();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtNombre.clear();
        txtDireccion.clear();
        txtTelefono.clear();
        txtCorreo.clear();
    }
    
    public void buttonActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    
    @FXML
    private void cambiarNuevoProveedores(){
        if (null != accion) 
        switch (accion) {
            case Ninguna:
                cambiarGuardarEditar();
                accion = Acciones.Agregar;
                limpiarTexto();
                habilitarDeshabilitarNodo();
                break;
            case Agregar:
                System.out.println("Accion de agregar");
                agregarProveedore();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarProveedores();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            default:
                break;
        } 
    }
    @FXML
    private void cambiarEdicionProveedor(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarProveedores();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaProveedor.getSelectionModel().getSelectedIndex();
        if (indice < listarProveedores().size()-1) {
            tablaProveedor.getSelectionModel().select(indice+1);
            getProveedoresTextFiel();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaProveedor.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaProveedor.getSelectionModel().select(indice-1);
            getProveedoresTextFiel();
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
        txtNombre.setDisable(estado);
        txtDireccion.setDisable(estado);
        txtTelefono.setDisable(estado);
        txtCorreo.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtNombre.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaProveedor.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Proveedores> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Proveedores Proveedor : listaProveedoreses) {
                if (Proveedor.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(Proveedor);
                }
            }
            tablaProveedor.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaProveedor.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaProveedor.setItems(FXCollections.observableArrayList(listaProveedoreses));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}