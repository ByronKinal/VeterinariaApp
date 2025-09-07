package org.byronpineda.controller;
import java.net.URL;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.LocalTime;


import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Consultas;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import org.byronpineda.database.Conexion;
import org.byronpineda.model.Consultas;
import org.byronpineda.model.Mascotas;
import org.byronpineda.model.Veterinario;
/**
 * FXML Controller class
 *
 * @author Klopez
 */
public class ConsultaController implements Initializable {
    
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Consultas> tablaConsultas;
    @FXML private TableColumn colId, colFechaConsulta, colMotivo, colDiagnostico, colObservaciones, colIdMascota, colIdVeterinario;
    @FXML private TextField txtId, txtMotivo, txtDiagnostico, txtObservacion,txtHora,txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Veterinario> cbxVeterinario;
    @FXML private ComboBox<Mascotas> cbxMascota;
    
    private ObservableList<Consultas> listaConsulta;
    private Main principal;
    private Veterinario veterinario; 
    private Mascotas mascota;
    private Consultas modeloConsultas;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarMascotasComboBox();
        cargarVeterinarioComboBox();
        cargarTablaConsulta();
        cargarConsultasFormularios();
        
        configurarColumnas();
        tablaConsultas.setOnMouseClicked(eventHnadler -> cargarConsultasFormularios());
        dpFecha.setDisable(true);
        txtMotivo.setDisable(true);
        txtDiagnostico.setDisable(true);
        txtObservacion.setDisable(true);
        txtHora.setDisable(true);
        cbxVeterinario.setDisable(true);
        cbxMascota.setDisable(true);
    }     
    
    private void configurarColumnas(){
        colId.setCellValueFactory(new PropertyValueFactory<Consultas, Integer>("id"));
        colFechaConsulta.setCellValueFactory(new PropertyValueFactory<Consultas, LocalDateTime>("fechaConsulta"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<Consultas, String>("motivo"));
        colDiagnostico.setCellValueFactory(new PropertyValueFactory<Consultas, String>("diagnostico"));
        colObservaciones.setCellValueFactory(new PropertyValueFactory<Consultas, String>("observaciones"));
        colIdMascota.setCellValueFactory(new PropertyValueFactory<Consultas, Integer>("idMascota"));
        colIdVeterinario.setCellValueFactory(new PropertyValueFactory<Consultas, Integer>("idVeterinario"));
    }
    
    private void cargarTablaConsulta(){
        listaConsulta = FXCollections.observableArrayList(listarConsulta());
        tablaConsultas.setItems(listaConsulta);
        tablaConsultas.getSelectionModel().selectFirst();
        cargarConsultasFormularios();
    }
    
    private void cargarConsultasFormularios(){
        Consultas consultasSeleccionada = tablaConsultas.getSelectionModel().getSelectedItem();
        if(consultasSeleccionada != null){
            txtId.setText(String.valueOf(consultasSeleccionada.getId()));
            dpFecha.setValue(consultasSeleccionada.getFechaConsulta().toLocalDate());
            txtHora.setText(consultasSeleccionada.getFechaConsulta().toLocalTime().toString());
            txtMotivo.setText(consultasSeleccionada.getMotivo());
            txtDiagnostico.setText(consultasSeleccionada.getDiagnostico());
            txtObservacion.setText(consultasSeleccionada.getObservaciones());
            for (Mascotas mascota : cbxMascota.getItems()) {
                if (mascota.getId() == consultasSeleccionada.getIdMascota()) {
                    cbxMascota.setValue(mascota);
                    break;
                }
            }
            for (Veterinario veterinario : cbxVeterinario.getItems()) {
                if (veterinario.getId() == consultasSeleccionada.getIdVeterinario()) {
                    cbxVeterinario.setValue(veterinario);
                    break;
                }
            }
        }
    }
    
    private void cargarMascotasComboBox(){
        ObservableList<Mascotas> listaMascotas = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarMascotas()}");
            ResultSet resultado = enunciado.executeQuery();
            while (resultado.next()) {
                listaMascotas.add(new Mascotas(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getString(5),
                    resultado.getDate(6).toLocalDate(),
                    resultado.getString(7),
                    resultado.getFloat(8),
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
    
    public ArrayList<Consultas> listarConsulta(){
        ArrayList<Consultas> consultas = new ArrayList<>();
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarConsultas()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                consultas.add(new Consultas(
                        resultado.getInt(1), 
                        resultado.getTimestamp(2).toLocalDateTime(), 
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getInt(6),
                        resultado.getInt(7)));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return consultas;
    }
    
    public void btnRegresarActionEvent (ActionEvent evento){
        principal.getMenuPrincipalView();
    }
    
    private Consultas cargarModeloConsultas(){
        int id = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Mascotas mascotaSeleccionado = cbxMascota.getValue();
        Veterinario veterinarioSeleccionado = cbxVeterinario.getValue();     
        LocalDate fecha = dpFecha.getValue();
        LocalTime hora = LocalTime.parse(txtHora.getText()); 
        LocalDateTime fechaConsulta = LocalDateTime.of(fecha, hora);

        return new Consultas(id, fechaConsulta, txtMotivo.getText(),
            txtDiagnostico.getText(), txtObservacion.getText(),
            mascotaSeleccionado.getId(), veterinarioSeleccionado.getId());
        }
    
  public void agregarConsulta(){
        modeloConsultas = cargarModeloConsultas();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarConsulta(?,?,?,?,?,?)}");
            enunciado.setTimestamp(1, Timestamp.valueOf(modeloConsultas.getFechaConsulta()));
            enunciado.setString(2, modeloConsultas.getMotivo());
            enunciado.setString(3, modeloConsultas.getDiagnostico());
            enunciado.setString(4, modeloConsultas.getObservaciones());
            enunciado.setInt(5, modeloConsultas.getIdMascota());
            enunciado.setInt(6, modeloConsultas.getIdVeterinario());
            int registroAgregado = enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Consulta Agregada correctamente");
                cargarTablaConsulta();
                tablaConsultas.getSelectionModel().selectFirst();
            }
            System.out.println("Cita agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }      
    }
    
    public void editarConsulta(){
        modeloConsultas = cargarModeloConsultas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarConsulta(?,?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloConsultas.getId());
            enunciado.setTimestamp(2, Timestamp.valueOf(modeloConsultas.getFechaConsulta()));
            enunciado.setString(3, modeloConsultas.getMotivo());
            enunciado.setString(4, modeloConsultas.getDiagnostico());
            enunciado.setString(5, modeloConsultas.getObservaciones());
            enunciado.setInt(6, modeloConsultas.getIdMascota());
            enunciado.setInt(7, modeloConsultas.getIdVeterinario());
            enunciado.execute();
            cargarTablaConsulta();
            tablaConsultas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al actualizar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void eliminarConsulta(){
        modeloConsultas = cargarModeloConsultas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarConsulta(?)}");
            enunciado.setInt(1, modeloConsultas.getId());
            enunciado.execute();
            cargarTablaConsulta();
            tablaConsultas.getSelectionModel().selectFirst();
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
        txtDiagnostico.clear();
        txtObservacion.clear(); 
        cbxMascota.getSelectionModel().clearSelection();
        cbxVeterinario.getSelectionModel().clearSelection();
    }

    @FXML
    public void cambiarNuevoConsulta(){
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
                    agregarConsulta();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                }else {
                    System.out.println("Por favor, llena todos los campos antes de guardar.");
                }
                break;
            case Editar:
                if (validarCampos()) {
                    editarConsulta();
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
    private void cambiarEdicionConsulta(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarConsulta();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
            tablaConsultas.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaConsultas.getSelectionModel().getSelectedIndex();
        if (indice < listarConsulta().size()-1) {
            tablaConsultas.getSelectionModel().select(indice+1);
            cargarConsultasFormularios();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaConsultas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaConsultas.getSelectionModel().select(indice-1);
            cargarConsultasFormularios();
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
        txtDiagnostico.setDisable(estado);
        txtObservacion.setDisable(estado);
        cbxMascota.setDisable(estado);
        cbxVeterinario.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtMotivo.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaConsultas.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Consultas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Consultas citas : listaConsulta) {
                if (citas.getMotivo().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(citas);
                }
            }
            tablaConsultas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaConsultas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaConsultas.setItems(FXCollections.observableArrayList(listaConsulta));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
    @FXML
    private boolean validarCampos() {
        if (txtHora.getText().isEmpty() ||
            txtDiagnostico.getText().isEmpty() ||
            txtObservacion.getText().isEmpty() ||
            txtMotivo.getText().isEmpty() ||
            cbxMascota.getValue() == null ||
            cbxVeterinario.getValue() == null ||
            dpFecha.getValue() == null) {
            return false;
        }
        return true;
    }
    
}



