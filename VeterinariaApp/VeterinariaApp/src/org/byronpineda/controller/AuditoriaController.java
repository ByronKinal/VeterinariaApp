/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package org.byronpineda.controller;

import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;
import java.sql.Date;


import java.sql.CallableStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;


import javafx.collections.ObservableList;
import javafx.collections.FXCollections;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import org.byronpineda.database.Conexion;
import org.byronpineda.model.Auditoria;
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
public class AuditoriaController implements Initializable {
    @FXML private Button btnBuscar;
    @FXML private TableView<Auditoria> tablaAuditoria;
    @FXML private TableColumn colId,colIDCliente, colFecha, colUsuario, colAccion;
    @FXML private TextField txtBuscar;
    
    //Los datos de javaFx se denominan colecciones
    //Coleccion(Lista)(Arreglo): ObservableList
    private ObservableList<Auditoria> listarAuditoria;
    private Main principal;
    private Auditoria modeloAuditoria;
    private enum Acciones {Eliminar,Ninguna};
    private Acciones accion = Acciones.Ninguna; 
    
    
    
    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        setFormatoColumnaModelo();
        cargarDatos();
    }
    
    public void setFormatoColumnaModelo(){
        colId.setCellValueFactory(new PropertyValueFactory<Auditoria, Integer>("idAuditoria"));
        colIDCliente.setCellValueFactory(new PropertyValueFactory<Auditoria, Integer>("idCliente"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<Auditoria, String>("usuario"));
        colAccion.setCellValueFactory(new PropertyValueFactory<Auditoria, String>("accion"));
        colFecha.setCellValueFactory(new PropertyValueFactory<Auditoria, LocalDate>("fecha"));  
    }
    
    public void cargarDatos(){
        listarAuditoria = FXCollections.observableArrayList(listarAuditoria());
        tablaAuditoria.setItems(listarAuditoria);
        tablaAuditoria.getSelectionModel().selectFirst();
    }
    

    
public ArrayList<Auditoria> listarAuditoria(){
    ArrayList<Auditoria> auditorias = new ArrayList<>();
    try {
        Connection conexionv = Conexion.getInstancia().getConexion();
        Statement enunciado = conexionv.createStatement();
        ResultSet resultado = enunciado.executeQuery("SELECT * FROM auditoria_clientes");
        while (resultado.next()) {
            auditorias.add(new Auditoria(
                resultado.getInt("idAuditoria"),
                resultado.getInt("idCliente"),
                resultado.getDate("fecha").toLocalDate(),
                resultado.getString("usuario"),
                resultado.getString("accion")));
        }
    } catch (SQLException e) {
        System.out.println("Error al cargar: " + e.getMessage());
        e.printStackTrace(); // Para más detalles del error
    }
    return auditorias;
}

    
    
    public void btnRegresarActionEvent(ActionEvent evento){
        System.out.println("Regreo a Menu Principal");
        principal.getMenuPrincipalView();
    }

    @FXML
    private void btnSiguienteAccion(){
        //en donde estamos (index), comprobar no estar fuera de la lista, 
        //select se mueve segun el index (select +1)
        int indice = tablaAuditoria.getSelectionModel().getSelectedIndex();
        if (indice < listarAuditoria().size()-1) {
            tablaAuditoria.getSelectionModel().select(indice+1);
        }
    }
    @FXML
    private void btnAnteriorAccion(){
        int indice = tablaAuditoria.getSelectionModel().getSelectedIndex();
        if (indice > 0) {
            tablaAuditoria.getSelectionModel().select(indice-1);
        }
    }
        
    private boolean buscando = false;
    @FXML
    private void btnBuscarPorNombre() {
        if (!buscando) {
            ArrayList<Auditoria> resultadoBusqueda = new ArrayList<>();
            String nombreBuscado = txtBuscar.getText();

            for (Auditoria auditoria : listarAuditoria) {
                if (auditoria.getAccion().toLowerCase().contains(nombreBuscado.toLowerCase())) {
                    resultadoBusqueda.add(auditoria);
                }
            }
            tablaAuditoria.setItems(FXCollections.observableArrayList(resultadoBusqueda));
            if (resultadoBusqueda.isEmpty()) {
                tablaAuditoria.getSelectionModel().clearSelection();
            }
            
            btnBuscar.setText("Cancelar");
            buscando = true;
        } else {
            tablaAuditoria.setItems(FXCollections.observableArrayList(listarAuditoria));
            txtBuscar.setText("");
            btnBuscar.setText("Buscar");
            buscando = false;
        }
    }
}