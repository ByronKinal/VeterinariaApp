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
import org.byronpineda.model.Empleados;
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
public class EmpleadoController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Empleados> tablaEmpleados;
    @FXML private TableColumn colId,colNombre, colApellido, colCargo, colCorreo,colTelefono;
    @FXML private TextField txtNombre,txtApellido, txtTelefono,txtCargo,txtCorreo,txtId,txtBuscar;
    @FXML private Label labelMensaje;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Empleados> listaEmpleados;
    private Main principal;
    private Empleados modeloEmpleado;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
        tablaEmpleados.setOnMouseClicked(eventHnadler -> getEmpleadosTextFiel());
        txtNombre.setDisable(true);
        txtApellido.setDisable(true);
        txtTelefono.setDisable(true);
        txtCargo.setDisable(true);
        txtCorreo.setDisable(true);
    }
    
    public void setFormatoColumnaModelo(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Empleados, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Empleados, String>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory <Empleados, String>("apellido"));
        colCargo.setCellValueFactory(new PropertyValueFactory <Empleados, String>("cargo"));
        colTelefono.setCellValueFactory(new PropertyValueFactory <Empleados, String>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory <Empleados, String>("correo"));
        
    }
    
    public void cargarDatos(){
        listaEmpleados = FXCollections.observableArrayList(listarEmpleados());
        tablaEmpleados.setItems(listaEmpleados);
        tablaEmpleados.getSelectionModel().selectFirst();
        getEmpleadosTextFiel();
    }
    
    public void getEmpleadosTextFiel(){
        Empleados EmpleadoSeleccionado = tablaEmpleados.getSelectionModel().getSelectedItem();
        if (EmpleadoSeleccionado != null) {
            txtId.setText(String.valueOf(EmpleadoSeleccionado.getId()));
            txtNombre.setText(EmpleadoSeleccionado.getNombre());
            txtApellido.setText(EmpleadoSeleccionado.getApellido());
            txtCargo.setText(EmpleadoSeleccionado.getCargo());
            txtTelefono.setText(EmpleadoSeleccionado.getTelefono());
            txtCorreo.setText(EmpleadoSeleccionado.getCorreo());
        }
    }
    
    public ArrayList<Empleados> listarEmpleados(){
        ArrayList<Empleados> empleados = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarEmpleados()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                empleados.add(new Empleados(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getString(5),
                    resultado.getString(6)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return empleados;
    }
    private Empleados getModeloEmpleados(){
        int id;
        if (txtId.getText().isEmpty() || txtId == null) {
            id = 1;
        }else{
            id = Integer.parseInt(txtId.getText());
        }
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String telefono = txtTelefono.getText();
        String cargo = txtCargo.getText();
        String correo = txtCorreo.getText();
        
        Empleados empleados = new Empleados(id, nombre,apellido, telefono, cargo, correo);
        return empleados;
    }
    
    public boolean agregarEmpleados(){
        modeloEmpleado = getModeloEmpleados();
        try {
            if (validarTelefono(txtTelefono) == true && validarCorreo(txtCorreo) == true) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarEmpleado(?,?,?,?,?)}");
            enunciado.setString(1, modeloEmpleado.getNombre());
            enunciado.setString(2, modeloEmpleado.getApellido());
            enunciado.setString(3, modeloEmpleado.getTelefono());
            enunciado.setString(4, modeloEmpleado.getCargo());
            enunciado.setString(5, modeloEmpleado.getCorreo());
                enunciado.execute();
                cargarDatos();
                System.out.println("Empleado agregado correctamente");
                labelMensaje.setVisible(false);
                return true;
        } else {
            labelMensaje.setVisible(true);
        }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Empleados "+ ex.getSQLState());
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

    
    public void editarEmpleados(){
        modeloEmpleado = getModeloEmpleados();
        try{
            if (validarTelefono(txtTelefono) && validarCorreo(txtCorreo)) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarEmpleado(?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloEmpleado.getId());
            enunciado.setString(2, modeloEmpleado.getNombre());
            enunciado.setString(3, modeloEmpleado.getApellido());
            enunciado.setString(4, modeloEmpleado.getTelefono());
            enunciado.setString(5, modeloEmpleado.getCargo());
            enunciado.setString(6, modeloEmpleado.getCorreo());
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
    
    public void eliminarEmpleados(){
        modeloEmpleado = getModeloEmpleados();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarEmpleado(?)}");
            enunciado.setInt(1, modeloEmpleado.getId());
            enunciado.execute();
            cargarDatos();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtNombre.clear();
        txtApellido.clear();
        txtCargo.clear();
        txtCorreo.clear();
        txtTelefono.clear();
    }
    
    public void btnRegresarActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    
    @FXML
    private void cambiarNuevoEmpleado(){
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
                agregarEmpleados();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarEmpleados();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            default:
                break;
        } 
    }
    @FXML
    private void cambiarEdicionEmpleado(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarEmpleados();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaEmpleados.getSelectionModel().getSelectedIndex();
        if (indice < listarEmpleados().size()-1) {
            tablaEmpleados.getSelectionModel().select(indice+1);
            getEmpleadosTextFiel();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaEmpleados.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaEmpleados.getSelectionModel().select(indice-1);
            getEmpleadosTextFiel();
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
        txtApellido.setDisable(estado);
        txtTelefono.setDisable(estado);
        txtCargo.setDisable(estado);
        txtCorreo.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtNombre.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaEmpleados.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Empleados> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Empleados empleados : listaEmpleados) {
                if (empleados.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(empleados);
                }
            }
            tablaEmpleados.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaEmpleados.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaEmpleados.setItems(FXCollections.observableArrayList(listaEmpleados));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}