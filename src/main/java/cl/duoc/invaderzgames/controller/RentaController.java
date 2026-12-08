package cl.duoc.invaderzgames.controller;

import cl.duoc.invaderzgames.model.Cliente;
import cl.duoc.invaderzgames.model.ConsolaRetro;
import cl.duoc.invaderzgames.model.Renta;
import cl.duoc.invaderzgames.model.Videojuego;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.time.LocalDate;
import java.util.ArrayList;

public class RentaController {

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
    @FXML
    private TableColumn<Renta, String> colButton; //Esto es para hacer botones dentro de los table view si es que se puede

    ArrayList<Renta> rentas = new ArrayList<>();

    private void cargarTabla(){
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colProducto.setCellValueFactory(new PropertyValueFactory<>("nombreProducto"));
        colPlataforma.setCellValueFactory(new PropertyValueFactory<>("plataforma"));
        colDetalles.setCellValueFactory(new PropertyValueFactory<>("detalles"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colDias.setCellValueFactory(new PropertyValueFactory<>("diasArriendo"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estadoArriendo"));
        colButton.setCellValueFactory(new PropertyValueFactory<>("boton"));

        colDetalles.setCellValueFactory(new PropertyValueFactory<>(""));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));

        ObservableList<Renta> datos = FXCollections.observableArrayList(rentas);
        tableRentas.setItems(datos);
    }

    public void initialize() {
        Cliente cliente = new Cliente("985896895","Daniel López","988452478","danilopez@gmail.com");
        ConsolaRetro cr = new ConsolaRetro("CON-0001","Consola SNES","SNES",1,LocalDate.of(2026,2,27), "Reservado", 11111, 2, "RF", cliente);
        ConsolaRetro cr2 = new ConsolaRetro("CON-0002","Consola SEGA","Mega Drive",1,LocalDate.of(2026,2,25), "Reservado", 10111, 2, "RF", cliente);
        ConsolaRetro cr3 = new ConsolaRetro("CON-0003","Consola Nintendo","Nintendo NES",1,LocalDate.of(2026,2,27), "Reservado", 9111, 2, "RF", cliente);
        ConsolaRetro cr4 = new ConsolaRetro("CON-0001","Consola SEGA","Mega Drive",1,LocalDate.of(2001,2,27), "Reservado", 31111, 2, "RF", cliente);
        rentas.add(cr);
        rentas.add(cr2);
        rentas.add(cr3);
        rentas.add(cr4);

        cargarTabla();

        radioConsola.setOnAction(event -> {
            anchorConsola.setDisable(false);
            anchorVideojuego.setDisable(true);
            fieldID.setText("CON-"+"0000");//Esto se va a cambiar pronto, se eliminarán los 0000
            fieldNomProducto.setDisable(true);
        });
        radioVideojuego.setOnAction(event -> {
            anchorConsola.setDisable(true);
            anchorVideojuego.setDisable(false);
            fieldID.setText("JUE-"+"0000");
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
    }

    private void limpiar(){
        fieldID.setText("");
        fieldTelefonoCliente.setText("");
        fieldRut.setText("");
        fieldNomProducto.setText("");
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

            String id = fieldID.getText();
            String plataforma = comboPlataforma.getValue();
            int diasArriendo = Integer.parseInt(fieldDiasArriendo.getText());
            LocalDate fecha = dateFechaArriendo.getValue();
            String estadoArriendo = "Reservado";
            int precio = Integer.parseInt(fieldPrecioDia.getText());

            //try {
                String rut = fieldRut.getText();
                String nomCli = fieldNomCliente.getText();
                String correo = fieldCorreoCliente.getText();

                Cliente cli = null;
                String telefono = fieldTelefonoCliente.getText();
                System.out.println(telefono.length());
                cli = new Cliente(rut,nomCli,telefono,correo);
            /*}catch(NumberFormatException nfe){
                labelMensaje.setText("Complete los campos del Cliente");
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            }*/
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

                r = new Videojuego(id, nom, plataforma, diasArriendo, fecha, estadoArriendo, precio, formato, genero, manual, cli);
            } else if (radioConsola.isSelected()) {
                int numControles = Integer.parseInt(fieldNumControles.getText());
                String cableado = comboTipoCableado.getValue();

                r = new ConsolaRetro(id,"Consola " +plataforma, plataforma, diasArriendo, fecha, estadoArriendo, precio, numControles, cableado, cli);
            }


            //Santiago, el "seManda" es el que se debe cambiar por el "boolean resp..., todos los "add" serán puestos como el método sacado del repository
            boolean seManda = rentas.add(r);
            limpiar();
            cargarTabla();
            if (seManda){
                mostrarMensaje("Renta Agregada a la lista");
            }
        } catch (NumberFormatException nfe){
            labelMensaje.setText("Complete todos los campos");
        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }
    }

    public void buscarRenta() {
        try {
            String id = fieldBuscar.getText();
            if (id.isBlank()){
                labelMensaje.setText("Debe escribir un ID para buscar una renta");
                return;
            }

            for (Renta r : rentas){
                if(r.getId().equalsIgnoreCase(id)){
                    fieldNomProducto.setText(r.getNombreProducto());
                    fieldPrecioDia.setText(r.getPrecioPorDia()+"");
                    fieldDiasArriendo.setText(r.getDiasArriendo()+"");
                    comboPlataforma.setValue(r.getPlataforma());
                    dateFechaArriendo.setValue(r.getFechaArriendo());

                    if(r instanceof Videojuego vj) {
                        radioVideojuego.setSelected(true);
                        if (vj.getFormato().equalsIgnoreCase("Disco")){
                            radioDisco.setSelected(true);
                        } else if (vj.getFormato().equalsIgnoreCase("Cartucho")) {
                            radioCartucho.setSelected(true);
                        }
                        comboGenero.setValue(vj.getGenero());
                        checkManual.setSelected(vj.isIncluyeManual());
                        anchorVideojuego.setDisable(false);
                    } else if (r instanceof ConsolaRetro cr) {
                        radioConsola.setSelected(false);
                        fieldNumControles.setText(cr.getCantidadControles()+"");
                        comboTipoCableado.setValue(cr.getTipoCableado());
                        anchorConsola.setDisable(false);
                    }

                }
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

            boolean seBorro = rentas.remove(r);
            if (seBorro){
                cargarTabla();
                limpiar();
                mostrarMensaje("Renta eliminada de la lista");
            }

        } catch (Exception e) {
            labelMensaje.setText(e.getMessage());
        }

    }

    public void editarRenta(ActionEvent actionEvent) {

    }
}
