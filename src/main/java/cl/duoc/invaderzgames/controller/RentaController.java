package cl.duoc.invaderzgames.controller;

import cl.duoc.invaderzgames.model.*;
import cl.duoc.invaderzgames.repository.InvadergamesRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class RentaController {

    @FXML
    private Button buttonBuscCliente;
    @FXML
    private AnchorPane anchorCliente;
    @FXML
    private TextField fieldBuscar;
    @FXML
    private Button buttonBuscar;
    @FXML
    private Button buttonEliminar;
    @FXML
    private Button buttonEditar;
    @FXML
    private Label labelMensaje;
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
    //@FXML
    //private TableColumn<Renta, String> colButton; //Esto es para hacer botones dentro de los table view si es que se puede

    ArrayList<Renta> rentas = new ArrayList<>();
    boolean editando = false;


    GestorRentasYClientes gryc = new GestorRentasYClientes();

    public RentaController() throws SQLException {
    }

    private void cargarTabla(){
        try {

            colID.setCellValueFactory(new PropertyValueFactory<>("id"));
            colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
            colProducto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
            colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));
            colDetalles.setCellValueFactory(new PropertyValueFactory<>("detalles"));
            colCliente.setCellValueFactory(new PropertyValueFactory<>("datos"));
            colDias.setCellValueFactory(new PropertyValueFactory<>("diasArriendo"));
            colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
            colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoArriendo"));
            //colButton.setCellValueFactory(new PropertyValueFactory<>(""));


            ObservableList<Renta> datos = FXCollections.observableArrayList(new InvadergamesRepository().obtenerRentas());
            tableRentas.setItems(datos);

            tableRentas.refresh(); //Esto no lo vimos en clase

            gryc.setRentas();
            labelJuegosActivos.setText(gryc.getNumVideojuegos() + " de 15");
            labelConsolasActivas.setText(gryc.getNumConsolas() + " de 6");

            System.out.println("GRYC NUMERO DE JUEGOS = " + gryc.getNumVideojuegos());
            System.out.println("GRYC NUMERO DE CONSOLAS = " + gryc.getNumConsolas());
        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    public void initialize() {
        try {

            cargarTabla();

            Cliente cli = new Cliente("985896895", "Daniel López Mendoza", "988452478", "danilopez@gmail.com");
            ConsolaRetro cr = new ConsolaRetro("CON-0001", "Consola SNES", "SNES", 1, LocalDate.of(2026, 2, 27), "Reservado", 11111, cli, 2, "RF");
            ConsolaRetro cr2 = new ConsolaRetro("CON-0002", "Consola SEGA", "Mega Drive", 1, LocalDate.of(2026, 2, 25), "Reservado", 10111, cli, 2, "RF");
            ConsolaRetro cr3 = new ConsolaRetro("CON-0003", "Consola Nintendo", "Nintendo NES", 1, LocalDate.of(2026, 2, 27), "Reservado", 9111, cli, 2, "RF");
            ConsolaRetro cr4 = new ConsolaRetro("CON-0001", "Consola SEGA", "Mega Drive", 1, LocalDate.of(2001, 2, 27), "Reservado", 31111, cli, 2, "RF");
            Videojuego vi = new Videojuego("JUE-0001", "Sonic The Hedgehog", "Mega Drive", 3, LocalDate.of(2001, 2, 27), "Reservado", 31111, cli, "Disco", "Plataforma", true);
            Videojuego vi2 = new Videojuego("JUE-0003", "Super Mario World", "SNES", 3, LocalDate.of(2016, 2, 27), "Reservado", 31111, cli, "Disco", "Plataforma", true);
            rentas.add(cr);
            rentas.add(cr2);
            rentas.add(cr3);
            rentas.add(cr4);
            rentas.add(vi);
            rentas.add(vi2);



            radioConsola.setOnAction(event -> {
                anchorConsola.setDisable(false);
                anchorVideojuego.setDisable(true);
                fieldID.setText("CON-");//Esto se va a cambiar pronto, se eliminarán los 0000
                fieldNomProducto.setDisable(true);
            });
            radioVideojuego.setOnAction(event -> {
                anchorConsola.setDisable(true);
                anchorVideojuego.setDisable(false);
                fieldID.setText("JUE-");
                fieldNomProducto.setDisable(false);
            });
            comboPlataforma.getItems().addAll("SNES", "Mega Drive", "Nintendo NES", "GameBoy Color", "Atari 5200");
            comboGenero.getItems().addAll("Plataformas", "Acción", "RPG", "Lucha", "Deportes");
            comboTipoCableado.getItems().addAll("AV Compuesto", "HDMI Adaptado", "RF");

            fieldRut.setOnMouseEntered(event -> {
                labelMensaje.setText("El RUT debe ser escrito sin guiones ni puntos");
            });
            fieldRut.setOnMouseExited(event -> {
                labelMensaje.setText("");
            });

            fieldTelefonoCliente.setOnMouseEntered(event -> {
                labelMensaje.setText("El número de teléfono debe ser escrito todo junto");
            });
            fieldTelefonoCliente.setOnMouseExited(event -> {
                labelMensaje.setText("");
            });

            buttonRegistrar.setOnMouseExited(event -> {
                labelMensaje.setText("");
            });

            tableRentas.setOnMouseClicked(event -> {
                Renta r = tableRentas.getSelectionModel().getSelectedItem();
                fieldBuscar.setText(r.getId());
                fieldRut.setText(r.getCliente().getRut());
                //labelMensaje.setText("Cambia datos en el panel izquierdo y después haz clic en el botón Editar");

            });

        /*
        Cliente clienteEjemplo = new Cliente("999999999","No Name","999999999","example@correo.com");
        labelCostoFinal.setOnMouseEntered(event -> {
            try {

                Renta rentaEjemplo = null;
                if (rentaEjemplo instanceof ConsolaRetro cr) {
                    cr = new ConsolaRetro(
                            fieldID.getText(),
                            comboPlataforma.getValue(),
                            comboPlataforma.getValue(),
                            Integer.parseInt(fieldDiasArriendo.getText()),
                            dateFechaArriendo.getValue(),
                            "Reservado",
                            Integer.parseInt(fieldPrecioDia.getText()),
                            Integer.parseInt(fieldNumControles.getText()),
                            comboTipoCableado.getValue(),
                            clienteEjemplo
                    );
                    labelCostoFinal.setText("$" + cr.calcularCosto());
                } else if (rentaEjemplo instanceof Videojuego vj) {
                    String formato = "";
                    if (radioCartucho.isSelected()) {
                        formato = "Cartucho";
                    } else if (radioDisco.isSelected()) {
                        formato = "Disco";
                    }

                    vj = new Videojuego(
                            fieldID.getText(),
                            fieldNomProducto.getText(),
                            comboPlataforma.getValue(),
                            Integer.parseInt(fieldDiasArriendo.getText()),
                            dateFechaArriendo.getValue(),
                            "Reservado",
                            Integer.parseInt(fieldPrecioDia.getText()),
                            formato,
                            comboGenero.getValue(),
                            checkManual.isSelected(),
                            clienteEjemplo
                    );
                    labelCostoFinal.setText("$" + vj.calcularCosto());
                }

            } catch (Exception e) {
                labelCostoFinal.setText("$xxxx");
            }
        });
        */
        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    private void limpiar(){
        fieldID.setText("");
        fieldTelefonoCliente.setText("");
        fieldRut.setText("");
        fieldNomProducto.setText("");
        fieldNomProducto.setDisable(false);
        fieldCorreoCliente.setText("");
        fieldDiasArriendo.setText("");
        fieldNomCliente.setText("");
        fieldNumControles.setText("");
        fieldPrecioDia.setText("");

        checkManual.setSelected(false);

        radioVideojuego.setSelected(false);
        radioConsola.setSelected(false);
        radioDisco.setSelected(false);
        radioCartucho.setSelected(false);

        anchorVideojuego.setDisable(true);
        anchorConsola.setDisable(true);

        comboTipoCableado.setValue(null);
        comboGenero.setValue(null);
        comboPlataforma.setValue(null);
    }

    private void mostrarMensaje(String message){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(message);
        alerta.show();
    }

    @FXML
    protected void registrarRenta() {
        try {
            Renta r = null;
            Cliente cli = null;


            String id = fieldID.getText();
            String plataforma = comboPlataforma.getValue();
            int diasArriendo = Integer.parseInt(fieldDiasArriendo.getText());
            LocalDate fecha = dateFechaArriendo.getValue();
            String estadoArriendo = "Reservado";
            int precio = Integer.parseInt(fieldPrecioDia.getText());

            try{
                String rut = fieldRut.getText();
                String nomCli = fieldNomCliente.getText();
                String correo = fieldCorreoCliente.getText();

                String telefono = fieldTelefonoCliente.getText();
                cli = new Cliente(rut,nomCli,telefono,correo);

                if (gryc.contarRentasPorCliente(cli.getRut()) >= 3){
                    throw new IllegalArgumentException("Este Cliente no puede tener más de 3 rentas");
                }
            }catch(NumberFormatException nfe){
                labelMensaje.setText("Complete los campos del Cliente");
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }
            if (radioVideojuego.isSelected()) {
                String nom = fieldNomProducto.getText();
                String formato = "";
                if (radioCartucho.isSelected()) {
                    formato = "Cartucho";
                }else if (radioDisco.isSelected()){
                    formato = "Disco";
                }
                String genero = comboGenero.getValue();
                boolean manual = checkManual.isSelected();
                if (gryc.getNumVideojuegos() >=15 ){
                    throw new IllegalAccessException("No se pueden agregar más videojuegos");
                }

                r = new Videojuego(id, nom, plataforma, diasArriendo, fecha, estadoArriendo, precio, cli, formato, genero, manual);
            } else if (radioConsola.isSelected()) {
                int numControles = Integer.parseInt(fieldNumControles.getText());
                String cableado = comboTipoCableado.getValue();

                if(gryc.getNumConsolas() >= 6){
                    throw new IllegalAccessException("No se pueden agregar más consolas");
                }

                r = new ConsolaRetro(id,"Consola " +plataforma, plataforma, diasArriendo, fecha, estadoArriendo, precio, cli, numControles, cableado);
            }

            boolean seManda = new InvadergamesRepository().agregarRenta(r);
            if (seManda){
                limpiar();
                cargarTabla();

                labelMensaje.setText("RENTA AGREGADA");
            }else{
                labelMensaje.setText("RENTA NO AGREGADA");
            }
        } catch (NumberFormatException nfe){
            labelMensaje.setText("Complete todos los campos");
        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    public void buscarRenta() {
        try {
            if (!fieldBuscar.getText().isBlank()) {
                editando = !editando; //Una variable que cambia de estado
            }

            if(editando) {
                labelMensaje.setText("Cambia datos en el panel izquierdo y después haz clic en el botón Editar");
                anchorCliente.setDisable(true);

                String id = fieldBuscar.getText();
                if (id.isBlank()) {
                    labelMensaje.setText("Debe escribir un ID para buscar una renta");
                    return;
                }

                Renta r = new InvadergamesRepository().obtenerRenta(id);
                if (r == null){
                    labelMensaje.setText("Renta no existe");
                    return;
                }

                fieldID.setText(r.getId());
                fieldNomProducto.setText(r.getNombreProducto());
                fieldPrecioDia.setText(r.getPrecioPorDia() + "");
                fieldDiasArriendo.setText(r.getDiasArriendo() + "");
                comboPlataforma.setValue(r.getPlataforma());
                dateFechaArriendo.setValue(r.getFechaArriendo());

                radioVideojuego.setDisable(true);
                radioConsola.setDisable(true);

                if (r instanceof Videojuego vj) {
                    radioVideojuego.setSelected(true);

                    if (vj.getFormato().equalsIgnoreCase("Disco")) {
                        radioDisco.setSelected(true);
                    } else if (vj.getFormato().equalsIgnoreCase("Cartucho")) {
                        radioCartucho.setSelected(true);
                    }
                    comboGenero.setValue(vj.getGenero());
                    checkManual.setSelected(vj.isIncluyeManual());
                    anchorVideojuego.setDisable(false);
                } else if (r instanceof ConsolaRetro cr) {
                    radioConsola.setSelected(true);

                    fieldNumControles.setText(cr.getCantidadControles() + "");
                    comboTipoCableado.setValue(cr.getTipoCableado());
                    anchorConsola.setDisable(false);
                }

                fieldID.setDisable(true);
            }else{
                limpiar();
                radioVideojuego.setDisable(false);
                radioConsola.setDisable(false);
                fieldNomProducto.setDisable(false);
                fieldID.setDisable(false);
                anchorCliente.setDisable(false);
                anchorConsola.setDisable(true);
                anchorVideojuego.setDisable(true);
            }

        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    public void eliminarRenta() {
        try{
            Renta r = tableRentas.getSelectionModel().getSelectedItem();
            if (r == null){
                labelMensaje.setText("Selecciona un elemento de la lista");
                return;
            }

            boolean seBorro = new InvadergamesRepository().eliminarRenta(r.getId());
            if (seBorro){
                cargarTabla();
                limpiar();

                labelMensaje.setText("RENTA ELIMINADA");
            }
            else{
                labelMensaje.setText("OCURRIÓ UN ERROR");
            }

        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }

    }

    public void editarRenta() {
        try{
            String id = fieldID.getText();

            if (id.isBlank()){
                labelMensaje.setText("Debe haber un ID de renta para ser editado");
                return;
            }
            Renta r = new InvadergamesRepository().obtenerRenta(id);
            Cliente clie = r.getCliente();

            String plat = comboPlataforma.getValue();
            LocalDate fecha = dateFechaArriendo.getValue();
            int prec = Integer.parseInt(fieldPrecioDia.getText());
            int dias = Integer.parseInt(fieldDiasArriendo.getText());
            if(radioConsola.isSelected()) {
                int controles = Integer.parseInt(fieldNumControles.getText());
                String cableado = comboTipoCableado.getValue();

                r = new ConsolaRetro(id, r.getNombreProducto(), plat, dias, fecha, r.getEstadoArriendo(), prec, clie, controles, cableado);

            } else if (radioVideojuego.isSelected()) {
                String nom = fieldNomProducto.getText();
                String format = "";
                if(radioDisco.isSelected()){
                    format = "Disco";
                } else if (radioCartucho.isSelected()) {
                    format = "Cartucho";
                }
                String gen = comboGenero.getValue();
                boolean manual = checkManual.isSelected();

                r = new Videojuego(id, nom, plat, dias, fecha, r.getEstadoArriendo(), prec, clie, format, gen, manual);
            }

            radioConsola.setDisable(false);
            radioVideojuego.setDisable(false);

            boolean seCambio = new InvadergamesRepository().modificarRenta(r);
            if (seCambio) {
                limpiar();
                anchorCliente.setDisable(false);
                labelMensaje.setText("RENTA EDITADA");
                //mostrarMensaje("Renta Editada");
                cargarTabla();
                fieldID.setDisable(false);
            }else{
                labelMensaje.setText("LA RENTA NO SE CAMBIÓ");
            }
        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    public void buscarCliente() {
        try{
            String run = fieldRut.getText();
            if (run.isBlank()){
                labelMensaje.setText("Debe escribir el rut de un cliente para encontrar sus datos");
                return;
            }
            Cliente c = new InvadergamesRepository().obtenerCliente(run);
            if (c == null){
                labelMensaje.setText("EL CLIENTE NO EXISTE");
                return;
            }
            fieldNomCliente.setText(c.getNombreCompleto());
            fieldTelefonoCliente.setText(c.getTelefono());
            fieldCorreoCliente.setText(c.getCorreo());


        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
