package org.byronpineda.controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.sql.Date;
import java.sql.Time;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalTime;


import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Citas;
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
import javafx.scene.control.ToggleGroup;
import org.byronpineda.model.Mascotas;
import org.byronpineda.model.Veterinario;


/**
 * FXML Controller class
 *
 * @author Klopez
 */
public class CitaController implements Initializable {
    
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Citas> tablaCitas;
    @FXML private TableColumn colID, colFechaCita, colHora, colMotivo, colIDMascota, colIDVeterinario, colEstado;
    @FXML private TextField txtId, txtHora, txtMotivo, txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private RadioButton rbPendiente, rbConfirmada, rbCancelada;
    @FXML private ComboBox<Veterinario> cbxVeterinario;
    @FXML private ComboBox<Mascotas> cbxMascota;
    @FXML private ToggleGroup estadoCita;
    
    private ObservableList<Citas> listaCita;
    private Main principal;
    private Veterinario veterinario;   
    private Mascotas mascota;
    private Citas modeloCita;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarMascotasComboBox();
        cargarVeterinarioComboBox();
        cargarTablaCitas();
        cargarCitasFormularios();
        
        configurarColumnas();
        tablaCitas.setOnMouseClicked(eventHnadler -> cargarCitasFormularios());
        dpFecha.setDisable(true);
        txtHora.setDisable(true);
        txtMotivo.setDisable(true);
        cbxVeterinario.setDisable(true);
        cbxMascota.setDisable(true);
        rbCancelada.setDisable(true);
        rbConfirmada.setDisable(true);
        rbPendiente.setDisable(true);
    }    
    private void configurarColumnas(){
        colID.setCellValueFactory(new PropertyValueFactory<Citas, Integer>("id"));
        colFechaCita.setCellValueFactory(new PropertyValueFactory<Citas, LocalDate>("fechaCita"));
        colHora.setCellValueFactory(new PropertyValueFactory<Citas, LocalTime>("hora"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<Citas, String>("motivo"));
        colIDMascota.setCellValueFactory(new PropertyValueFactory<Citas, Integer>("idMascota"));
        colIDVeterinario.setCellValueFactory(new PropertyValueFactory<Citas, Integer>("idVeterinario"));
        colEstado.setCellValueFactory(new PropertyValueFactory<Citas, String>("estado"));
   
    }
    
    private void cargarTablaCitas(){
        listaCita = FXCollections.observableArrayList(listarCitas());
        tablaCitas.setItems(listaCita);
        tablaCitas.getSelectionModel().selectFirst();
        cargarCitasFormularios();
    }
    
    private void cargarCitasFormularios(){
        Citas citasSeleccionada = tablaCitas.getSelectionModel().getSelectedItem();
        if(citasSeleccionada != null){
            txtId.setText(String.valueOf(citasSeleccionada.getId()));
            txtHora.setText(citasSeleccionada.getHora().toString());
            txtMotivo.setText(citasSeleccionada.getMotivo());
            dpFecha.setValue(citasSeleccionada.getFechaCita());
            for (Mascotas mascota : cbxMascota.getItems()) {
                if (mascota.getId() == citasSeleccionada.getIdMascota()) {
                    cbxMascota.setValue(mascota);
                    break;
                }
            }
            for (Veterinario veterinario : cbxVeterinario.getItems()) {
                if (veterinario.getId() == citasSeleccionada.getIdVeterinario()) {
                    cbxVeterinario.setValue(veterinario);
                    break;
                }
            }
            if (citasSeleccionada.getEstado().equalsIgnoreCase("pendiente")) {
                rbPendiente.setSelected(true);
            }else if (citasSeleccionada.getEstado().equalsIgnoreCase("confirmada")) {
                rbConfirmada.setSelected(true);
            }else { 
                rbCancelada.setSelected(true);
            }
        }
    }
    
    private void cargarMascotasComboBox(){
        ObservableList<Mascotas> listaMascotas = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarMascotas()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaMascotas.add(new Mascotas(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getDate(6).toLocalDate(),
                        resultado.getString(7),
                        resultado.getDouble(8),
                        resultado.getInt(9)));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxMascota.setItems(listaMascotas);
    }
    
    private void cargarVeterinarioComboBox(){
        ObservableList<Veterinario> listaVeterinario = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarVeterinarios()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaVeterinario.add(new Veterinario(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getString(6),
                        resultado.getDate(7).toLocalDate(),
                        resultado.getString(8)));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxVeterinario.setItems(listaVeterinario);
    }
    
    public ArrayList<Citas> listarCitas() {
        ArrayList<Citas> citas = new ArrayList<>();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().
                    prepareCall("{call sp_ListarCitas()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()) {
                citas.add(new Citas(
                        resultado.getInt(1),
                        resultado.getDate(2).toLocalDate(), 
                        resultado.getTime(3).toLocalTime(),
                        resultado.getString(4),
                        resultado.getInt(5),
                        resultado.getInt(6),
                        resultado.getString(7)));         
            }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }
        return citas;
    }
    
        private Citas cargarModeloCitas(){
            int id = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
            Mascotas mascotaSeleccionado = cbxMascota.getValue();
            Veterinario veterinarioSeleccionado = cbxVeterinario.getValue();
            String Estado = rbPendiente.isSelected() ? "pendiente" :
                        rbConfirmada.isSelected() ? "confirmada" : "cancelada";

            // Convertir el texto de la hora a LocalTime
            LocalTime hora = LocalTime.parse(txtHora.getText());

            return new Citas(id, dpFecha.getValue(), hora,
                    txtMotivo.getText(), mascotaSeleccionado.getId(), 
                    veterinarioSeleccionado.getId(), Estado);
        }
        
    public void agregarCita(){
        modeloCita = cargarModeloCitas();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarCita(?,?,?,?,?,?)}");
            enunciado.setDate(1, Date.valueOf(modeloCita.getFechaCita()));
            enunciado.setTime(2, Time.valueOf(modeloCita.getHora()));
            enunciado.setString(3, modeloCita.getMotivo());
            enunciado.setInt(4, modeloCita.getIdMascota());
            enunciado.setInt(5, modeloCita.getIdVeterinario());
            enunciado.setString(6, modeloCita.getEstado());
            int registroAgregado = enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Cita Agregada correctamente");
                cargarTablaCitas();
                tablaCitas.getSelectionModel().selectFirst();
            }
            System.out.println("Cita agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }      
    }
    
    public void editarCita(){
        modeloCita = cargarModeloCitas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarCita(?,?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloCita.getId());
            enunciado.setDate(2, Date.valueOf(modeloCita.getFechaCita()));
            enunciado.setTime(3, Time.valueOf(modeloCita.getHora()));
            enunciado.setString(4, modeloCita.getMotivo());
            enunciado.setInt(5, modeloCita.getIdMascota());
            enunciado.setInt(6, modeloCita.getIdVeterinario());
            enunciado.setString(7, modeloCita.getEstado());
            enunciado.execute();
            cargarTablaCitas();
            tablaCitas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al actualizar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void eliminarCita(){
        modeloCita = cargarModeloCitas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarCita(?)}");
            enunciado.setInt(1, modeloCita.getId());
            enunciado.execute();
            cargarTablaCitas();
            tablaCitas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al eliminar:"+ e.getMessage());
            e.printStackTrace();                  
        }
    }
    public void limpiarTexto(){
        txtId.clear();
        dpFecha.setValue(null);
        txtHora.clear();
        txtMotivo.clear();
        cbxMascota.getSelectionModel().clearSelection();
        cbxVeterinario.getSelectionModel().clearSelection();
        rbPendiente.setSelected(false);
        rbConfirmada.setSelected(false);
        rbCancelada.setSelected(false);
    }
        
    public void btnRegresarActionEvent (ActionEvent evento){
        principal.getMenuPrincipalView();
    }
    
    @FXML
    public void cambiarNuevoCita(){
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
                    agregarCita();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                }else {
                    System.out.println("Por favor, llena todos los campos antes de guardar.");
                }
                break;
            case Editar:
                if (validarCampos()) {
                    editarCita();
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
    private void cambiarEdicionCitas(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarCita();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
            tablaCitas.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaCitas.getSelectionModel().getSelectedIndex();
        if (indice < listarCitas().size()-1) {
            tablaCitas.getSelectionModel().select(indice+1);
            cargarCitasFormularios();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaCitas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaCitas.getSelectionModel().select(indice-1);
            cargarCitasFormularios();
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
        txtHora.setDisable(estado);
        txtMotivo.setDisable(estado);
        cbxMascota.setDisable(estado);
        cbxVeterinario.setDisable(estado);
        rbCancelada.setDisable(estado);
        rbConfirmada.setDisable(estado);
        rbPendiente.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtMotivo.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaCitas.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Citas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Citas citas : listaCita) {
                if (citas.getMotivo().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(citas);
                }
            }
            tablaCitas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaCitas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaCitas.setItems(FXCollections.observableArrayList(listaCita));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
    @FXML
    private boolean validarCampos() {
        if (txtHora.getText().isEmpty() ||
            txtMotivo.getText().isEmpty() ||
            estadoCita.getSelectedToggle() == null ||
            cbxMascota.getValue() == null ||
            cbxVeterinario.getValue() == null ||
            dpFecha.getValue() == null) {
            return false;
        }
        return true;
    }
    
}