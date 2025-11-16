package util;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
/** SceneManager - gestiona la navegación entre FXML. */
public class SceneManager {
    private static Stage primaryStage;
    /** Carga la pantalla inicial. */
    public static void initialize(Stage stage) throws IOException { primaryStage = stage;
    switchTo("/fxml/pagina1.fxml"); }

    public static void switchTo(String fxmlPath) throws IOException {
        Parent root = FXMLLoader.load(SceneManager.class.getResource(fxmlPath));
/** Carga el archivo .fxml. */
        Scene scene = new Scene(root, 1000, 700);
        scene.getStylesheets().add(SceneManager.class.getResource("/css/style.css").toExternalForm());
        primaryStage.setScene(scene);
    }
}
