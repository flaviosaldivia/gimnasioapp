package app;
import javafx.application.Application;
import javafx.stage.Stage;
import util.SceneManager;
/** Main - inicia JavaFX. */
public class Main extends Application {
    @Override public void start(Stage primaryStage) {
        try {
/** Inicializa la escena principal (pagina1). */
SceneManager.initialize(primaryStage); primaryStage.setTitle("Sistema para la Gestión de Entrenamientos en Gimnasios"); primaryStage.show(); }
        catch (Exception e) {
/** Manejo de excepciones al iniciar. */
e.printStackTrace(); }
    }
    public static void main(String[] args) { launch(args); }
}
