package org.byronpineda.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import org.byronpineda.model.RegistroUsuarios;
import org.byronpineda.system.Main;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.scene.control.Label;

public class InicioController implements Initializable {
    private Main principal;

    public void setPrincipal(Main principal) {
        this.principal = principal;
    }

    @FXML private Button btnSesion;
    @FXML private Button btnRegistros;
    @FXML private Button btnSalir;
    @FXML private TextField txtNombreUsuario;
    @FXML private Label mensaje;
    @FXML private TextField txtContraseña;

    @Override
    public void initialize(URL url, ResourceBundle rb) {}

    @FXML
    public void clickManejadorEventos(javafx.event.ActionEvent evento) {
        if (evento.getSource() == btnSalir) {
            System.exit(0);
        } else if (evento.getSource() == btnRegistros) {
            principal.getRegistrarseView();
        } else if (evento.getSource() == btnSesion) {
            String usuario = txtNombreUsuario.getText();
            String contrasena = txtContraseña.getText();

            if (RegistroUsuarios.verificar(usuario, contrasena)) {
                System.out.println("Inicio de sesión exitoso");
                principal.getMenuPrincipalView();
            } else {
                mensaje.setVisible(true);
                System.out.println("Credenciales incorrectas");
            }
        }
    }
}