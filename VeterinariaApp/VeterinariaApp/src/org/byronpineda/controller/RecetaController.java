package org.byronpineda.controller;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;



import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Recetas;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import org.byronpineda.model.Consultas;
import org.byronpineda.model.Medicamentos;

/**
 * FXML Controller class
 *
 * @author Klopez
 */
public class RecetaController implements Initializable {

    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Recetas> tablaRecetas;
    @FXML private TableColumn colId, colDosis, colFrecuencia, colDuracionDias, colIndicaciones, colIdConsulta, colIdMedicamento;
    @FXML private TextField txtId, txtDosis, txtFrecuencia, txtDuracionDias,txtIndicaciones,txtBuscar;
    @FXML private ComboBox<Consultas> cbxConsulta;
    @FXML private ComboBox<Medicamentos> cbxMedicamento;
    
    private ObservableList<Recetas> listaRecetas;
    private Main principal;
    private Consultas consulta; 
    private Medicamentos medicamento;
    private Recetas modeloReceta;
    private enum Acciones {Agregar,Editar,Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 

    public void setPrincipal(Main principal) {
        this.principal = principal;
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarConsultaComboBox();
        cargarMedicamentoComboBox();
        cargarTablaReceta();
        cargarRecetasFormularios();
        
        configurarColumnas();
        tablaRecetas.setOnMouseClicked(eventHnadler -> cargarRecetasFormularios());
        txtId.setDisable(true);
        txtDosis.setDisable(true);
        txtFrecuencia.setDisable(true);
        txtDuracionDias.setDisable(true);
        txtIndicaciones.setDisable(true);
        cbxConsulta.setDisable(true);
        cbxMedicamento.setDisable(true);
    }     

    public void configurarColumnas() {
        colId.setCellValueFactory(new PropertyValueFactory<Recetas, Integer>("id"));
        colDosis.setCellValueFactory(new PropertyValueFactory<Recetas, String>("dosis"));
        colFrecuencia.setCellValueFactory(new PropertyValueFactory<Recetas, String>("frecuencia"));
        colDuracionDias.setCellValueFactory(new PropertyValueFactory<Recetas, Integer>("duracionDias"));
        colIndicaciones.setCellValueFactory(new PropertyValueFactory<Recetas, String>("indicaciones"));
        colIdConsulta.setCellValueFactory(new PropertyValueFactory<Recetas, Integer>("idConsulta"));
        colIdMedicamento.setCellValueFactory(new PropertyValueFactory<Recetas, Integer>("idMedicamento"));
    }

    public void cargarTablaReceta() {
        listaRecetas = FXCollections.observableArrayList(listarReceta());
        tablaRecetas.setItems(listaRecetas);
        tablaRecetas.getSelectionModel().selectFirst();
        cargarRecetasFormularios();
    }
    
    public void cargarRecetasFormularios(){
        Recetas consultasSeleccionada = tablaRecetas.getSelectionModel().getSelectedItem();
        if(consultasSeleccionada != null){
            txtId.setText(String.valueOf(consultasSeleccionada.getId()));
            txtDosis.setText(consultasSeleccionada.getDosis());
            txtFrecuencia.setText(consultasSeleccionada.getFrecuencia());
            txtDuracionDias.setText(String.valueOf(consultasSeleccionada.getDuracionDias()));
            txtIndicaciones.setText(consultasSeleccionada.getIndicaciones());
            for (Consultas consulta : cbxConsulta.getItems()) {
                if (consulta.getId() == consultasSeleccionada.getIdConsulta()) {
                    cbxConsulta.setValue(consulta);
                    break;
                }
            }
            for (Medicamentos medicamento : cbxMedicamento.getItems()) {
                if (medicamento.getId() == consultasSeleccionada.getIdMedicamento()) {
                    cbxMedicamento.setValue(medicamento);
                    break;
                }
            }
        }
    }
    
    private void cargarConsultaComboBox(){
        ObservableList<Consultas> listaConsultas = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarConsultas()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaConsultas.add(new Consultas(
                        resultado.getInt(1),
                        resultado.getTimestamp(2).toLocalDateTime(),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getInt(6),
                        resultado.getInt(7)));          
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxConsulta.setItems(listaConsultas);
    }
    
