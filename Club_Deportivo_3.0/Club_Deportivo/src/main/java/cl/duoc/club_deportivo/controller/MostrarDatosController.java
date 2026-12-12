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
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.IOException;

public class MostrarDatosController {

    @FXML private Button btnVolver;

    // --- Tab Jugadores ---
    @FXML private TextField txtBuscarJugId;
    @FXML private TableView<Jugador> tablaJugadores;
    @FXML private TableColumn<Jugador, Integer> colJugId;
    @FXML private TableColumn<Jugador, String> colJugCodigo;
    @FXML private TableColumn<Jugador, String> colJugNombre;
    @FXML private TableColumn<Jugador, String> colJugTipo;
    @FXML private TableColumn<Jugador, Integer> colJugGoles;
    @FXML private TableColumn<Jugador, Integer> colJugAsistencias;
    @FXML private TableColumn<Jugador, Integer> colJugSueldo;

    @FXML private TextField txtEditJugId;
    @FXML private TextField txtEditCodigo;
    @FXML private ComboBox<Representante> cmbEditRepresentante;
    @FXML private TextField txtEditJugNombre;
    @FXML private TextField txtEditPais;
    @FXML private TextField txtEditEdad;
    @FXML private ComboBox<String> cmbEditPierna;
    @FXML private TextField txtEditSueldoBase;
    @FXML private TextField txtEditBonusGol;
    @FXML private TextField txtEditBonusAsistencia;
    @FXML private TextField txtEditGoles;
    @FXML private TextField txtEditAsistencias;
    @FXML private Label lblEditEsp1;
    @FXML private TextField txtEditEsp1;
    @FXML private Label lblEditEsp2;
    @FXML private TextField txtEditEsp2;
    @FXML private CheckBox chkEditEstado;

    // --- Tab Representantes ---
    @FXML private TextField txtBuscarRepId;
    @FXML private TableView<Representante> tablaRepresentantes;
    @FXML private TableColumn<Representante, Integer> colRepId;
    @FXML private TableColumn<Representante, String> colRepRut;
    @FXML private TableColumn<Representante, String> colRepNombre;
    @FXML private TableColumn<Representante, Integer> colRepTelefono;

    @FXML private TextField txtEditRepId;
    @FXML private TextField txtEditRepRut;
    @FXML private TextField txtEditRepNombre;
    @FXML private TextField txtEditRepTelefono;

    private final JugadorDAO jugadorDao = new JugadorDAOMySql();
    private final RepresentanteDAO representanteDao = new RepresentanteDAOMySql();
    private final ObservableList<Jugador> listaJugadores = FXCollections.observableArrayList();
    private final ObservableList<Representante> listaRepresentantes = FXCollections.observableArrayList();
    private Jugador jugadorSeleccionado;

