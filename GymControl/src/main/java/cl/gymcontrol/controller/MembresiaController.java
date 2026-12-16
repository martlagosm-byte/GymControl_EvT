package cl.gymcontrol.controller;

import cl.gymcontrol.model.*;
import cl.gymcontrol.repository.GimnasioRepository;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MembresiaController {

 @FXML
 private ComboBox<Cliente> cmbCliente;

 @FXML
 private ComboBox<String> cmbTipo;

 @FXML
 private DatePicker dpInicio;

 @FXML
 private DatePicker dpFin;

 @FXML
 private TextField txtPrecio;

 @FXML
 private TableView<Membresia> tabla;

 @FXML
 private TableColumn<Membresia, String> colCodigo;

 @FXML
 private TableColumn<Membresia, String> colCliente;

 @FXML
 private TableColumn<Membresia, String> colTipo;

 @FXML
 private TableColumn<Membresia, String> colEstado;

 @FXML
 private TableColumn<Membresia, Number> colPrecio;

 private final GimnasioRepository repo = new GimnasioRepository();

 private final ObservableList<Membresia> datos =
         FXCollections.observableArrayList();

 // id de cliente -> nombre, para mostrar el nombre en la tabla
 private final Map<Integer, String> nombres = new HashMap<>();

 @FXML
 public void initialize() {

  cmbTipo.getItems().setAll(
          "BASICA",
          "PREMIUM",
          "PERSONALIZADA"
  );

  colCodigo.setCellValueFactory(
          x -> new SimpleStringProperty(
                  x.getValue().getCodigo()
          )
  );

  colCliente.setCellValueFactory(
          x -> new SimpleStringProperty(
                  nombres.getOrDefault(
                          x.getValue().getClienteId(),
                          "#" + x.getValue().getClienteId()
                  )
          )
  );

  colTipo.setCellValueFactory(
          x -> new SimpleStringProperty(
                  x.getValue().getTipo()
          )
  );

  colEstado.setCellValueFactory(
          x -> new SimpleStringProperty(
                  x.getValue().getEstado().name()
          )
  );

  // Precio final (base x multiplicador según el tipo de membresía)
  colPrecio.setCellValueFactory(
          x -> new SimpleDoubleProperty(
                  x.getValue().calcularPrecio()
          )
  );

  tabla.setItems(datos);

  // Si se crean clientes en la otra ventana, se refrescan al abrir la lista
  cmbCliente.setOnShowing(e -> cargarClientes());

  cargarClientes();
  cargar();
 }

 @FXML
 private void guardar() {

  try {

   Cliente cliente = cmbCliente.getValue();

   if (cliente == null
           || cmbTipo.getValue() == null
           || dpInicio.getValue() == null
           || dpFin.getValue() == null
           || txtPrecio.getText().isBlank()) {

    throw new IllegalArgumentException(
            "Completa todos los campos."
    );
   }

   double precio;

   try {
    // Acepta tanto 15000.50 como 15000,50
    precio = Double.parseDouble(
            txtPrecio.getText().trim().replace(',', '.')
    );
   } catch (NumberFormatException e) {
    throw new IllegalArgumentException(
            "El precio debe ser un número."
    );
   }

   if (Double.isNaN(precio)
           || Double.isInfinite(precio)
           || precio <= 0
           || precio > 99_999_999) {

    throw new IllegalArgumentException(
            "El precio debe ser mayor que 0 y menor a 99.999.999."
    );
   }

   if (!dpFin.getValue().isAfter(dpInicio.getValue())) {

    throw new IllegalArgumentException(
            "La fecha de fin debe ser posterior a la fecha de inicio."
    );
   }

   String codigo = repo.siguienteCodigo();

   Membresia membresia = switch (cmbTipo.getValue()) {

    case "BASICA" ->
            new MembresiaBasica(
                    0,
                    codigo,
                    cliente.getId(),
                    Estado.PENDIENTE,
                    dpInicio.getValue(),
                    dpFin.getValue(),
                    precio
            );

    case "PREMIUM" ->
            new MembresiaPremium(
                    0,
                    codigo,
                    cliente.getId(),
                    Estado.PENDIENTE,
                    dpInicio.getValue(),
                    dpFin.getValue(),
                    precio
            );

    default ->
            new MembresiaPersonalizada(
                    0,
                    codigo,
                    cliente.getId(),
                    Estado.PENDIENTE,
                    dpInicio.getValue(),
                    dpFin.getValue(),
                    precio
            );
   };

   repo.crearMembresia(membresia);

   limpiarFormulario();
   cargar();

   info("Membresía creada: " + codigo);

  } catch (Exception e) {
   error(e);
  }
 }

 @FXML
 private void eliminar() {

  try {

   Membresia membresia = tabla.getSelectionModel()
           .getSelectedItem();

   if (membresia == null) {
    throw new IllegalArgumentException(
            "Selecciona una membresía."
    );
   }

   Alert confirmar = new Alert(
           Alert.AlertType.CONFIRMATION,
           "¿Eliminar la membresía " + membresia.getCodigo() + "?",
           ButtonType.YES,
           ButtonType.NO
   );

   if (confirmar.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
    return;
   }

   repo.eliminarMembresia(membresia.getId());

   cargar();

  } catch (Exception e) {
   error(e);
  }
 }

 private void limpiarFormulario() {

  cmbCliente.setValue(null);
  cmbTipo.setValue(null);
  dpInicio.setValue(null);
  dpFin.setValue(null);
  txtPrecio.clear();
 }

 private void cargar() {

  try {
   datos.setAll(repo.listarMembresias());

  } catch (SQLException e) {
   error(e);
  }
 }

 private void cargarClientes() {

  try {
   Cliente previo = cmbCliente.getValue();

   List<Cliente> lista = repo.listarClientes();

   cmbCliente.getItems().setAll(lista);

   nombres.clear();
   for (Cliente c : lista) {
    nombres.put(c.getId(), c.getNombre());
   }

   // Conserva el cliente que estaba elegido
   if (previo != null) {
    lista.stream()
            .filter(c -> c.getId() == previo.getId())
            .findFirst()
            .ifPresent(cmbCliente::setValue);
   }

   tabla.refresh();

  } catch (SQLException e) {
   error(e);
  }
 }

 private void info(String mensaje) {

  new Alert(
          Alert.AlertType.INFORMATION,
          mensaje,
          ButtonType.OK
  ).showAndWait();
 }

 private void error(Exception e) {

  String mensaje = e.getMessage() == null
          ? "Ocurrió un error inesperado."
          : e.getMessage();

  new Alert(
          Alert.AlertType.ERROR,
          mensaje,
          ButtonType.OK
  ).showAndWait();
 }
}
