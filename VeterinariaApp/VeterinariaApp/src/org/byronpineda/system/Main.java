/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package org.byronpineda.system;

import java.io.IOException;
import java.io.InputStream;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.byronpineda.controller.AcercadeController;
import org.byronpineda.controller.AuditoriaController;
import org.byronpineda.controller.CitaController;
import org.byronpineda.controller.ClienteController;
import org.byronpineda.controller.CompraController;
import org.byronpineda.controller.ConsultaController;
import org.byronpineda.controller.EmpleadoController;
import org.byronpineda.controller.FacturaController;
import org.byronpineda.controller.InicioController;
import org.byronpineda.controller.MascotaController;
import org.byronpineda.controller.MedicamentoController;
import org.byronpineda.controller.MenuPrincipalController;
import org.byronpineda.controller.ProveedorViewController;
import org.byronpineda.controller.RecetaController;
import org.byronpineda.controller.RegistrarseController;
import org.byronpineda.controller.TratamientoController;
import org.byronpineda.controller.VacunaController;
import org.byronpineda.controller.VacunacionController;
import org.byronpineda.controller.VeterinarioController;

/**
 *
 * @author informatica
 */
public class Main extends Application{
    private Stage escenarioPrincipal;
    private static String URL = "/org/byronpineda/view/";
    private Scene siguienteEscena;
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        this.escenarioPrincipal = stage;
        stage.setTitle("Veterinaria");
        Image icono = new javafx.scene.image.Image("/org/byronpineda/imagen/Icono.png");
        stage.getIcons().add(icono);
        getInicioView();
        stage.show();
    }
    
    
    public Initializable cambiarEscena(String fxml) throws IOException{
        Initializable interfazDeCambio = null;
        FXMLLoader cargadorFXML = new FXMLLoader();
        InputStream archivoFXML = Main.class.getResourceAsStream(URL +fxml);
        cargadorFXML.setBuilderFactory(new JavaFXBuilderFactory());
        cargadorFXML.setLocation(Main.class.getResource(URL + fxml));
        siguienteEscena = new Scene(cargadorFXML.load(archivoFXML));
        escenarioPrincipal.setScene(siguienteEscena);
        escenarioPrincipal.sizeToScene();// se acopla a las dimensiones de la 
        interfazDeCambio = cargadorFXML.getController();
        return interfazDeCambio; 
    }
    
    public void getInicioView() {
        try {
            InicioController control = (InicioController) cambiarEscena("InicioView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
    }
    
    public void getMenuPrincipalView(){
        try {
            MenuPrincipalController control = (MenuPrincipalController) cambiarEscena("MenuPrincipalView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
    }
    
    public void getClientesView(){
        try {
            ClienteController control = (ClienteController) cambiarEscena("ClienteView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
    }
    
    public void getRegistrarseView(){
        try {
            RegistrarseController control = (RegistrarseController) cambiarEscena("RegistrarseView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
    }


   public void escenaAVacuna(){
        try {
            VacunaController control = (VacunaController) cambiarEscena("VacunaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }

   public void escenaAMascota(){
        try {
            MascotaController control = (MascotaController) cambiarEscena("MascotaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }

   public void escenaAAcercaDe(){
        try {
            AcercadeController control = (AcercadeController) cambiarEscena("AcercadeView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAFactura(){
        try {
            FacturaController control = (FacturaController) cambiarEscena("FacturaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAEmpleado(){
        try {
            EmpleadoController control = (EmpleadoController) cambiarEscena("EmpleadoView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAConsulta(){
        try {
            ConsultaController control = (ConsultaController) cambiarEscena("ConsultaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaACompra(){
        try {
            CompraController control = (CompraController) cambiarEscena("CompraView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaACita(){
        try {
            CitaController control = (CitaController) cambiarEscena("CitaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAAuditoria(){
        try {
            AuditoriaController control = (AuditoriaController) cambiarEscena("AuditoriaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAReceta(){
        try {
            RecetaController control = (RecetaController) cambiarEscena("RecetaView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAVeterinaria(){
        try {
            VeterinarioController control = (VeterinarioController) cambiarEscena("VeterinarioView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAMedicamento(){
        try {
            MedicamentoController control = (MedicamentoController) cambiarEscena("MedicamentoView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAVacunacion(){
        try {
            VacunacionController control = (VacunacionController) cambiarEscena("VacunacionView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaATratamiento(){
        try {
            TratamientoController control = (TratamientoController) cambiarEscena("TratamientoView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
   public void escenaAProveedore(){
        try {
            ProveedorViewController control = (ProveedorViewController) cambiarEscena("ProveedorView.fxml");
            control.setPrincipal(this);
        } catch (IOException ex) {
            System.out.println("Error al cambiar"+ ex);
            ex.printStackTrace();
        }
   }
}