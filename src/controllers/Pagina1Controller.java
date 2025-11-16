package controllers;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import util.SceneManager;
import java.io.IOException;
/** Pagina1Controller - botones centrados y navegación corregida. */
public class Pagina1Controller {
    @FXML private Button btnRegistrar, btnIngresar, btnAsignarPlan, btnAsignarClase;
    @FXML private Label lblWelcome;
    public void initialize(){ lblWelcome.setText("Bienvenido Admin"); }
    @FXML private void onRegistrar() throws IOException { SceneManager.switchTo("/fxml/pagina2.fxml"); }
    @FXML private void onIngresar() throws IOException { SceneManager.switchTo("/fxml/pagina7.fxml"); }
    @FXML private void onAsignarPlan() throws IOException { SceneManager.switchTo("/fxml/pagina5.fxml"); }
    @FXML private void onAsignarClase() throws IOException { SceneManager.switchTo("/fxml/pagina6.fxml"); }
}
