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
import java.util.logging.Level;
import java.util.logging.Logger;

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
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableCell;
import org.byronpineda.model.Tratamiento;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class TratamientoController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Tratamiento> tablaTratamiento;
    @FXML private TableColumn colId,colDescripcion, colFechaInicio, colFechaFin, colMedicamento,colIdConsulta ;
    @FXML private TextField txtDescripcion,txtMedicamento, txtId,txtBuscar;
    @FXML private DatePicker dpFechaFin, dpFechaInicio;
    @FXML private ComboBox<Consultas> cbxConsulta;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Tratamiento> listarTratamiento;
    private Main principal;
    private Tratamiento tratamiento;
    private Consultas consultas;
    private enum estadoFormulario {Agregar,Editar,Eliminar,Ninguna};
    private estadoFormulario accion = estadoFormulario.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarConsultaComboBox();
       configurarColumnas();
       cargarTablaTratamiento();
       cargarTratamientoFormulario();
       
       tablaTratamiento.setOnMouseClicked(eventHnadler -> cargarTratamientoFormulario());
        txtDescripcion.setDisable(true);
        txtMedicamento.setDisable(true);
        dpFechaFin.setDisable(true);
        dpFechaInicio.setDisable(true);
        cbxConsulta.setDisable(true);
    }
    

    private Tratamiento cargarModeloTratamiento(){
//        int codigo;
//        if (txtId.getText().isEmpty()) {
//            codigo = 0;
//        }else{
//            codigo = Integer.parseInt(txtId.getText());
//        }
        int codigoTratamiento = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Consultas consultasSelecionado = cbxConsulta.getValue();
        return new Tratamiento(codigoTratamiento, txtDescripcion.getText(), dpFechaInicio.getValue(), dpFechaFin.getValue(), txtMedicamento.getText(), consultasSelecionado.getId());
     
    }
    private void cargarConsultaComboBox(){
        ObservableList<Consultas> listaConsultas = FXCollections.observableArrayList();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarConsultas()}");
                    ResultSet resultado = enunciado.executeQuery();
            while (resultado.next()) {
                listaConsultas.add(new Consultas(
                        resultado.getInt(1), 
                        resultado.getTimestamp(2).toLocalDateTime(), 
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getInt(6),
                        resultado.getInt(7)));
                }
        } catch (SQLException e) {
            System.out.println("error  mula");
            e.printStackTrace();
        }
        cbxConsulta.setItems(listaConsultas);
    }
        

    public void configurarColumnas(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Tratamiento, Integer>("id"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory <Tratamiento, String>("descripcion"));
        colFechaInicio.setCellValueFactory(new PropertyValueFactory <Tratamiento, LocalDate>("fechaInicio"));
        colFechaFin.setCellValueFactory(new PropertyValueFactory <Tratamiento, LocalDate>("fechaFin"));
        colMedicamento.setCellValueFactory(new PropertyValueFactory <Tratamiento, String>("medicamentosIndicados"));
        colIdConsulta.setCellValueFactory(new PropertyValueFactory <Tratamiento, Integer>("idConsulta"));
      
    }
    
    public void cargarTablaTratamiento(){
        listarTratamiento = FXCollections.observableArrayList(listarTratamiento());
        tablaTratamiento.setItems(listarTratamiento);
        tablaTratamiento.getSelectionModel().selectFirst();
        cargarTratamientoFormulario();
    }

    
    public void cargarTratamientoFormulario(){
        Tratamiento mascotaSeleccionado = tablaTratamiento.getSelectionModel().getSelectedItem();
        if (mascotaSeleccionado != null) {
            txtId.setText(String.valueOf(mascotaSeleccionado.getId()));
            txtDescripcion.setText(mascotaSeleccionado.getDescripcion());
            dpFechaInicio.setValue(mascotaSeleccionado.getFechaInicio()); 
            dpFechaFin.setValue(mascotaSeleccionado.getFechaFin()); 
            txtMedicamento.setText(mascotaSeleccionado.getMedicamentosIndicados());
            for (Consultas consulta : cbxConsulta.getItems()) {
                if (consulta.getId() == mascotaSeleccionado.getId()) {
                    cbxConsulta.setValue(consulta);
                    break;
                }
            }
        }
    }
    
    public ArrayList<Tratamiento> listarTratamiento(){
        ArrayList<Tratamiento> mascontas = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarTratamientos()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                mascontas.add(new Tratamiento(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getDate(3).toLocalDate(),
                    resultado.getDate(4).toLocalDate(),
                    resultado.getString(5),
                    resultado.getInt(6)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return mascontas;
    }
    
    public void agregarTratamiento(){
        tratamiento = cargarModeloTratamiento();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarTratamiento(?,?,?,?,?)}");
            enunciado.setString(1, tratamiento.getDescripcion());
            enunciado.setDate(2, Date.valueOf(tratamiento.getFechaInicio()));
            enunciado.setDate(3, Date.valueOf(tratamiento.getFechaFin()));
            enunciado.setString(4, tratamiento.getMedicamentosIndicados());
            enunciado.setInt(5, tratamiento.getIdConsulta());
            int registroAgregado =  enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Mascota agregada correctamente");
                cargarTablaTratamiento();
                tablaTratamiento.getSelectionModel().selectFirst();
            }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Mascota "+ ex.getSQLState());
            ex.printStackTrace();
        }
    }

    public void editarTratamiento(){
        tratamiento = cargarModeloTratamiento();
        try{
           
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarTratamiento(?,?,?,?,?,?)}");
            enunciado.setInt(1, tratamiento.getId());
            enunciado.setString(2, tratamiento.getDescripcion());
            enunciado.setDate(3, Date.valueOf(tratamiento.getFechaInicio()));
            enunciado.setDate(4, Date.valueOf(tratamiento.getFechaFin()));
            enunciado.setString(5, tratamiento.getMedicamentosIndicados());
            enunciado.setInt(6, tratamiento.getIdConsulta());
            enunciado.execute();
            cargarTablaTratamiento();
            tablaTratamiento.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarTratamiento(){
        tratamiento = cargarModeloTratamiento();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarTratamiento(?)}");
            enunciado.setInt(1, tratamiento.getId());
            enunciado.execute();
            cargarTablaTratamiento();
            tablaTratamiento.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
            e.printStackTrace();
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtDescripcion.clear();
        txtMedicamento.clear();
        dpFechaInicio.setValue(null);
        dpFechaFin.setValue(null);
        cbxConsulta.getSelectionModel().clearSelection();
    }
    public void actulizarEstadoFormularo(estadoFormulario estado) {
        accion = estado;
        boolean activo = (estado == estadoFormulario.Agregar || estado == estadoFormulario.Editar);
        txtDescripcion.setDisable(!activo);
        txtMedicamento.setDisable(!activo);
        dpFechaInicio.setDisable(!activo);
        dpFechaFin.setDisable(!activo);
        cbxConsulta.setDisable(!activo);
        tablaTratamiento.setDisable(activo);
        
        btnBuscar.setDisable(activo);
        txtBuscar.setDisable(activo);
        btnEditar.setDisable(activo);
        
        btnNuevo.setText(activo ? "Guardar" : "Nuevo");
        btnEliminar.setText(activo ? "Cancelar" : "Eliminar");
        btnEditar.setDisable(activo);
   }
    public void buttonActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    

    @FXML
    private void cambiarNuevoTratamiento(){
        switch (accion) {
            case Ninguna:
                actulizarEstadoFormularo(estadoFormulario.Agregar);
                limpiarTexto();
                break;
            case Agregar:
                System.out.println("Accion de agregar");
                agregarTratamiento();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarTratamiento();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
        }
    }
    @FXML
    private void cambiarEdicionTratamiento(){
        actulizarEstadoFormularo(estadoFormulario.Editar);
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == estadoFormulario.Ninguna) {
            eliminarTratamiento();  
        }else{
            actulizarEstadoFormularo(estadoFormulario.Ninguna);
            tablaTratamiento.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaTratamiento.getSelectionModel().getSelectedIndex();
        if (indice < listarTratamiento().size()-1) {
            tablaTratamiento.getSelectionModel().select(indice+1);
            cargarTratamientoFormulario();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaTratamiento.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaTratamiento.getSelectionModel().select(indice-1);
            cargarTratamientoFormulario();
        }
    }

        private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Tratamiento> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Tratamiento tratamiento : listarTratamiento) {
                if (tratamiento.getMedicamentosIndicados().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(tratamiento);
                }
            }
            tablaTratamiento.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaTratamiento.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaTratamiento.setItems(FXCollections.observableArrayList(listarTratamiento));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}