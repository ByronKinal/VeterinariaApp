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
import org.byronpineda.model.Veterinario;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class VeterinarioController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Veterinario> tablaVeterinario;
        @FXML private TableColumn colId,colNombre, colApellido, colEspecialidad,colTelefono, colCorreo,colFecha,colEstado;
    @FXML private TextField txtNombre,txtApellido, txtEspecialidad,txtTelefono,txtCorreo,txtId,txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private RadioButton rbActivo, rbInactivo;
    @FXML private Label labelMensaje;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Veterinario> listaVeterinario;
    private Main principal;
    private Veterinario modeloVeterinario;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
        tablaVeterinario.setOnMouseClicked(eventHnadler -> getVeterinarioTextFiel());
        txtNombre.setDisable(true);
        txtApellido.setDisable(true);
        txtEspecialidad.setDisable(true);
        txtTelefono.setDisable(true);
        txtCorreo.setDisable(true);
        dpFecha.setDisable(true);
        rbActivo.setDisable(true);
        rbInactivo.setDisable(true);
        
     }
    
    public void setFormatoColumnaModelo(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Veterinario, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Veterinario, String>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory <Veterinario, String>("apellido"));
        colEspecialidad.setCellValueFactory(new PropertyValueFactory <Veterinario, String>("especialidad"));
        colTelefono.setCellValueFactory(new PropertyValueFactory <Veterinario, String>("telefono"));
        colCorreo.setCellValueFactory(new PropertyValueFactory <Veterinario, String>("correo"));
        colFecha.setCellValueFactory(new PropertyValueFactory <Veterinario, LocalDate>("fechaIngreso"));
        colEstado.setCellValueFactory(new PropertyValueFactory<Veterinario, String>("estado"));
    }
    
    public void cargarDatos(){
        listaVeterinario = FXCollections.observableArrayList(listarVeterinario());
        tablaVeterinario.setItems(listaVeterinario);
        tablaVeterinario.getSelectionModel().selectFirst();
        getVeterinarioTextFiel();
    }
    
    public void getVeterinarioTextFiel(){
        Veterinario veterinarioSeleccionado = tablaVeterinario.getSelectionModel().getSelectedItem();
        if (veterinarioSeleccionado != null) {
            txtId.setText(String.valueOf(veterinarioSeleccionado.getId()));
            txtNombre.setText(veterinarioSeleccionado.getNombre());
            txtApellido.setText(veterinarioSeleccionado.getApellido());
            txtEspecialidad.setText(veterinarioSeleccionado.getEspecialidad());
            txtTelefono.setText(veterinarioSeleccionado.getTelefono());
            txtCorreo.setText(veterinarioSeleccionado.getCorreo());
            dpFecha.setValue(veterinarioSeleccionado.getFechaIngreso()); 
        if (veterinarioSeleccionado.getEstado().equals("activo")) {
                rbActivo.setSelected(true);
            }else if(veterinarioSeleccionado.getEstado().equals("inactivo")){
                rbInactivo.setSelected(true);
            } 
        }
    }
    
    public ArrayList<Veterinario> listarVeterinario(){
        ArrayList<Veterinario> veterinarios = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarVeterinarios()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                veterinarios.add(new Veterinario(
                    resultado.getInt(1),      
                    resultado.getString(2),   
                    resultado.getString(3),    
                    resultado.getString(4),   
                    resultado.getString(5),   
                    resultado.getString(6),   
                    resultado.getDate(7).toLocalDate(),
                    resultado.getString(8)));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return veterinarios;
    }
    private Veterinario getModeloVeterinario(){
        int id;
        if (txtId.getText().isEmpty() || txtId == null) {
            id = 1;
        }else{
            id = Integer.parseInt(txtId.getText());
        }
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String especialidad = txtEspecialidad.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();
        LocalDate fechaRegistro = dpFecha.getValue();
         String estado = rbActivo.isSelected() ? "activo" : "inactivo";
         Veterinario veterinario = new Veterinario(id, nombre,apellido, especialidad, telefono, correo,fechaRegistro,estado);
        return veterinario;
    }
    
public boolean agregarVeterinario(){
    modeloVeterinario = getModeloVeterinario();
    try {
        if (validarTelefono(txtTelefono) && validarCorreo(txtCorreo)) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarVeterinario(?,?,?,?,?,?,?)}");
            enunciado.setString(1, modeloVeterinario.getNombre());
            enunciado.setString(2, modeloVeterinario.getApellido());
            enunciado.setString(3, modeloVeterinario.getEspecialidad());
            enunciado.setString(4, modeloVeterinario.getTelefono());  // Corregido: telefono va antes
            enunciado.setString(5, modeloVeterinario.getCorreo());
            enunciado.setDate(6, Date.valueOf(modeloVeterinario.getFechaIngreso()));
            enunciado.setString(7, modeloVeterinario.getEstado());
            enunciado.execute();
            cargarDatos();
            System.out.println("Veterinario agregado correctamente");
            labelMensaje.setVisible(false);
            return true;
          } else {
              labelMensaje.setVisible(true);
          }
    } catch (SQLException ex) {
        System.out.println("Error al agregar Veterinario: "+ ex.getMessage());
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

    
    public void editarVeterinario(){
        modeloVeterinario = getModeloVeterinario();
        try{
            if (validarTelefono(txtTelefono) && validarCorreo(txtCorreo)) {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarVeterinario(?,?,?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloVeterinario.getId());
            enunciado.setString(2, modeloVeterinario.getNombre());
            enunciado.setString(3, modeloVeterinario.getApellido());
            enunciado.setString(4, modeloVeterinario.getEspecialidad());
            enunciado.setString(5, modeloVeterinario.getTelefono());
            enunciado.setString(6, modeloVeterinario.getCorreo());
            enunciado.setDate(7, Date.valueOf(modeloVeterinario.getFechaIngreso()));
            enunciado.setString(8, modeloVeterinario.getEstado());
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
    
    public void eliminarVeterinario(){
        modeloVeterinario = getModeloVeterinario();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarVeterinario(?)}");
            enunciado.setInt(1, modeloVeterinario.getId());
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
        txtEspecialidad.clear();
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
                agregarVeterinario();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarVeterinario();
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
            eliminarVeterinario();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaVeterinario.getSelectionModel().getSelectedIndex();
        if (indice < listarVeterinario().size()-1) {
            tablaVeterinario.getSelectionModel().select(indice+1);
            getVeterinarioTextFiel();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaVeterinario.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaVeterinario.getSelectionModel().select(indice-1);
            getVeterinarioTextFiel();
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
        txtEspecialidad.setDisable(estado);
        txtCorreo.setDisable(estado);
        dpFecha.setDisable(estado);
        rbActivo.setDisable(estado);
        rbInactivo.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtNombre.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaVeterinario.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Veterinario> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Veterinario veterinario : listaVeterinario) {
                if (veterinario.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(veterinario);
                }
            }
            tablaVeterinario.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaVeterinario.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaVeterinario.setItems(FXCollections.observableArrayList(listaVeterinario));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}