    private void cargarMedicamentoComboBox(){
        ObservableList<Medicamentos> listaMedicamentos = FXCollections.observableArrayList();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarMedicamentos()}");
            ResultSet resultado = enunciado.executeQuery();
            while(resultado.next()){
                listaMedicamentos.add(new Medicamentos(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getInt(4),
                    resultado.getFloat(5),
                    resultado.getDate(6).toLocalDate(),
                    resultado.getInt(7)));
            }
        }catch(SQLException e){
            System.out.println("error al listar clientes");
            e.printStackTrace();
        }
        cbxMedicamento.setItems(listaMedicamentos);
    }
    
    public ArrayList<Recetas> listarReceta(){
        ArrayList<Recetas> recetas = new ArrayList<>();
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarRecetas()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                recetas.add(new Recetas(
                        resultado.getInt(1), 
                        resultado.getString(2), 
                        resultado.getString(3),
                        resultado.getInt(4),
                        resultado.getString(5),
                        resultado.getInt(6),
                        resultado.getInt(7)));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return recetas;
    }
    
    private Recetas cargarModeloRecetas(){
        int id = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        int DuracionDias = txtDuracionDias.getText().isEmpty() ? 0 : Integer.parseInt(txtDuracionDias.getText());
        Consultas consultaSeleccionada = cbxConsulta.getValue();
        Medicamentos medicamentoSeleccionado = cbxMedicamento.getValue();     

        return new Recetas(id, txtDosis.getText(), txtFrecuencia.getText(), 
                DuracionDias, txtIndicaciones.getText(), consultaSeleccionada.
                getId(), medicamentoSeleccionado.getId());
        }
   
    public void agregarReceta(){
        modeloReceta = cargarModeloRecetas();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarReceta(?,?,?,?,?,?)}");
            enunciado.setString(1, modeloReceta.getDosis());
            enunciado.setString(2, modeloReceta.getFrecuencia());
            enunciado.setInt(3, modeloReceta.getDuracionDias());
            enunciado.setString(4, modeloReceta.getIndicaciones());
            enunciado.setInt(5, modeloReceta.getIdConsulta());
            enunciado.setInt(6, modeloReceta.getIdMedicamento());
            int registroAgregado = enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Consulta Agregada correctamente");
                cargarTablaReceta();
                tablaRecetas.getSelectionModel().selectFirst();
            }
            System.out.println("Cliente agregado correctamente");
        } catch (SQLException ex) {
            System.out.println("Error al agregar Cliente "+ ex.getSQLState());
            ex.printStackTrace();
        }
        
    }
    
    public void editarReceta(){
        modeloReceta = cargarModeloRecetas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarReceta(?,?,?,?,?,?,?)}");
            enunciado.setInt(1, modeloReceta.getId());
            enunciado.setString(2, modeloReceta.getDosis());
            enunciado.setString(3, modeloReceta.getFrecuencia());
            enunciado.setInt(4, modeloReceta.getDuracionDias());
            enunciado.setString(5, modeloReceta.getIndicaciones());
            enunciado.setInt(6, modeloReceta.getIdConsulta());
            enunciado.setInt(7, modeloReceta.getIdMedicamento());
            enunciado.execute();
            cargarTablaReceta();
            tablaRecetas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al actualizar: "+ e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void eliminarReceta(){
        modeloReceta = cargarModeloRecetas();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarReceta(?)}");
            enunciado.setInt(1, modeloReceta.getId());
            enunciado.execute();
            cargarTablaReceta();
            tablaRecetas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println("Error al eliminar:"+ e.getMessage());
            e.printStackTrace();                  
        }
    }
    public void limpiarTexto(){
        txtId.clear();
        txtDosis.clear();
        txtFrecuencia.clear();
        txtDuracionDias.clear();
        txtIndicaciones.clear();
        cbxConsulta.getSelectionModel().clearSelection();
        cbxMedicamento.getSelectionModel().clearSelection();
    }
 
    public void btnRegresarActionEvent (ActionEvent evento){
        principal.getMenuPrincipalView();
    }
    
    @FXML
    public void cambiarNuevoReceta(){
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
                    agregarReceta();
                    cambiarOriginal();
                    habilitarDeshabilitarNodo();
                }else {
                    System.out.println("Por favor, llena todos los campos antes de guardar.");
                }
                break;
            case Editar:
                if (validarCampos()) {
                    editarReceta();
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
    private void cambiarEdicionCliente(){
            cambiarGuardarEditar();
            accion = Acciones.Editar;
            habilitarDeshabilitarNodo();
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == accion.Ninguna) {
            eliminarReceta();
        }else if (accion == Acciones.Agregar || accion == Acciones.Editar){
            cambiarOriginal();
            habilitarDeshabilitarNodo();
            tablaRecetas.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        int indice = tablaRecetas.getSelectionModel().getSelectedIndex();
        if (indice < listarReceta().size()-1) {
            tablaRecetas.getSelectionModel().select(indice+1);
            cargarRecetasFormularios();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaRecetas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaRecetas.getSelectionModel().select(indice-1);
            cargarRecetasFormularios();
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
        txtDosis.setDisable(estado);
        txtFrecuencia.setDisable(estado);
        txtDuracionDias.setDisable(estado);
        txtIndicaciones.setDisable(estado);
        cbxConsulta.setDisable(estado);
        cbxMedicamento.setDisable(estado);
    }
    
    
    private void habilitarDeshabilitarNodo(){
        boolean deshabilitado = txtDosis.isDisable();
        cambiarEstado(!deshabilitado);
        btnSiguiente.setDisable(deshabilitado);
        btnAtras.setDisable(deshabilitado);
        tablaRecetas.setDisable(deshabilitado);
    }
    
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Recetas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Recetas cliente : listaRecetas) {
                if (cliente.getDosis().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(cliente);
                }
            }
            tablaRecetas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaRecetas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaRecetas.setItems(FXCollections.observableArrayList(listaRecetas));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
    
    @FXML
    private boolean validarCampos() {
        if (txtDosis.getText().isEmpty() ||
            txtFrecuencia.getText().isEmpty() ||
            txtDuracionDias.getText().isEmpty() ||
            txtIndicaciones.getText().isEmpty() ||
            cbxConsulta.getValue() == null ||
            cbxMedicamento.getValue() == null) {
        
            return false;
        }
        return true;
    }
    
}

