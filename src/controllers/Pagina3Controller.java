package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Entrenador;
import model.DatosInvalidosException;
import util.SceneManager;
import util.DBUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * Controlador de la página Registrar Entrenador.
 * Ahora usa la clase Entrenador (POO) y Validable.
 */
public class Pagina3Controller {

    @FXML private TextField tfNombre;
    @FXML private TextField tfApellido;
    @FXML private TextField tfEspecialidad;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField tfDNI;
    @FXML private TextField tfEmail;

    @FXML private Label lblInfo;

    @FXML
    private void onVolver() throws IOException {
        SceneManager.switchTo("/fxml/pagina2.fxml");
    }

    @FXML
    private void onAgregarEntrenador() {

        try {
            // Crear objeto del modelo
            Entrenador ent = new Entrenador(
                    tfNombre.getText(),
                    tfApellido.getText(),
                    dpFechaNacimiento.getValue().toString(),
                    tfDNI.getText(),
                    tfEspecialidad.getText(),
                    tfEmail.getText()
            );

            // Validación usando polimorfismo
            ent.validar();

            try (Connection conn = DBUtil.getConnection()) {
                String sql = """
                        INSERT INTO Entrenador
                        (nombre, apellido, especializacion, fecha_nacimiento, dni, email)
                        VALUES (?, ?, ?, ?, ?, ?)
                        """;

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, ent.getNombre());
                ps.setString(2, ent.getApellido());
                ps.setString(3, ent.getEspecializacion());
                ps.setString(4, ent.getFechaNacimiento());
                ps.setString(5, ent.getDni());
                ps.setString(6, ent.getEmail());
                ps.executeUpdate();

                lblInfo.setText("✔ Entrenador registrado correctamente.");
            }

        } catch (DatosInvalidosException e) {
            lblInfo.setText("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            lblInfo.setText("❌ Error al guardar: " + e.getMessage());
        }
    }
}
