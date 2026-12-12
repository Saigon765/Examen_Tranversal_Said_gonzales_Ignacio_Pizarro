package cl.duoc.club_deportivo.controller;

import cl.duoc.club_deportivo.dao.JugadorDAO;
import cl.duoc.club_deportivo.dao.JugadorDAOMySql;
import cl.duoc.club_deportivo.dao.PersistenciaException;
import cl.duoc.club_deportivo.dao.RepresentanteDAO;
import cl.duoc.club_deportivo.dao.RepresentanteDAOMySql;
import cl.duoc.club_deportivo.model.Arquero;
import cl.duoc.club_deportivo.model.Delantero;
import cl.duoc.club_deportivo.model.Jugador;
import cl.duoc.club_deportivo.model.JugadorCampo;
import cl.duoc.club_deportivo.model.Representante;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Optional;

public class MainMenuController {

    // Panel Representante
    @FXML private VBox panelRepresentante;
    @FXML private TextField txtRepRut;
    @FXML private TextField txtRepNombre;
    @FXML private TextField txtRepTelefono;

    // Panel Jugador
    @FXML private VBox panelJugador;
    @FXML private ComboBox<String> cmbTipoJugador;
    @FXML private ComboBox<Representante> cmbRepresentante;
    @FXML private TextField txtCodigoFicha;
    @FXML private TextField txtJugNombre;
    @FXML private TextField txtPaisOrigen;
    @FXML private TextField txtEdad;
    @FXML private ComboBox<String> cmbPiernaHabil;
    @FXML private TextField txtSueldoBase;
    @FXML private TextField txtBonusGol;
    @FXML private TextField txtBonusAsistencia;
    @FXML private TextField txtGoles;
    @FXML private TextField txtAsistencias;
    @FXML private Label lblEsp1;
    @FXML private TextField txtEsp1;
    @FXML private Label lblEsp2;
    @FXML private TextField txtEsp2;

    private final RepresentanteDAO representanteDao = new RepresentanteDAOMySql();
    private final JugadorDAO jugadorDao = new JugadorDAOMySql();

    @FXML
    public void initialize() {
        cmbTipoJugador.getItems().addAll("Arquero", "Jugador de Campo", "Delantero");
        cmbTipoJugador.getSelectionModel().selectFirst();
        cmbPiernaHabil.getItems().addAll("Derecha", "Izquierda", "Ambidiestra");
        cmbPiernaHabil.getSelectionModel().selectFirst();
        onCambioTipoJugador();
    }

    @FXML
    private void mostrarFormularioRepresentante() {
        panelJugador.setVisible(false);
        panelRepresentante.setVisible(true);
    }

