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
import org.byronpineda.model.Mascotas;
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
import org.byronpineda.model.Medicamentos;
import org.byronpineda.model.Proveedores;
/**
 * FXML Controller class
 *
 * @author informatica
 */
public class MedicamentoController implements Initializable {
    @FXML private Button btnAtras,btnNuevo,btnEditar,btnEliminar,btnSiguiente,btnBuscar;
    @FXML private TableView<Medicamentos> tablaMedicamentos;
    @FXML private TableColumn colId,colNombre, colDescripcion, colStok, colPrecio,colFecha,colIdProveedor;
    @FXML private TextField txtNombre,txtDescripcion, txtStok,txtPrecio,txtId,txtBuscar;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<Proveedores> cbxProveedor;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Medicamentos> listaMedicamentoses;
    private Main principal;
    private Medicamentos medicamentos;
    private Proveedores proveedores;
    private enum estadoFormulario {Agregar,Editar,Eliminar,Ninguna};
    private estadoFormulario accion = estadoFormulario.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarProveedoresComboBox();
       configurarColumnas();
       cargarTablaMedicamentos();
       cargarMedicamentoFormulario();
       
       tablaMedicamentos.setOnMouseClicked(eventHnadler -> cargarMedicamentoFormulario());
        txtNombre.setDisable(true);
        txtDescripcion.setDisable(true);
        txtStok.setDisable(true);
        txtPrecio.setDisable(true);
        cbxProveedor.setDisable(true);
        dpFecha.setDisable(true);
    }
    

    private Medicamentos cargarModeloMascota(){
//        int codigo;
//        if (txtId.getText().isEmpty()) {
//            codigo = 0;
//        }else{
//            codigo = Integer.parseInt(txtId.getText());
//        }
        int codigoMedicamento = txtId.getText().isEmpty() ? 0 : Integer.parseInt(txtId.getText());
        Proveedores proveedoresSelecionado = cbxProveedor.getValue();

       return new Medicamentos(codigoMedicamento, txtNombre.getText(), txtDescripcion.getText(), Integer.parseInt(txtStok.getText()), Float.parseFloat(txtPrecio.getText()), dpFecha.getValue(),proveedoresSelecionado.getId());
    }
    private void cargarProveedoresComboBox(){
        ObservableList<Proveedores> listaProveedoreses = FXCollections.observableArrayList();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion()
                    .prepareCall("{call sp_ListarProveedores()}");
                    ResultSet resultado = enunciado.executeQuery();
                    while (resultado.next()) {
                    listaProveedoreses.add(new Proveedores(
                        resultado.getInt(1),
                        resultado.getString(2),
                        resultado.getString(3),
                        resultado.getString(4),
                        resultado.getString(5)));
                }
        } catch (SQLException e) {
            System.out.println("error  mula");
            e.printStackTrace();
        }
        cbxProveedor.setItems(listaProveedoreses);
    }
        

    public void configurarColumnas(){
        //formato de c -> expresiones lambda
        colId.setCellValueFactory(new PropertyValueFactory <Mascotas, Integer>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("nombre"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("descripcion"));
        colStok.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("stock"));
        colPrecio.setCellValueFactory(new PropertyValueFactory <Mascotas, String>("precioUnitario"));
        colFecha.setCellValueFactory(new PropertyValueFactory <Mascotas, LocalDate>("fechaVencimiento"));
        colIdProveedor.setCellValueFactory(new PropertyValueFactory <Mascotas, Float>("idProveedor"));        
    }
    
    public void cargarTablaMedicamentos(){
        listaMedicamentoses = FXCollections.observableArrayList(listarMedicamentos());
        tablaMedicamentos.setItems(listaMedicamentoses);
        tablaMedicamentos.getSelectionModel().selectFirst();
        cargarMedicamentoFormulario();
    }

    
    public void cargarMedicamentoFormulario(){
        Medicamentos medicamentosSeleccionado = tablaMedicamentos.getSelectionModel().getSelectedItem();
        if (medicamentosSeleccionado != null) {
            txtId.setText(String.valueOf(medicamentosSeleccionado.getId()));
            txtNombre.setText(medicamentosSeleccionado.getNombre());
            txtDescripcion.setText(medicamentosSeleccionado.getDescripcion());
            txtStok.setText(String.valueOf(medicamentosSeleccionado.getStock()));
            txtPrecio.setText(String.valueOf(medicamentosSeleccionado.getPrecioUnitario()));
            dpFecha.setValue(medicamentosSeleccionado.getFechaVencimiento()); 
            for (Proveedores proveedores : cbxProveedor.getItems()) {
                if (proveedores.getId() == medicamentosSeleccionado.getId()) {
                    cbxProveedor.setValue(proveedores);
                    break;
                }
            }
        }
    }
    
    public ArrayList<Medicamentos> listarMedicamentos(){
        ArrayList<Medicamentos> medicamentos = new ArrayList<>();
        
        try {
            Connection conexionv = Conexion.getInstancia().getConexion();
            String sql = "{call sp_ListarMedicamentos()}";
            CallableStatement enunciado = conexionv.prepareCall(sql);
            ResultSet resultado = enunciado.executeQuery(sql);
            while (resultado.next()) {
                medicamentos.add(new Medicamentos(
                    resultado.getInt(1),
                    resultado.getString(2),
                    resultado.getString(3),
                    resultado.getInt(4),
                    resultado.getFloat(5),
                    resultado.getDate(6).toLocalDate(),
                    resultado.getInt(7)));
            }
            
        } catch (SQLException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
        return medicamentos;
    }
    
    public void agregarMedicamentos(){
        medicamentos = cargarModeloMascota();
        try {
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_AgregarMedicamento(?,?,?,?,?,?)}");
            enunciado.setString(1, medicamentos.getNombre());
            enunciado.setString(2, medicamentos.getDescripcion());
            enunciado.setInt(3, medicamentos.getStock());
            enunciado.setFloat(4, medicamentos.getPrecioUnitario());
            enunciado.setDate(5, Date.valueOf(medicamentos.getFechaVencimiento()));
            enunciado.setInt(6, medicamentos.getIdProveedor());
            int registroAgregado =  enunciado.executeUpdate();
            if (registroAgregado > 0) {
                System.out.println("Mascota agregada correctamente");
                cargarTablaMedicamentos();
                tablaMedicamentos.getSelectionModel().selectFirst();
            }
        } catch (SQLException ex) {
            System.out.println("Error al agregar Mascota "+ ex.getSQLState());
            ex.printStackTrace();
        }
    }

    public void editarMedicamentos(){
        medicamentos = cargarModeloMascota();
        try{
           
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_ActualizarMedicamento(?,?,?,?,?,?,?)}");
            enunciado.setInt(1, medicamentos.getId());
            enunciado.setString(2, medicamentos.getNombre());
            enunciado.setString(3, medicamentos.getDescripcion());
            enunciado.setInt(4, medicamentos.getStock());
            enunciado.setFloat(5, medicamentos.getPrecioUnitario());
            enunciado.setDate(6, Date.valueOf(medicamentos.getFechaVencimiento()));
            enunciado.setInt(7, medicamentos.getIdProveedor());
            enunciado.execute();
            cargarTablaMedicamentos();
            tablaMedicamentos.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
    
    public void eliminarMedicamentos(){
        medicamentos = cargarModeloMascota();
        try{
            CallableStatement enunciado = Conexion.getInstancia().getConexion().prepareCall("{call sp_EliminarMedicamento(?)}");
            enunciado.setInt(1, medicamentos.getId());
            enunciado.execute();
            cargarTablaMedicamentos();
            tablaMedicamentos.getSelectionModel().selectFirst();
        }catch(SQLException e){
            System.out.println(e);
            e.printStackTrace();
        }
    }
    
    public void limpiarTexto(){
        txtId.clear();
        txtNombre.clear();
        txtDescripcion.clear();
        txtStok.clear();
        txtPrecio.clear();
        dpFecha.setValue(null);
        cbxProveedor.getSelectionModel().clearSelection();
    }
    public void actulizarEstadoFormularo(estadoFormulario estado) {
        accion = estado;
        boolean activo = (estado == estadoFormulario.Agregar || estado == estadoFormulario.Editar);
        txtNombre.setDisable(!activo);
        txtDescripcion.setDisable(!activo);
        txtStok.setDisable(!activo);
        txtPrecio.setDisable(!activo);
        dpFecha.setDisable(!activo);
        cbxProveedor.setDisable(!activo);
        
        tablaMedicamentos.setDisable(activo);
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
    private void cambiarNuevoMedicamentos(){
        switch (accion) {
            case Ninguna:
                actulizarEstadoFormularo(estadoFormulario.Agregar);
                limpiarTexto();
                break;
            case Agregar:
                System.out.println("Accion de agregar");
                agregarMedicamentos();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
            case Editar:
                System.out.println("Accion de editar");
                editarMedicamentos();
                actulizarEstadoFormularo(estadoFormulario.Ninguna);
                break;
        }
    }
    @FXML
    private void cambiarEdicionCliente(){
        actulizarEstadoFormularo(estadoFormulario.Editar);
    }
    @FXML 
    private void cambiarCancelarEliminar(){
        if (accion == estadoFormulario.Ninguna) {
            eliminarMedicamentos();  
        }else{
            actulizarEstadoFormularo(estadoFormulario.Ninguna);
            tablaMedicamentos.getSelectionModel().selectFirst();
        }
    }
    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaMedicamentos.getSelectionModel().getSelectedIndex();
        if (indice < listarMedicamentos().size()-1) {
            tablaMedicamentos.getSelectionModel().select(indice+1);
            cargarMedicamentoFormulario();
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaMedicamentos.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaMedicamentos.getSelectionModel().select(indice-1);
            cargarMedicamentoFormulario();
        }
    }

        private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            // Modo buscar
            ArrayList<Medicamentos> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Medicamentos medicamentos : listaMedicamentoses) {
                if (medicamentos.getNombre().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(medicamentos);
                }
            }
            tablaMedicamentos.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaMedicamentos.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            // Modo cancelar
            tablaMedicamentos.setItems(FXCollections.observableArrayList(listaMedicamentoses));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}