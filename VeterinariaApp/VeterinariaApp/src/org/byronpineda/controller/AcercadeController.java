/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.byronpineda.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import org.byronpineda.system.Main;

/**
 *
 * @author c3lun
 */
public class AcercadeController implements Initializable {
        private Main principal;
        public void setPrincipal(Main principal) {
        this.principal = principal;
    }
    public void btnRegresarActionEvent(ActionEvent evento){
        principal.getMenuPrincipalView();
        
    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
}
