package org.byronpineda.controller;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.sql.Date;


import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;


import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Cliente;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import org.byronpineda.report.Report;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class ClienteController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Cliente> tablaClientes;
    @FXML private TableColumn colId,colNombre, colApellido, colDireccion, colCorreo,colTelefono,colFecha;
    @FXML private TextField txtNombre,txtApellido, txtTelefono,txtDireccion,txtCorreo,txtId,txtBuscar;
    @FXML private DatePicker dpFecha;
        @FXML private Label labelMensaje;
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Cliente> listaClientes;
    private Main principal;
    private Cliente modeloCliente;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
        tablaClientes.setOnMouseClicked(eventHnadler -> getClineteTextFiel());
        txtNombre.setDisable(true);
        txtApellido.setDisable(true);
        txtTelefono.setDisable(true);
        txtDireccion.setDisable(true);
        txtCorreo.setDisable(true);
        dpFecha.setDisable(true);
    }
    
    public void setFormatoColumnaModelo(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Cliente, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Cliente, String>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory <Cliente, String>("apellido"));
        colTelefono.setCellValueFactory(new PropertyValueFactory <Cliente, String>("telefono"));
        colDireccion.setCellValueFactory(new PropertyValueFactory <Cliente, String>("direccion"));
        colCorreo.setCellValueFactory(new PropertyValueFactory <Cliente, String>("correo"));
        colFecha.setCellValueFactory(new PropertyValueFactory <Cliente, LocalDate>("fechaRegistro"));
    }
    
    public void cargarDatos(){
        listaClientes = FXCollections.observableArrayList(listarCliente());
        tablaClientes.setItems(listaClientes);
        tablaClientes.getSelectionModel().selectFirst();
        getClineteTextFiel();
    }
    
    public void getClineteTextFiel(){
        Cliente clienteSeleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (clienteSeleccionado != null) {
            txtId.setText(String.valueOf(clienteSeleccionado.getId()));
            txtNombre.setText(clienteSeleccionado.getNombre());
            txtApellido.setText(clienteSeleccionado.getApellido());
            txtTelefono.setText(clienteSeleccionado.getTelefono());
            txtDireccion.setText(clienteSeleccionado.getDireccion());
            txtCorreo.setText(clienteSeleccionado.getCorreo());
            dpFecha.setValue(clienteSeleccionado.getFechaRegistro()); 
        }
    }
    
    public ArrayList<Cliente> listarCliente(){
        ArrayList<Cliente> clientes = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarClientes()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                clientes.add(new Cliente(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getString(5),
                    resultado.getString(6),
                    resultado.getDate(7).toLocalDate()));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return clientes;
    }
    private Cliente getModeloCliente(){
        int id;
        if (txtId.getText().isEmpty() || txtId == null) {
            id = 1;
        }else{
            id = Integer.parseInt(txtId.getText());
        }
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();
        String correo = txtCorreo.getText();
        LocalDate fechaRegistro = dpFecha.getValue();
        Cliente cliente = new Cliente(id, nombre,apellido, telefono, direccion, correo,fechaRegistro);
        return cliente;
    }
    
    public boolean agregarCliente(){
        modeloCliente = getModeloCliente();
        try {
            if (validarTelefono(txtTelefono) == true && validarCorreo(txtCorreo) == true) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarCliente(?,?,?,?,?,?)}");
            enunciado.setString(1, modeloCliente.getNombre());
            enunciado.setString(2, modeloCliente.getApellido());
            enunciado.setString(3, modeloCliente.getTelefono());
            enunciado.setString(4, modeloCliente.getDireccion());
            enunciado.setString(5, modeloCliente.getCorreo());
            enunciado.setDate(6, Date.valueOf(modeloCliente.getFechaRegistro()));// date es de sql no es igual != que el date de java util
            enunciado.execute();
            cargarDatos();
            System.out.println("Cliente agregado correctamente");
            labelMensaje.setVisible(false);
            return true;
          } else {
              labelMensaje.setVisible(true);
          }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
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

    
    public void editarCliente(){
        modeloCliente = getModeloCliente();
        try{
            if (validarTelefono(txtTelefono) && validarCorreo(txtCorreo)) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarCliente(?,?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloCliente.getId());
            enunciado.setString(2, modeloCliente.getNombre());
            enunciado.setString(3, modeloCliente.getApellido());
            enunciado.setString(4, modeloCliente.getTelefono());
            enunciado.setString(5, modeloCliente.getDireccion());
            enunciado.setString(6, modeloCliente.getCorreo());
            enunciado.setDate(7, Date.valueOf(modeloCliente.getFechaRegistro()));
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
    
    public void eliminarCliente(){
        modeloCliente = getModeloCliente();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarCliente(?)}");
            enunciado.setInt(1, modeloCliente.getId());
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
        txtDireccion.clear();
        txtCorreo.clear();
        txtTelefono.clear();
        dpFecha.setValue(null);
    }
    
    public void btnRegresarActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    
    @FXML
    private void cambiarNuevoCliente(){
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
                agregarCliente();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarCliente();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            default:
                break;
        } 
    }
    @FXML
    private void cambiarEdicionCliente(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarCliente();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaClientes.getSelectionModel().getSelectedIndex();
        if (indice < listarCliente().size()-1) {
            tablaClientes.getSelectionModel().select(indice+1);
            getClineteTextFiel();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaClientes.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaClientes.getSelectionModel().select(indice-1);
            getClineteTextFiel();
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
        txtDireccion.setDisable(estado);
        txtCorreo.setDisable(estado);
        dpFecha.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtNombre.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaClientes.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Cliente> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Cliente cliente : listaClientes) {
                if (cliente.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(cliente);
                }
            }
            tablaClientes.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaClientes.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaClientes.setItems(FXCollections.observableArrayList(listaClientes));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
        //Map parametros
    private Map<String , Object> parametros;
    //cargador de imputStream
    private InputStream cargarReporte(String urlReporte){
        InputStream reporte = null;
        try{
        reporte = Main.class.getResourceAsStream(urlReporte);
        reporte.getClass().getResource(urlReporte);
        }catch (Exception e){
            System.out.println("Error al cargar Reporte"+urlReporte+e.getMessage());   
           
        }
         return reporte;
    }
    
    @FXML private void imprimirReporte(){
        Connection conexion = Conexion.getInstancia().getConexion();
        parametros = new HashMap<String, Object>();
        
        Integer codigoCliente = 3;
        parametros.put("idCliente", codigoCliente);
        
        Report.generarReporte(conexion, parametros, cargarReporte("/org/byronpineda/report/ClienteCardReport.jasper"));
        Report.mostrarReporte();
    }
}