package cl.duoc.invaderzgames.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RentaController {

    private Label labelJuegosActivos;

    private Label labelConsolasActivas;

    private ComboBox comboGénero;

    private CheckBox checkManual;

    private ToggleGroup groupDiscoCartucho;

    private ToggleGroup groupJuegoConsola;

    private TextField fieldID;

    private TextField fieldNomProducto;

    private TextField fieldPrecioDia;

    private ComboBox comboPlataforma;

    private DatePicker dateFechaArriendo;

    private ComboBox comboEstadoArriendo;

    private ComboBox comboTipoCableado;

    private TextField fieldNumControles;

    private Button buttonRegistrar;

    private TextField fieldRut;

    private TextField fieldNomCliente;

    private TextField fieldCorreoCliente;

    private TextField fieldTelefonoCliente;

    private Label labelCostoFinal;

    private TextField fieldDiasArriendo;

    private TableView tableRentas;

    private TableColumn colID;

    private TableColumn colTipo;

    private TableColumn colProducto;

    private TableColumn colPlataforma;

    private TableColumn colDetalles;

    private TableColumn colCliente;

    private TableColumn colDias;

    private TableColumn colTotal;

    private TableColumn colEstado;

    private TableColumn colButton;
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    public void registrarRenta(ActionEvent actionEvent) {
    }
}
