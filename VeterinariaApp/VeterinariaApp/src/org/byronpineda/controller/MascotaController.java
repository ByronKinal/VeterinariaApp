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
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Mascotas;
import org.byronpineda.system.Main;

import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.sql.Connection;
import java.util.HashMap;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

import org.byronpineda.model.Cliente;
import org.byronpineda.report.Report;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class MascotaController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar,btnReporte;
    @FXML private TableView<Mascotas> tablaMascotas;
    @FXML private TableColumn colId,colNombre, colEspecie, colRaza, colSexo,colFechaNacimiento,colColor,colPeso,colIdCliente ;
    @FXML private TextField txtNombre,txtEspecie, txtRaza,txtColor,txtId,txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private RadioButton rbMacho, rbHembra;
    @FXML private ComboBox<Cliente> cbxcliente;
    @FXML private Spinner <Double> spnPesoActual;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Mascotas> listaMascota;
    private Main principal;
    private Mascotas mascota;
    private Cliente cliente;
    private enum estadoFormulario {Agregar,Editar,Eliminar,Ninguna};
    private estadoFormulario accion = estadoFormulario.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarClienteComboBox();
       configurarColumnas();
       configurarSpinner();
       cargarTablaMascota();
       cargarMascotaFormulario();
       
       tablaMascotas.setOnMouseClicked(eventHnadler -> cargarMascotaFormulario());
        txtNombre.setDisable(true);
        txtEspecie.setDisable(true);
        txtRaza.setDisable(true);
        txtColor.setDisable(true);
        dpFecha.setDisable(true);
        cbxcliente.setDisable(true);
        rbHembra.setDisable(true);
        rbMacho.setDisable(true);
        spnPesoActual.setDisable(true);
    }
    

    private Mascotas cargarModeloMascota(){
//        int codigo;
//        if (txtId.getText().isEmpty()) {
//            codigo = 0;
//        }else{
//            codigo = Integer.parseInt(txtId.getText());
//        }
        int codigoMascota = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Cliente clienteSelecionado = cbxcliente.getValue();
     String sexo = rbMacho.isSelected() ? "Macho" : "Hembra";
     
       return new Mascotas(codigoMascota, txtNombre.getText(), txtEspecie.getText(), txtRaza.getText(), sexo, dpFecha.getValue(), txtColor.getText(), spnPesoActual.getValueFactory().getValue(), clienteSelecionado.getId());
    
     
    }
    private void cargarClienteComboBox(){
        ObservableList<Cliente> listaCliente = FXCollections.observableArrayList();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarClientes()}");
                    ResultSet resultado = enunciado.executeQuery();
                    while (resultado.next()) {
                    listaCliente.add(new Cliente(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5),
                        resultado.getString(6),
                        resultado.getDate(7).toLocalDate()));
                }
        } catch (SQLException e) {
            System.out.println("error  mula");
            e.printStackTrace();
        }
        cbxcliente.setItems(listaCliente);
    }
        

    public void configurarColumnas(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Mascotas, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("especie"));
        colRaza.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("raza"));
        colSexo.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("sexo"));
        colColor.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("color"));
        colPeso.setCellValueFactory(new PropertyValueFactory <Mascotas, Double>("pesoActualKG"));
        colIdCliente.setCellValueFactory(new PropertyValueFactory <Mascotas, Integer>("idCliente"));
        colFechaNacimiento.setCellValueFactory(new PropertyValueFactory <Mascotas, LocalDate>("fechaNacimiento"));
        
    }
    private void configurarSpinner(){
        SpinnerValueFactory<Double> valoresDecimales = new SpinnerValueFactory.DoubleSpinnerValueFactory(0,100,5,1.25); 
        //minimo, maximo ,valor por defecto, tipo de suma 
        spnPesoActual.setValueFactory(valoresDecimales);
    }
    
    public void cargarTablaMascota(){
        listaMascota = FXCollections.observableArrayList(listarMascota());
        tablaMascotas.setItems(listaMascota);
        tablaMascotas.getSelectionModel().selectFirst();
        cargarMascotaFormulario();
    }

    
    public void cargarMascotaFormulario(){
        Mascotas mascotaSeleccionado = tablaMascotas.getSelectionModel().getSelectedItem();
        if (mascotaSeleccionado != null) {
            txtId.setText(String.valueOf(mascotaSeleccionado.getId()));
            txtNombre.setText(mascotaSeleccionado.getNombre());
            txtEspecie.setText(mascotaSeleccionado.getEspecie());
            txtRaza.setText(mascotaSeleccionado.getRaza());
            dpFecha.setValue(mascotaSeleccionado.getFechaNacimiento()); 
            txtColor.setText(mascotaSeleccionado.getColor());
            
            spnPesoActual.getValueFactory().setValue(mascotaSeleccionado.getPesoActualKG());
            for (Cliente cliente : cbxcliente.getItems()) {
                if (cliente.getId() == mascotaSeleccionado.getId()) {
                    cbxcliente.setValue(cliente);
                    break;
                }
            }
            if (mascotaSeleccionado.getSexo().equals("Macho")) {
                rbMacho.setSelected(true);
            }else if(mascotaSeleccionado.getSexo().equals("Hembra")){
                rbHembra.setSelected(true);
            
            }
        }
    }
    
    public ArrayList<Mascotas> listarMascota(){
        ArrayList<Mascotas> mascontas = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarMascotas()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                mascontas.add(new Mascotas(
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
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return mascontas;
    }
    
    public void agregarMascota(){
        mascota = cargarModeloMascota();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarMascota(?,?,?,?,?,?,?,?)}");
            enunciado.setString(1, mascota.getNombre());
            enunciado.setString(2, mascota.getEspecie());
            enunciado.setString(3, mascota.getRaza());
            enunciado.setString(4, mascota.getSexo());
            enunciado.setDate(5, Date.valueOf(mascota.getFechaNacimiento()));
            enunciado.setString(6, mascota.getColor());
            enunciado.setDouble(7, mascota.getPesoActualKG());
            enunciado.setInt(8, mascota.getIdCliente());
            int registroAgregado =  enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Mascota agregada correctamente");
                cargarTablaMascota();
                tablaMascotas.getSelectionModel().selectFirst();
            }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Mascota "+ ex.getSQLState());
            ex.printStackTrace();
        }
    }

    public void editarMascota(){
        mascota = cargarModeloMascota();
        try{
           
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarMascota(?,?,?,?,?,?,?,?,?)}");
            enunciado.setInt(1, mascota.getId());
            enunciado.setString(2, mascota.getNombre());
            enunciado.setString(3, mascota.getEspecie());
            enunciado.setString(4, mascota.getRaza());
            enunciado.setString(5, mascota.getSexo());
            enunciado.setDate(6, Date.valueOf(mascota.getFechaNacimiento()));
            enunciado.setString(7, mascota.getColor());
            enunciado.setDouble(8, mascota.getPesoActualKG());
            enunciado.setInt(9, mascota.getIdCliente());
            enunciado.execute();
            cargarTablaMascota();
            tablaMascotas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarMascota(){
        mascota = cargarModeloMascota();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarMascota(?)}");
            enunciado.setInt(1, mascota.getId());
            enunciado.execute();
            cargarTablaMascota();
            tablaMascotas.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
            e.printStackTrace();
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtNombre.clear();
        txtEspecie.clear();
        txtColor.clear();
        txtRaza.clear();
        dpFecha.setValue(null);
        cbxcliente.getSelectionModel().clearSelection();
    }
    public void actulizarEstadoFormularo(estadoFormulario estado) {
        accion = estado;
        boolean activo = (estado == estadoFormulario.Agregar || estado == estadoFormulario.Editar);
        txtNombre.setDisable(!activo);
        txtEspecie.setDisable(!activo);
        spnPesoActual.setDisable(!activo);
        txtRaza.setDisable(!activo);
        dpFecha.setDisable(!activo);
        txtColor.setDisable(!activo);
        cbxcliente.setDisable(!activo);
        rbMacho.setDisable(!activo);
        rbHembra.setDisable(!activo);
        
        tablaMascotas.setDisable(activo);
        btnBuscar.setDisable(activo);
        txtBuscar.setDisable(activo);
        
        btnNuevo.setText(activo ? "Guardar" : "Nuevo");
        btnEliminar.setText(activo ? "Cancelar" : "Eliminar");
        btnEditar.setDisable(activo);
   }
    public void buttonActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }
    

    @FXML
    private void cambiarNuevoMascota(){
        switch (accion) {
            case Ninguna:
                actulizarEstadoFormularo(estadoFormulario.Agregar);
                limpiarTexto();
                break;
            case Agregar:
                System.out.println("Accion de agregar");
                agregarMascota();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarMascota();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
        }
    }
    @FXML
        private void cambiarEdicionMascota(){
        actulizarEstadoFormularo(estadoFormulario.Editar);
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == estadoFormulario.Ninguna) {
            eliminarMascota();  
        }else{
            actulizarEstadoFormularo(estadoFormulario.Ninguna);
            tablaMascotas.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaMascotas.getSelectionModel().getSelectedIndex();
        if (indice < listarMascota().size()-1) {
            tablaMascotas.getSelectionModel().select(indice+1);
            cargarMascotaFormulario();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaMascotas.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaMascotas.getSelectionModel().select(indice-1);
            cargarMascotaFormulario();
        }
    }

        private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Mascotas> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Mascotas mascota : listaMascota) {
                if (mascota.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(mascota);
                }
            }
            tablaMascotas.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaMascotas.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaMascotas.setItems(FXCollections.observableArrayList(listaMascota));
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
        String url = "/org/byronpineda/report/";
        parametros.put("url",getClass().getResource(url).toString());
        Report.generarReporte(conexion, parametros, cargarReporte("/org/byronpineda/report/AllPetReport.jasper"));
        Report.mostrarReporte();
    }
}