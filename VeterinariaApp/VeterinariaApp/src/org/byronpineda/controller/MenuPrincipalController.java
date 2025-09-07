/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package org.byronpineda.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import org.byronpineda.system.Main;
 
/**
* FXML Controller class
*
* @author informatica
*/
public class MenuPrincipalController implements Initializable {
    @FXML private MenuItem btnCerrar, btnAcercade;
    @FXML private Button btnCliente, btnMascota, btnFactura, btnEmpleado,btnConsulta, btnCompra, btnCita, btnAuditoria, btnReceta,
            btnVeterinaria,btnVacunacion,btnTratamiento, btnProveedore,btnMedicamento,btnVacuna;
    private Main principal;

    public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    @FXML
    public void clickManejadorEventos(ActionEvent evento){
        if (evento.getSource() == btnCerrar) {
            principal.getInicioView();
        }else if (evento.getSource() == btnAcercade) {
            principal.escenaAAcercaDe();
        }
    }
    @FXML
    public void btnMenuPrincipal(ActionEvent evento){
        if (evento.getSource() == btnCliente) {
            principal.getClientesView();
        }else if (evento.getSource() == btnMascota) {
            principal.escenaAMascota();
        }else if (evento.getSource() == btnFactura) {
            principal.escenaAFactura();
        }else if (evento.getSource() == btnEmpleado) {
            principal.escenaAEmpleado();
        }else if (evento.getSource() == btnConsulta) {
            principal.escenaAConsulta();
        }else if (evento.getSource() == btnCompra) {
            principal.escenaACompra();
        }else if (evento.getSource() == btnCita) {
            principal.escenaACita();
        }else if (evento.getSource() == btnAuditoria) {
            principal.escenaAAuditoria();
        }else if (evento.getSource() == btnVeterinaria) {
            principal.escenaAVeterinaria();
        }else if (evento.getSource() == btnMedicamento) {
            principal.escenaAMedicamento();
        }else if (evento.getSource() == btnVacunacion) {
            principal.escenaAVacunacion();
        }else if (evento.getSource() == btnTratamiento) {
            principal.escenaATratamiento();
        }else if (evento.getSource() == btnProveedore) {
            principal.escenaAProveedore();
        }else if (evento.getSource() == btnReceta) {
            principal.escenaAReceta();
        }else if (evento.getSource() == btnVacuna) {
            principal.escenaAVacuna();
        }
    }
}