package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Socio;
import model.DatosInvalidosException;
import util.SceneManager;
import util.DBUtil;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Pagina4Controller {

    @FXML private TextField tfNombre;
    @FXML private TextField tfApellido;
    @FXML private DatePicker dpFechaNacimiento;
    @FXML private TextField tfDNI;
    @FXML private TextField tfTelefono;
    @FXML private TextField tfEmail;

    @FXML private Label lblInfo;

    @FXML
    private void onVolver() throws IOException {
        SceneManager.switchTo("/fxml/pagina2.fxml");
    }

    @FXML
    private void onAgregarSocio() {

        try {

            Socio socio = new Socio(
                    tfNombre.getText(),
                    tfApellido.getText(),
                    dpFechaNacimiento.getValue().toString(),
                    tfDNI.getText(),
                    tfTelefono.getText(),
                    tfEmail.getText()
            );

            socio.validar();

            try (Connection conn = DBUtil.getConnection()) {
                String sql = """
                        INSERT INTO Socio
                        (nombre, apellido, fecha_nacimiento, dni, telefono, email)
                        VALUES (?, ?, ?, ?, ?, ?)
                        """;

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, socio.getNombre());
                ps.setString(2, socio.getApellido());
                ps.setString(3, socio.getFechaNacimiento());
                ps.setString(4, socio.getDni());
                ps.setString(5, socio.getTelefono());
                ps.setString(6, socio.getEmail());
                ps.executeUpdate();

                lblInfo.setText("✔ Socio registrado correctamente.");
            }

        } catch (DatosInvalidosException e) {
            lblInfo.setText("❌ Datos inválidos: " + e.getMessage());
        } catch (Exception e) {
            lblInfo.setText("❌ Error al guardar: " + e.getMessage());
        }
    }
}