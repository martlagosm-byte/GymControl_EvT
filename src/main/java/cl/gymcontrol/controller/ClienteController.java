package cl.gymcontrol.controller;

import cl.gymcontrol.model.Cliente;
import cl.gymcontrol.repository.GimnasioRepository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.regex.Pattern;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class ClienteController {

 @FXML
 private TextField txtNombre;
 @FXML
 private TextField txtCorreo;
 @FXML
 private TextField txtTelefono;

 @FXML
 private TableView<Cliente> tabla;

 @FXML
 private TableColumn<Cliente, Integer> colId;
 @FXML
 private TableColumn<Cliente, String> colNombre;
 @FXML
 private TableColumn<Cliente, String> colCorreo;
 @FXML
 private TableColumn<Cliente, String> colTelefono;

 private static final Pattern CORREO =
         Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

 private final GimnasioRepository repo = new GimnasioRepository();

 private final ObservableList<Cliente> datos =
         FXCollections.observableArrayList();

 private Cliente seleccionado;

 @FXML
 public void initialize() {

  colId.setCellValueFactory(
          x -> new javafx.beans.property.SimpleIntegerProperty(
                  x.getValue().getId()
          ).asObject()
  );

  colNombre.setCellValueFactory(
          x -> new javafx.beans.property.SimpleStringProperty(
                  x.getValue().getNombre()
          )
  );

  colCorreo.setCellValueFactory(
          x -> new javafx.beans.property.SimpleStringProperty(
                  x.getValue().getCorreo()
          )
  );

  colTelefono.setCellValueFactory(
          x -> new javafx.beans.property.SimpleStringProperty(
                  x.getValue().getTelefono()
          )
  );

  tabla.setItems(datos);

  tabla.getSelectionModel()
          .selectedItemProperty()
          .addListener((o, anterior, actual) -> {

           seleccionado = actual;

           if (actual != null) {
            txtNombre.setText(actual.getNombre());
            txtCorreo.setText(actual.getCorreo());
            txtTelefono.setText(actual.getTelefono());
           }
          });

  cargar();
 }

 @FXML
 private void guardar() {

  try {

   if (txtNombre.getText().isBlank()
           || txtCorreo.getText().isBlank()
           || txtTelefono.getText().isBlank()) {

    throw new IllegalArgumentException(
            "Completa todos los campos."
    );
   }

   if (!CORREO.matcher(txtCorreo.getText().trim()).matches()) {
    throw new IllegalArgumentException(
            "Correo no válido."
    );
   }

   Cliente cliente = new Cliente(
           seleccionado == null ? 0 : seleccionado.getId(),
           txtNombre.getText().trim(),
           txtCorreo.getText().trim(),
           txtTelefono.getText().trim()
   );

   repo.guardarCliente(cliente);

   limpiar();
   cargar();

   info("Cliente guardado.");

  } catch (Exception e) {
   error(e);
  }
 }

 @FXML
 private void eliminar() {

  try {

   Cliente cliente = tabla.getSelectionModel()
           .getSelectedItem();

   if (cliente == null) {
    throw new IllegalArgumentException(
            "Selecciona un cliente."
    );
   }

   Alert confirmar = new Alert(
           Alert.AlertType.CONFIRMATION,
           "¿Eliminar a " + cliente.getNombre() + "?",
           ButtonType.YES,
           ButtonType.NO
   );

   if (confirmar.showAndWait().orElse(ButtonType.NO) != ButtonType.YES) {
    return;
   }

   repo.eliminarCliente(cliente.getId());

   limpiar();
   cargar();

  } catch (Exception e) {
   error(e);
  }
 }

 @FXML
 private void limpiar() {

  seleccionado = null;

  txtNombre.clear();
  txtCorreo.clear();
  txtTelefono.clear();

  tabla.getSelectionModel().clearSelection();
 }

 private void cargar() {

  try {
   datos.setAll(repo.listarClientes());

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
