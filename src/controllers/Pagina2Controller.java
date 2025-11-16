package controllers;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import util.SceneManager;
import java.io.IOException;
/** Pagina2Controller - seleccion de registro. */
public class Pagina2Controller {
    @FXML private Button btnVolver, btnAgregarEntrenador, btnAgregarSocio;
    @FXML private Label lblWelcome;
    public void initialize(){ lblWelcome.setText("Bienvenido Admin"); }
    @FXML private void onVolver() throws IOException { SceneManager.switchTo("/fxml/pagina1.fxml"); }
    @FXML private void onAgregarEntrenador() throws IOException { SceneManager.switchTo("/fxml/pagina3.fxml"); }
    @FXML private void onAgregarSocio() throws IOException { SceneManager.switchTo("/fxml/pagina4.fxml"); }
}
