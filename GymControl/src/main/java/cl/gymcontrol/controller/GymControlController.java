package cl.gymcontrol.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.stage.Stage;

import java.io.IOException;

public class GymControlController {

 @FXML
 private void abrirClientes() throws IOException {
  abrir("/view/Clientes.fxml", "Gestión de clientes");
 }

 @FXML
 private void abrirMembresias() throws IOException {
  abrir("/view/Membresias.fxml", "Gestión de membresías");
 }

 private void abrir(String archivo, String titulo) throws IOException {

  Parent ventana = FXMLLoader.load(
          getClass().getResource(archivo)
  );

  Stage escenario = new Stage();

  escenario.setTitle(titulo);
  escenario.setScene(new Scene(ventana, 950, 600));

  escenario.show();
 }
}

