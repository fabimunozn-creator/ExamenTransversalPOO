package cl.duoc.invaderzgames.controller;

import cl.duoc.invaderzgames.model.Renta;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;

public class RentaController {

    @FXML
    private AnchorPane anchorConsola;
    @FXML
    private AnchorPane anchorVideojuego;
    @FXML
    private RadioButton radioCartucho;
    @FXML
    private RadioButton radioDisco;
    @FXML
    private RadioButton radioVideojuego;
    @FXML
    private RadioButton radioConsola;
    @FXML
    private Label labelJuegosActivos;
    @FXML
    private Label labelConsolasActivas;
    @FXML
    private ComboBox<String> comboGenero;
    @FXML
    private CheckBox checkManual;
    @FXML
    private ToggleGroup groupDiscoCartucho;
    @FXML
    private ToggleGroup groupJuegoConsola;
    @FXML
    private TextField fieldID;
    @FXML
    private TextField fieldNomProducto;
    @FXML
    private TextField fieldPrecioDia;
    @FXML
    private ComboBox<String> comboPlataforma;
    @FXML
    private DatePicker dateFechaArriendo;
    @FXML
    private ComboBox<String> comboEstadoArriendo;
    @FXML
    private ComboBox<String> comboTipoCableado;
    @FXML
    private TextField fieldNumControles;
    @FXML
    private Button buttonRegistrar;
    @FXML
    private TextField fieldRut;
    @FXML
    private TextField fieldNomCliente;
    @FXML
    private TextField fieldCorreoCliente;
    @FXML
    private TextField fieldTelefonoCliente;
    @FXML
    private Label labelCostoFinal;
    @FXML
    private TextField fieldDiasArriendo;
    @FXML
    private TableView<Renta> tableRentas;
    @FXML
    private TableColumn<Renta, String> colID;
    @FXML
    private TableColumn<Renta, String> colTipo;
    @FXML
    private TableColumn<Renta, String> colProducto;
    @FXML
    private TableColumn<Renta, String> colPlataforma;
    @FXML
    private TableColumn<Renta, String> colDetalles;
    @FXML
    private TableColumn<Renta, String> colCliente;
    @FXML
    private TableColumn<Renta, Integer> colDias;
    @FXML
    private TableColumn<Renta, Double> colTotal;
    @FXML
    private TableColumn<Renta, String> colEstado;
    @FXML
    private TableColumn<Renta, String> colButton; //Esto es para hacer botones dentro de los table view si es que se puede

    ArrayList<Renta> rentas = new ArrayList<>();

    private void initialize() {
        if (radioVideojuego.isSelected()) {
            anchorConsola.setDisable(true);
        } else if (radioConsola.isSelected()) {
            anchorVideojuego.setDisable(true);
        }
        comboPlataforma.getItems().addAll("SNES", "Mega Drive", "Nintendo NES", "GameBoy Color", "Atari 5200");
        comboGenero.getItems().addAll("Plataformas", "Acción", "RPG", "Lucha", "Deportes");
        comboTipoCableado.getItems().addAll("AV Compuesto", "HDMI Adaptado", "RF");
    }

    private void cargarTabla(){

    }

    private void limpiar(){

    }

    private void mostrarMensaje(){

    }

    @FXML
    protected void registrarRenta() {
        Renta r;


    }
}