    @FXML
    public void initialize() {
        colJugId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colJugCodigo.setCellValueFactory(new PropertyValueFactory<>("codigoFicha"));
        colJugNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colJugTipo.setCellValueFactory(cell -> {
            Jugador j = cell.getValue();
            String tipo = (j instanceof Arquero) ? "Arquero"
                    : (j instanceof JugadorCampo) ? "Jugador de Campo" : "Delantero";
            return new SimpleStringProperty(tipo);
        });
        colJugGoles.setCellValueFactory(new PropertyValueFactory<>("goles"));
        colJugAsistencias.setCellValueFactory(new PropertyValueFactory<>("asistencias"));
        colJugSueldo.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().calcularRemuneracionTotal()).asObject()
        );
        tablaJugadores.setItems(listaJugadores);

        colRepId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colRepRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colRepNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colRepTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        tablaRepresentantes.setItems(listaRepresentantes);

        cmbEditPierna.getItems().addAll("Derecha", "Izquierda", "Ambidiestra");

        cargarTodosLosRepresentantes();
        cargarTodosLosJugadores();
    }

    // ==================== MÉTODOS JUGADORES ====================

    @FXML
    public void cargarTodosLosJugadores() {
        try {
            listaJugadores.setAll(jugadorDao.obtenerTodos());
            txtBuscarJugId.clear();
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void buscarJugadorEspecifico() {
        String textoId = txtBuscarJugId.getText().trim();
        if (textoId.isEmpty()) {
            mostrarAlerta("Campo Vacío", "Ingresa un ID para buscar.", Alert.AlertType.WARNING);
            return;
        }
        try {
            int id = Integer.parseInt(textoId);
            Jugador encontrado = null;
            for (Jugador j : jugadorDao.obtenerTodos()) {
                if (j.getId() == id) {
                    encontrado = j;
                    break;
                }
            }
            if (encontrado != null) {
                listaJugadores.setAll(encontrado);
            } else {
                listaJugadores.clear();
                mostrarAlerta("Sin Resultados", "No se encontró jugador con ID: " + id, Alert.AlertType.INFORMATION);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "El ID debe ser un número entero.", Alert.AlertType.ERROR);
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void seleccionarJugador() {
        jugadorSeleccionado = tablaJugadores.getSelectionModel().getSelectedItem();
        if (jugadorSeleccionado == null) {
            return;
        }

        txtEditJugId.setText(String.valueOf(jugadorSeleccionado.getId()));
        txtEditCodigo.setText(jugadorSeleccionado.getCodigoFicha());
        txtEditJugNombre.setText(jugadorSeleccionado.getNombreCompleto());
        txtEditPais.setText(jugadorSeleccionado.getPaisOrigen());
        txtEditEdad.setText(String.valueOf(jugadorSeleccionado.getEdad()));
        cmbEditPierna.setValue(jugadorSeleccionado.getPiernaHabil());
        txtEditSueldoBase.setText(String.valueOf(jugadorSeleccionado.getSueldoBase()));
        txtEditBonusGol.setText(String.valueOf(jugadorSeleccionado.getBonusGol()));
        txtEditBonusAsistencia.setText(String.valueOf(jugadorSeleccionado.getBonusAsistencia()));
        txtEditGoles.setText(String.valueOf(jugadorSeleccionado.getGoles()));
        txtEditAsistencias.setText(String.valueOf(jugadorSeleccionado.getAsistencias()));
        chkEditEstado.setSelected(jugadorSeleccionado.isEstado());

        for (Representante r : cmbEditRepresentante.getItems()) {
            if (r.getId() == jugadorSeleccionado.getRepresentante().getId()) {
                cmbEditRepresentante.setValue(r);
                break;
            }
        }

        if (jugadorSeleccionado instanceof Arquero a) {
            lblEditEsp1.setText("Altura (cm):");
            txtEditEsp1.setText(String.valueOf(a.getAlturaCm()));
            lblEditEsp2.setText("Tipo Guantes:");
            txtEditEsp2.setText(a.getTipoGuantes());
        } else if (jugadorSeleccionado instanceof JugadorCampo jc) {
            lblEditEsp1.setText("Precisión Pases (%):");
            txtEditEsp1.setText(String.valueOf(jc.getPrecisionPases()));
            lblEditEsp2.setText("Rol Táctico:");
            txtEditEsp2.setText(jc.getRolTactico());
        } else if (jugadorSeleccionado instanceof Delantero d) {
            lblEditEsp1.setText("Velocidad Punta:");
            txtEditEsp1.setText(String.valueOf(d.getVelocidadPunta()));
            lblEditEsp2.setText("Remates Arco:");
            txtEditEsp2.setText(String.valueOf(d.getRematesArco()));
        }
    }

    @FXML
    private void modificarJugador() {
        if (jugadorSeleccionado == null || txtEditJugId.getText().isEmpty()) {
            mostrarAlerta("Selección Requerida", "Selecciona un jugador de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        try {
            int id = Integer.parseInt(txtEditJugId.getText());
            String codigo = txtEditCodigo.getText().trim();
            String nombre = txtEditJugNombre.getText().trim();
            String pais = txtEditPais.getText().trim();
            int edad = Integer.parseInt(txtEditEdad.getText().trim());
            String pierna = cmbEditPierna.getValue();
            int sueldoBase = Integer.parseInt(txtEditSueldoBase.getText().trim());
            int bonusGol = Integer.parseInt(txtEditBonusGol.getText().trim());
            int bonusAsist = Integer.parseInt(txtEditBonusAsistencia.getText().trim());
            int goles = Integer.parseInt(txtEditGoles.getText().trim());
            int asistencias = Integer.parseInt(txtEditAsistencias.getText().trim());
            boolean estado = chkEditEstado.isSelected();
            Representante rep = cmbEditRepresentante.getValue();

            Jugador actualizado;
            if (jugadorSeleccionado instanceof Arquero) {
                actualizado = new Arquero(id, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, estado, rep,
                        Integer.parseInt(txtEditEsp1.getText().trim()), txtEditEsp2.getText().trim());
            } else if (jugadorSeleccionado instanceof JugadorCampo jc) {
                actualizado = new JugadorCampo(id, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, estado, rep,
                        jc.getPosicion(), txtEditEsp2.getText().trim(),
                        Double.parseDouble(txtEditEsp1.getText().trim()));
            } else {
                actualizado = new Delantero(id, codigo, nombre, pais, edad, pierna, sueldoBase,
                        bonusGol, bonusAsist, goles, asistencias, estado, rep,
                        Double.parseDouble(txtEditEsp1.getText().trim()), Integer.parseInt(txtEditEsp2.getText().trim()));
            }

            jugadorDao.actualizar(actualizado);
            cargarTodosLosJugadores();
            limpiarFormularioJugador();
            mostrarAlerta("Éxito", "Jugador modificado correctamente.", Alert.AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "Verifica los campos numéricos.", Alert.AlertType.WARNING);
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarAlerta("Error al Modificar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarJugador() {
        Jugador seleccionado = tablaJugadores.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Selección Requerida", "Selecciona un jugador de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        try {
            jugadorDao.eliminar(seleccionado.getId());
            cargarTodosLosJugadores();
            limpiarFormularioJugador();
            mostrarAlerta("Éxito", "Jugador eliminado correctamente.", Alert.AlertType.INFORMATION);
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarFormularioJugador() {
        jugadorSeleccionado = null;
        txtEditJugId.clear();
        txtEditCodigo.clear();
        txtEditJugNombre.clear();
        txtEditPais.clear();
        txtEditEdad.clear();
        txtEditSueldoBase.clear();
        txtEditBonusGol.clear();
        txtEditBonusAsistencia.clear();
        txtEditGoles.clear();
        txtEditAsistencias.clear();
        txtEditEsp1.clear();
        txtEditEsp2.clear();
        chkEditEstado.setSelected(false);
        tablaJugadores.getSelectionModel().clearSelection();
    }

    // ==================== MÉTODOS REPRESENTANTES ====================

    @FXML
    public void cargarTodosLosRepresentantes() {
        try {
            listaRepresentantes.setAll(representanteDao.obtenerTodos());
            cmbEditRepresentante.getItems().setAll(listaRepresentantes);
            txtBuscarRepId.clear();
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void buscarRepresentanteEspecifico() {
        String textoId = txtBuscarRepId.getText().trim();
        if (textoId.isEmpty()) {
            mostrarAlerta("Campo Vacío", "Ingresa un ID para buscar.", Alert.AlertType.WARNING);
            return;
        }
        try {
            int id = Integer.parseInt(textoId);
            Representante encontrado = null;
            for (Representante r : representanteDao.obtenerTodos()) {
                if (r.getId() == id) {
                    encontrado = r;
                    break;
                }
            }
            if (encontrado != null) {
                listaRepresentantes.setAll(encontrado);
            } else {
                listaRepresentantes.clear();
                mostrarAlerta("Sin Resultados", "No se encontró representante con ID: " + id, Alert.AlertType.INFORMATION);
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "El ID debe ser un número entero.", Alert.AlertType.ERROR);
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void seleccionarRepresentante() {
        Representante seleccionado = tablaRepresentantes.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            txtEditRepId.setText(String.valueOf(seleccionado.getId()));
            txtEditRepRut.setText(seleccionado.getRut());
            txtEditRepNombre.setText(seleccionado.getNombre());
            txtEditRepTelefono.setText(String.valueOf(seleccionado.getTelefono()));
        }
    }

    @FXML
    private void modificarRepresentante() {
        if (txtEditRepId.getText().isEmpty()) {
            mostrarAlerta("Selección Requerida", "Selecciona un representante de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        String rut = txtEditRepRut.getText().trim();
        String nombre = txtEditRepNombre.getText().trim();
        String telefonoTexto = txtEditRepTelefono.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || telefonoTexto.isEmpty()) {
            mostrarAlerta("Validación", "Todos los campos del representante son obligatorios.", Alert.AlertType.WARNING);
            return;
        }
        try {
            int id = Integer.parseInt(txtEditRepId.getText());
            int telefono = Integer.parseInt(telefonoTexto);
            Representante rep = new Representante(id, rut, nombre, telefono);
            representanteDao.actualizar(rep);
            cargarTodosLosRepresentantes();
            limpiarFormularioRepresentante();
            mostrarAlerta("Éxito", "Representante modificado correctamente.", Alert.AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            mostrarAlerta("Formato Incorrecto", "El teléfono debe contener solo números (9 dígitos).", Alert.AlertType.WARNING);
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarAlerta("Error al Modificar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void eliminarRepresentante() {
        Representante seleccionado = tablaRepresentantes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Selección Requerida", "Selecciona un representante de la tabla.", Alert.AlertType.WARNING);
            return;
        }
        try {
            representanteDao.eliminar(seleccionado.getId());
            cargarTodosLosRepresentantes();
            limpiarFormularioRepresentante();
            mostrarAlerta("Éxito", "Representante eliminado correctamente.", Alert.AlertType.INFORMATION);
        } catch (PersistenciaException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void limpiarFormularioRepresentante() {
        txtEditRepId.clear();
        txtEditRepRut.clear();
        txtEditRepNombre.clear();
        txtEditRepTelefono.clear();
        tablaRepresentantes.getSelectionModel().clearSelection();
    }

    // ==================== NAVEGACIÓN Y ALERTAS ====================

    @FXML
    private void onVolver() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/club_deportivo/main-menu.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnVolver.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menú Principal - Club Deportivo");
            stage.show();
        } catch (IOException e) {
            mostrarAlerta("Error de Navegación", "No se pudo volver al menú principal: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
