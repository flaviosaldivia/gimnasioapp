package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import util.DBUtil;
import util.SceneManager;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 * Pagina6Controller
 * -----------------
 * Asigna clases a un socio utilizando persistencia MySQL.
 */
public class Pagina6Controller {

    @FXML private TextField tfDNI;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<String> cbHora;
    @FXML private ComboBox<String> cbClases;
    @FXML private Label lblInfo;

    private ObservableList<String> clasesList = FXCollections.observableArrayList();

    public void initialize() {
        cargarClases();
        cargarHoras();   // ← NUEVO
    }

    private void cargarHoras() {
        cbHora.getItems().addAll(
                "08:00", "09:00", "10:00", "11:00",
                "12:00", "13:00", "14:00", "15:00",
                "16:00", "17:00", "18:00", "19:00",
                "20:00", "21:00", "22:00"
        );
    }

    private void cargarClases() {
        clasesList.clear();

        try (Connection conn = DBUtil.getConnection()) {

            ResultSet rsCount = conn.createStatement()
                    .executeQuery("SELECT COUNT(*) AS total FROM ClaseEntrenamiento");

            rsCount.next();
            int total = rsCount.getInt("total");

            if (total == 0) {
                String insert = """
                        INSERT INTO ClaseEntrenamiento (nombre, descripcion) VALUES
                        ('Funcional', 'Clase de entrenamiento funcional'),
                        ('Localizada', 'Tonificación por zonas'),
                        ('GAP', 'Glúteos Abdominales Piernas'),
                        ('Spinning', 'Ciclismo indoor')
                        """;
                conn.createStatement().executeUpdate(insert);
            }

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT id_clase, nombre FROM ClaseEntrenamiento");

            while (rs.next()) {
                clasesList.add(rs.getInt("id_clase") + " - " + rs.getString("nombre"));
            }

            cbClases.setItems(clasesList);

        } catch (Exception e) {
            lblInfo.setText("❌ Error cargando clases: " + e.getMessage());
        }
    }

    @FXML
    private void onVolver() throws IOException {
        SceneManager.switchTo("/fxml/pagina1.fxml");
    }

    @FXML
    private void onAsignarClase() {

        try (Connection conn = DBUtil.getConnection()) {

            String dni = tfDNI.getText().trim();

            if (dni.isEmpty()) {
                lblInfo.setText("❌ DNI obligatorio.");
                return;
            }

            if (dpFecha.getValue() == null) {
                lblInfo.setText("❌ Seleccione una fecha.");
                return;
            }

            if (cbHora.getValue() == null) {
                lblInfo.setText("❌ Seleccione una hora.");
                return;
            }

            if (cbClases.getValue() == null) {
                lblInfo.setText("❌ Seleccione una clase.");
                return;
            }

            String fecha = dpFecha.getValue().toString();
            String hora = cbHora.getValue();

            int id_clase = Integer.parseInt(cbClases.getValue().split(" - ")[0]);

            var ps = conn.prepareStatement("SELECT id_socio FROM Socio WHERE dni = ?");
            ps.setString(1, dni);
            var rs = ps.executeQuery();

            if (!rs.next()) {
                lblInfo.setText("❌ No existe un socio con ese DNI.");
                return;
            }

            int id_socio = rs.getInt("id_socio");

            var ps2 = conn.prepareStatement(
                    "INSERT INTO Socio_Clase (id_socio, id_clase, fecha, hora) VALUES (?, ?, ?, ?)"
            );

            ps2.setInt(1, id_socio);
            ps2.setInt(2, id_clase);
            ps2.setString(3, fecha);
            ps2.setString(4, hora);

            ps2.executeUpdate();

            lblInfo.setText("✔ Clase asignada correctamente.");

            tfDNI.clear();
            dpFecha.setValue(null);
            cbHora.getSelectionModel().clearSelection();
            cbClases.getSelectionModel().clearSelection();

        } catch (Exception e) {
            lblInfo.setText("❌ Error: " + e.getMessage());
        }
    }
}