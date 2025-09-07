package org.byronpineda.controller;

import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Vacunaciones;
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
import javafx.scene.control.TableCell;
import org.byronpineda.model.Veterinario;
import org.byronpineda.model.Mascotas;
import org.byronpineda.model.Vacunas;

/**
 * FXML Controller class
 *
 * @author Klopez
 */
public class VacunacionController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Vacunaciones> tablaVacunaciones;
    @FXML private TableColumn colId,colFechaAplicacion, colObservaciones, colIdMascota, colIdVacuna, colIdVeterinario;
    @FXML private TextField txtObservaciones,txtId,txtBuscar;
    @FXML private DatePicker dpFechaAplicacion;
    @FXML private ComboBox<Mascotas> cbxMascota;
    @FXML private ComboBox<Vacunas> cbxVacuna;
    @FXML private ComboBox<Veterinario> cbxVeterinario;
    
    private ObservableList<Vacunaciones> listaVacunaciones;
    private Main principal;
    private Vacunaciones vacunacion;
    private enum estadoFormulario {Agregar,Editar,Eliminar,Ninguna};
    private estadoFormulario accion = estadoFormulario.Ninguna; 
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarMascotaComboBox();
       cargarVacunaComboBox();
       cargarVeterinarioComboBox();
       configurarColumnas();
       cargarTablaVacunacion();
       cargarVacunacionFormulario();
       
       tablaVacunaciones.setOnMouseClicked(eventHnadler -> cargarVacunacionFormulario());
        txtObservaciones.setDisable(true);
        dpFechaAplicacion.setDisable(true);
        cbxMascota.setDisable(true);
        cbxVacuna.setDisable(true);
        cbxVeterinario.setDisable(true);
    }
    
    private Vacunaciones cargarModeloVacunacion(){
        int codigoVacunacion = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Mascotas mascotaSeleccionada = cbxMascota.getValue();
        Vacunas vacunaSeleccionada = cbxVacuna.getValue();
        Veterinario veterinarioSeleccionado = cbxVeterinario.getValue();

        return new Vacunaciones(
            codigoVacunacion, 
            Date.valueOf(dpFechaAplicacion.getValue()), 
            txtObservaciones.getText(),
            mascotaSeleccionada.getId(),
            vacunaSeleccionada.getId(),
            veterinarioSeleccionado.getId()
        );
    }
    
    private void cargarMascotaComboBox(){
        ObservableList<Mascotas> listaMascotas = FXCollections.observableArrayList();
        try {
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
        } catch (SQLException e) {
            System.out.println("Error al cargar mascotas");
            e.printStackTrace();
        }
        cbxMascota.setItems(listaMascotas);
    }
    
    private void cargarVacunaComboBox(){
        ObservableList<Vacunas> listaVacunas = FXCollections.observableArrayList();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarVacunas()}");
                    ResultSet resultado = enunciado.executeQuery();
                    while (resultado.next()) {
                    listaVacunas.add(new Vacunas(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getInt(5)));
                }
        } catch (SQLException e) {
            System.out.println("Error al cargar vacunas");
            e.printStackTrace();
        }
        cbxVacuna.setItems(listaVacunas);
    }
    
    private void cargarVeterinarioComboBox(){
        ObservableList<Veterinario> listaVeterinarios = FXCollections.observableArrayList();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarVeterinarios()}");
                    ResultSet resultado = enunciado.executeQuery();
                    while (resultado.next()) {
                    listaVeterinarios.add(new Veterinario(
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
            System.out.println("Error al cargar veterinarios");
            e.printStackTrace();
        }
        cbxVeterinario.setItems(listaVeterinarios);
    }

    public void configurarColumnas(){
        colId.setCellValueFactory(new PropertyValueFactory<Vacunaciones, Integer>("id"));
        colFechaAplicacion.setCellValueFactory(new PropertyValueFactory<Vacunaciones, Date>("fechaAplicacion"));
        colObservaciones.setCellValueFactory(new PropertyValueFactory<Vacunaciones, String>("observaciones"));
        colIdMascota.setCellValueFactory(new PropertyValueFactory<Vacunaciones, Integer>("idMascota"));
        colIdVacuna.setCellValueFactory(new PropertyValueFactory<Vacunaciones, Integer>("idVacuna"));
        colIdVeterinario.setCellValueFactory(new PropertyValueFactory<Vacunaciones, Integer>("idVeterinario"));
    }
    
    public void cargarTablaVacunacion(){
        listaVacunaciones = FXCollections.observableArrayList(listarVacunacion());
        tablaVacunaciones.setItems(listaVacunaciones);
        tablaVacunaciones.getSelectionModel().selectFirst();
        cargarVacunacionFormulario();
    }

    public void cargarVacunacionFormulario(){
        Vacunaciones vacunacionSeleccionada = tablaVacunaciones.getSelectionModel().getSelectedItem();
        if (vacunacionSeleccionada != null) {
            txtId.setText(String.valueOf(vacunacionSeleccionada.getId()));
            dpFechaAplicacion.setValue(vacunacionSeleccionada.getFechaAplicacion().toLocalDate());
            txtObservaciones.setText(vacunacionSeleccionada.getObservaciones());
            
            for (Mascotas mascota : cbxMascota.getItems()) {
                if (mascota.getId() == vacunacionSeleccionada.getIdMascota()) {
                    cbxMascota.setValue(mascota);
                    break;
                }
            }
            
            for (Vacunas vacuna : cbxVacuna.getItems()) {
                if (vacuna.getId() == vacunacionSeleccionada.getIdVacuna()) {
                    cbxVacuna.setValue(vacuna);
                    break;
                }
            }
            
            for (Veterinario veterinario : cbxVeterinario.getItems()) {
                if (veterinario.getId() == vacunacionSeleccionada.getIdVeterinario()) {
                    cbxVeterinario.setValue(veterinario);
                    break;
                }
            }
        }
    }
    
    public ArrayList<Vacunaciones> listarVacunacion(){
        ArrayList<Vacunaciones> vacunaciones = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarVacunaciones()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery();
            while (resultado.next()) {
                vacunaciones.add(new Vacunaciones(
                    resultado.getInt(1),
                    resultado.getDate(2),
                    resultado.getString(3),
                    resultado.getInt(4),
                    resultado.getInt(5),
                    resultado.getInt(6)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return vacunaciones;
    }
    
    public void agregarVacunacion(){
        vacunacion = cargarModeloVacunacion();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarVacunacion(?,?,?,?,?)}");
            enunciado.setDate(1, vacunacion.getFechaAplicacion());
            enunciado.setString(2, vacunacion.getObservaciones());
            enunciado.setInt(3, vacunacion.getIdMascota());
            enunciado.setInt(4, vacunacion.getIdVacuna());
            enunciado.setInt(5, vacunacion.getIdVeterinario());
            int registroAgregado =  enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Vacunación agregada correctamente");
                cargarTablaVacunacion();
                tablaVacunaciones.getSelectionModel().selectFirst();
            }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Vacunación "+ ex.getSQLState());
            ex.printStackTrace();
        }
    }

    public void editarVacunacion(){
        vacunacion = cargarModeloVacunacion();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarVacunacion(?,?,?,?,?,?)}");
            enunciado.setInt(1, vacunacion.getId());
            enunciado.setDate(2, vacunacion.getFechaAplicacion());
            enunciado.setString(3, vacunacion.getObservaciones());
            enunciado.setInt(4, vacunacion.getIdMascota());
            enunciado.setInt(5, vacunacion.getIdVacuna());
            enunciado.setInt(6, vacunacion.getIdVeterinario());
            enunciado.execute();
            cargarTablaVacunacion();
            tablaVacunaciones.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarVacunacion(){
        vacunacion = cargarModeloVacunacion();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarVacunacion(?)}");
            enunciado.setInt(1, vacunacion.getId());
            enunciado.execute();
            cargarTablaVacunacion();
            tablaVacunaciones.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
            e.printStackTrace();
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtObservaciones.clear();
        dpFechaAplicacion.setValue(null);
        cbxMascota.getSelectionModel().clearSelection();
        cbxVacuna.getSelectionModel().clearSelection();
        cbxVeterinario.getSelectionModel().clearSelection();
    }
    
    public void actulizarEstadoFormularo(estadoFormulario estado) {
        accion = estado;
        boolean activo = (estado == estadoFormulario.Agregar || estado == estadoFormulario.Editar);
        txtObservaciones.setDisable(!activo);
        dpFechaAplicacion.setDisable(!activo);
        cbxMascota.setDisable(!activo);
        cbxVacuna.setDisable(!activo);
        cbxVeterinario.setDisable(!activo);
        
        tablaVacunaciones.setDisable(activo);
        btnBuscar.setDisable(activo);
        txtBuscar.setDisable(activo);
        
        btnNuevo.setText(activo ? "Guardar" : "Nuevo");
        btnEliminar.setText(activo ? "Cancelar" : "Eliminar");
        btnEditar.setDisable(activo);
   }
    
    @FXML
    private void buttonActionEvent(ActionEvent evento){
        System.out.println("Regreso a Menu Principal");
        principal.getMenuPrincipalView();
    }
    
    @FXML
    private void cambiarNuevoVacunacion(){
        switch (accion) {
            case Ninguna:
                actulizarEstadoFormularo(estadoFormulario.Agregar);
                limpiarTexto();
                break;
            case Agregar:
                System.out.println("Accion de agregar");
                agregarVacunacion();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarVacunacion();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
        }
    }
    
    @FXML
    private void cambiarEdicionVacunacion(){
        actulizarEstadoFormularo(estadoFormulario.Editar);
    }
    
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == estadoFormulario.Ninguna) {
            eliminarVacunacion();  
        }else{
            actulizarEstadoFormularo(estadoFormulario.Ninguna);
            tablaVacunaciones.getSelectionModel().selectFirst();
        }
    }
    
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaVacunaciones.getSelectionModel().getSelectedIndex();
        if (indice < listarVacunacion().size()-1) {
            tablaVacunaciones.getSelectionModel().select(indice+1);
            cargarVacunacionFormulario();
        }
    }
    
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaVacunaciones.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaVacunaciones.getSelectionModel().select(indice-1);
            cargarVacunacionFormulario();
        }
    }

    private boolean buscando = false;
    
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Vacunaciones> resultadoBusqueda = new ArrayList<>();
            String observacionBuscada = txtBuscar.getText();

            for (Vacunaciones vacunacion : listaVacunaciones) {
                if (vacunacion.getObservaciones().toLowerCase().contains(observacionBuscada.toLowerCase())) {
                    resultadoBusqueda.add(vacunacion);
                }
            }
            tablaVacunaciones.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaVacunaciones.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaVacunaciones.setItems(FXCollections.observableArrayList(listaVacunaciones));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}