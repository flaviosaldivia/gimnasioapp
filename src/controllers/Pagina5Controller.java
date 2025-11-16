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
 * Pagina5Controller
 * -----------------
 * Maneja la asignación de planes a un socio (persistencia real)
 */
public class Pagina5Controller {

    @FXML private TextField tfDNI;
    @FXML private DatePicker dpFecha;
    @FXML private ComboBox<String> cbPlanes;
    @FXML private Label lblInfo;

    private ObservableList<String> planesList = FXCollections.observableArrayList();

    public void initialize() {
        cargarPlanes();
    }

    private void cargarPlanes() {
        planesList.clear();

        try (Connection conn = DBUtil.getConnection()) {

            ResultSet rsCount = conn.createStatement()
                    .executeQuery("SELECT COUNT(*) AS total FROM PlanEntrenamiento");

            rsCount.next();
            int total = rsCount.getInt("total");

            if (total == 0) {
                String insert = """
                        INSERT INTO PlanEntrenamiento (nombre, descripcion) VALUES
                        ('Plan de Fuerza 1', 'Entrenamiento básico'),
                        ('Plan de Fuerza 2', 'Fuerza intermedia'),
                        ('Plan de Resistencia 1', 'Resistencia nivel 1'),
                        ('Plan de Resistencia 2', 'Resistencia nivel 2')
                        """;
                conn.createStatement().executeUpdate(insert);
            }

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT id_plan, nombre FROM PlanEntrenamiento");

            while (rs.next()) {
                planesList.add(rs.getInt("id_plan") + " - " + rs.getString("nombre"));
            }

            cbPlanes.setItems(planesList);

        } catch (Exception e) {
            lblInfo.setText("❌ Error cargando planes: " + e.getMessage());
        }
    }

    @FXML
    private void onVolver() throws IOException {
        SceneManager.switchTo("/fxml/pagina1.fxml");
    }

    @FXML
    private void onAsignarPlan() {

        try (Connection conn = DBUtil.getConnection()) {

            String dni = tfDNI.getText().trim();

            if (dni.isEmpty()) {
                lblInfo.setText("❌ DNI obligatorio.");
                return;
            }

            if (dpFecha.getValue() == null) {
                lblInfo.setText("❌ Debe seleccionar una fecha.");
                return;
            }

            String fecha = dpFecha.getValue().toString();

            if (cbPlanes.getValue() == null) {
                lblInfo.setText("❌ Seleccione un plan.");
                return;
            }

            int id_plan = Integer.parseInt(cbPlanes.getValue().split(" - ")[0]);

            var ps = conn.prepareStatement("SELECT id_socio FROM Socio WHERE dni = ?");
            ps.setString(1, dni);
            var rs = ps.executeQuery();

            if (!rs.next()) {
                lblInfo.setText("❌ No existe un socio con ese DNI.");
                return;
            }

            int id_socio = rs.getInt("id_socio");

            var ps2 = conn.prepareStatement(
                    "INSERT INTO Socio_Plan (id_socio, id_plan, fecha) VALUES (?, ?, ?)"
            );

            ps2.setInt(1, id_socio);
            ps2.setInt(2, id_plan);
            ps2.setString(3, fecha);

            ps2.executeUpdate();

            lblInfo.setText("✔ Plan asignado correctamente.");

            tfDNI.clear();
            dpFecha.setValue(null);
            cbPlanes.getSelectionModel().clearSelection();

        } catch (Exception e) {
            lblInfo.setText("❌ Error: " + e.getMessage());
        }
    }
}