    @FXML
    private void mostrarFormularioJugador() {
        try {
            cmbRepresentante.getItems().setAll(representanteDao.obtenerTodos());
            if (cmbRepresentante.getItems().isEmpty()) {
                mostrarAlerta("Sin Representantes", "Primero debes registrar al menos un representante.", Alert.AlertType.WARNING);
                return;
            }
            cmbRepresentante.getSelectionModel().selectFirst();
            panelRepresentante.setVisible(false);
            panelJugador.setVisible(true);
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void onCambioTipoJugador() {
        String tipo = cmbTipoJugador.getValue();
        if ("Arquero".equals(tipo)) {
            lblEsp1.setText("Altura (165-210 cm):");
            lblEsp2.setText("Tipo Guantes:");
        } else if ("Jugador de Campo".equals(tipo)) {
            lblEsp1.setText("Precisión Pases (%):");
            lblEsp2.setText("Rol Táctico:");
        } else {
            lblEsp1.setText("Velocidad Punta:");
            lblEsp2.setText("Remates al Arco:");
        }
    }

    @FXML
    private void cancelarIngreso() {
        limpiarCampos();
        panelRepresentante.setVisible(false);
        panelJugador.setVisible(false);
    }

    @FXML
    private void guardarRepresentante() {
        String rut = txtRepRut.getText().trim();
        String nombre = txtRepNombre.getText().trim();
        String telefonoTexto = txtRepTelefono.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || telefonoTexto.isEmpty()) {
            mostrarAlerta("Validación", "Todos los campos del representante son obligatorios.", Alert.AlertType.WARNING);
            return;
        }
        try {
            int telefono = Integer.parseInt(telefonoTexto);
            Representante rep = new Representante(0, rut, nombre, telefono);
            representanteDao.insertar(rep);
            mostrarAlerta("Éxito", "Representante guardado correctamente.", Alert.AlertType.INFORMATION);
            cancelarIngreso();
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "El teléfono debe contener solo números (9 dígitos).", Alert.AlertType.WARNING);
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarAlerta("Error al Guardar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void guardarJugador() {
        try {
            String tipo = cmbTipoJugador.getValue();
            Representante rep = cmbRepresentante.getValue();
            String codigo = txtCodigoFicha.getText().trim();
            String nombre = txtJugNombre.getText().trim();
            String pais = txtPaisOrigen.getText().trim();
            int edad = Integer.parseInt(txtEdad.getText().trim());
            String pierna = cmbPiernaHabil.getValue();
            int sueldoBase = Integer.parseInt(txtSueldoBase.getText().trim());
            int bonusGol = Integer.parseInt(txtBonusGol.getText().trim());
            int bonusAsist = Integer.parseInt(txtBonusAsistencia.getText().trim());
            int goles = Integer.parseInt(txtGoles.getText().trim());
            int asistencias = Integer.parseInt(txtAsistencias.getText().trim());

            Jugador jugador;
            if ("Arquero".equals(tipo)) {
                int altura = Integer.parseInt(txtEsp1.getText().trim());
                String guantes = txtEsp2.getText().trim();
                jugador = new Arquero(0, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, true, rep, altura, guantes);
            } else if ("Jugador de Campo".equals(tipo)) {
                double precision = Double.parseDouble(txtEsp1.getText().trim());
                String rolTactico = txtEsp2.getText().trim();
                jugador = new JugadorCampo(0, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, true, rep,
                        JugadorCampo.TIPO, rolTactico, precision);
            } else {
                double velocidad = Double.parseDouble(txtEsp1.getText().trim());
                int remates = Integer.parseInt(txtEsp2.getText().trim());
                jugador = new Delantero(0, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, true, rep, velocidad, remates);
            }

            jugadorDao.insertar(jugador);
            mostrarAlerta("Éxito", "Jugador guardado correctamente.", Alert.AlertType.INFORMATION);
            cancelarIngreso();
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "Revisa que los campos numéricos tengan números válidos.", Alert.AlertType.WARNING);
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarAlerta("Validación / Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void abrirVentanaMostrarDatos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/club_deportivo/mostrar-datos.fxml"));
            Parent root = loader.load();

            Stage stageMostrar = new Stage();
            stageMostrar.setTitle("Mostrar Datos - Club Deportivo");
            stageMostrar.setScene(new Scene(root));

            Stage stagePrincipal = (Stage) panelJugador.getScene().getWindow();
            stagePrincipal.hide();
            stageMostrar.setOnCloseRequest(event -> stagePrincipal.show());

            stageMostrar.show();
        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo abrir la ventana Mostrar Datos: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void salir() {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar Salida");
        alerta.setHeaderText(null);
        alerta.setContentText("¿Está seguro de que desea salir de la aplicación?");

        Optional<ButtonType> resultado = alerta.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            Platform.exit();
            System.exit(0);
        }
    }

    private void limpiarCampos() {
        txtRepRut.clear();
        txtRepNombre.clear();
        txtRepTelefono.clear();
        txtCodigoFicha.clear();
        txtJugNombre.clear();
        txtPaisOrigen.clear();
        txtEdad.clear();
        txtSueldoBase.clear();
        txtBonusGol.clear();
        txtBonusAsistencia.clear();
        txtGoles.clear();
        txtAsistencias.clear();
        txtEsp1.clear();
        txtEsp2.clear();
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

}
