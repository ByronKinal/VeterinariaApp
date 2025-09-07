package org.byronpineda.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import org.byronpineda.model.RegistroUsuarios;
import org.byronpineda.system.Main;
import java.net.URL;
import java.util.ResourceBundle;

public class RegistrarseController implements Initializable {
    private Main principal;

    public void setPrincipal(Main principal) {
        this.principal = principal;
    }

    @FXML private Button btnRegistrarse;
    @FXML private TextField txtNombreUsuario;
    @FXML private TextField txtContraseña; // Cambiado a PasswordField para mayor seguridad
    @FXML private Label mensaje;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        mensaje.setVisible(false);
    }

    @FXML
    public void clickRegistrarse() {
        String usuario = txtNombreUsuario.getText().trim();
        String contrasena = txtContraseña.getText().trim();

        // Validación de campos vacíos
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            mostrarMensaje("Debe completar todos los campos");
            return;
        }

        // Verificar si el usuario ya existe
        if (RegistroUsuarios.existeUsuario(usuario)) {
            mostrarMensaje("El usuario ya existe");
            return;
        }

        try {
            // Guardar en ArrayList y en la base de datos
            RegistroUsuarios.registroNuevo(usuario, contrasena);
            mostrarMensaje("Registro exitoso");
            
            // Limpiar campos después del registro
            txtNombreUsuario.clear();
            txtContraseña.clear();
            
            // Redirigir a la vista de inicio
            principal.getInicioView();
            
        } catch (Exception e) {
            mostrarMensaje("Error al registrar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void mostrarMensaje(String texto) {
        mensaje.setText(texto);
        mensaje.setVisible(true);
    }

    @FXML
    public void volverInicio() {
        principal.getInicioView();
    }
}