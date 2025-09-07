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
import org.byronpineda.model.Vacunas;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class VacunaController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Vacunas> tablaVacunas;
    @FXML private TableColumn colId,colNombre, colFrecuencia,colDescripcion,colDosis;
    @FXML private TextField txtNombre, txtFrecuencia,txtDescripcion,txtId,txtBuscar,txtDosis;
    
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Vacunas> listaVacunas;
    private Main principal;
    private Vacunas modeloVacunas;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
        tablaVacunas.setOnMouseClicked(eventHnadler -> getVacunasTextFiel());
        txtNombre.setDisable(true);
        txtDescripcion.setDisable(true);
        txtDosis.setDisable(true);
        txtFrecuencia.setDisable(true);
    }
    
    public void setFormatoColumnaModelo(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Vacunas, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Vacunas, String>("nombre"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory <Vacunas, String>("descripcion"));
        colDosis.setCellValueFactory(new PropertyValueFactory <Vacunas, String>("dosis"));
        colFrecuencia.setCellValueFactory(new PropertyValueFactory <Vacunas, Integer>("frecuenciaMeses"));
    }
    
    public void cargarDatos(){
        listaVacunas = FXCollections.observableArrayList(listarVacunas());
        tablaVacunas.setItems(listaVacunas);
        tablaVacunas.getSelectionModel().selectFirst();
        getVacunasTextFiel();
    }
    
    public void getVacunasTextFiel(){
        Vacunas vacunasSeleccionado = tablaVacunas.getSelectionModel().getSelectedItem();
        if (vacunasSeleccionado != null) {
            txtId.setText(String.valueOf(vacunasSeleccionado.getId()));
            txtNombre.setText(vacunasSeleccionado.getNombre());
            txtDescripcion.setText(vacunasSeleccionado.getDescripcion());
            txtDosis.setText(vacunasSeleccionado.getDosis());
            txtFrecuencia.setText(String.valueOf(vacunasSeleccionado.getFrecuenciaMeses()));
        }
    }
    
    public ArrayList<Vacunas> listarVacunas(){
        ArrayList<Vacunas> vacunas = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarVacunas()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                vacunas.add(new Vacunas(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getString(4),
                    resultado.getInt(5)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return vacunas;
    }
    private Vacunas getModeloProveedore(){
        int id;
        if (txtId.getText().isEmpty() || txtId == null) {
            id = 1;
        }else{
            id = Integer.parseInt(txtId.getText());
        }
        String nombre = txtNombre.getText();
        String descripcion = txtDescripcion.getText();
        String dosis = txtDosis.getText();
        int frecuencia;
        if (txtFrecuencia.getText().isEmpty() || txtFrecuencia == null) {
            frecuencia = 1;
        }else{
            frecuencia = Integer.parseInt(txtFrecuencia.getText());
        }
        
        Vacunas proveedores = new Vacunas(id, nombre,descripcion, dosis,frecuencia);
        return proveedores;
    }
    
    public void agregarVacunas(){
        modeloVacunas = getModeloProveedore();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarVacuna(?,?,?,?)}");
            enunciado.setString(1, modeloVacunas.getNombre());
            enunciado.setString(2, modeloVacunas.getDescripcion());
            enunciado.setString(3, modeloVacunas.getDosis());
            enunciado.setInt(4, modeloVacunas.getFrecuenciaMeses());
            enunciado.execute();
            cargarDatos();
            System.out.println("Producto agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar proveedores "+ ex.getSQLState());
        }
        
    }
    
    public void editarVacunas(){
        modeloVacunas = getModeloProveedore();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarVacuna(?,?,?,?,?)}");
            enunciado.setInt(1, modeloVacunas.getId());
            enunciado.setString(2, modeloVacunas.getNombre());
            enunciado.setString(3, modeloVacunas.getDescripcion());
            enunciado.setString(4, modeloVacunas.getDosis());
            enunciado.setInt(5, modeloVacunas.getFrecuenciaMeses());
            enunciado.execute();
            cargarDatos();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarVacunas(){
        modeloVacunas = getModeloProveedore();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarVacuna(?)}");
            enunciado.setInt(1, modeloVacunas.getId());
            enunciado.execute();
            cargarDatos();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtNombre.clear();
        txtDescripcion.clear();
        txtDosis.clear();
        txtFrecuencia.clear();
    }
    
    public void buttonActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    
    @FXML
    private void cambiarNuevoVacunas(){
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
                agregarVacunas();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarVacunas();
                cambiarOriginal();
                habilitarDeshabilitarNodo();
                break;
            default:
                break;
        } 
    }
    @FXML
    private void cambiarEdicionVacunas(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarVacunas();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaVacunas.getSelectionModel().getSelectedIndex();
        if (indice < listarVacunas().size()-1) {
            tablaVacunas.getSelectionModel().select(indice+1);
            getVacunasTextFiel();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaVacunas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaVacunas.getSelectionModel().select(indice-1);
            getVacunasTextFiel();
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
        txtDescripcion.setDisable(estado);
        txtDosis.setDisable(estado);
        txtFrecuencia.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtNombre.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaVacunas.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Vacunas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Vacunas Proveedor : listaVacunas) {
                if (Proveedor.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(Proveedor);
                }
            }
            tablaVacunas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaVacunas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaVacunas.setItems(FXCollections.observableArrayList(listaVacunas));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}