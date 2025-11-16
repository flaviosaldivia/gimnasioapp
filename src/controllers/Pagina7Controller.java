package controllers;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import util.SceneManager;
import java.io.IOException;
/** Login simulado */
public class Pagina7Controller {
    @FXML private TextField tfUser;
    @FXML private PasswordField pfPassword;
    @FXML private Button btnVolver;
    @FXML private Label lblInfo;
    @FXML private void onVolver() throws IOException { SceneManager.switchTo("/fxml/pagina1.fxml"); }
    @FXML private void onLogin() { String u=tfUser.getText(), p=pfPassword.getText(); if ("admin".equals(u)&&"admin".equals(p)) lblInfo.setText("Login correcto (simulado)."); else lblInfo.setText("Credenciales incorrectas."); }
    @FXML private void onRecuperar() { lblInfo.setText("Recuperación (simulada)."); }
}
