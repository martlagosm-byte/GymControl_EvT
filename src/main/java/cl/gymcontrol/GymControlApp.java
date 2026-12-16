package cl.gymcontrol;

import cl.gymcontrol.database.ConexionBD;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.sql.SQLException;

public class GymControlApp extends Application {
    @Override public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/GymControl.fxml"));
        Scene scene = new Scene(loader.load(), 1000, 650);
        stage.setTitle("GymControl - Gestión de gimnasio");
        stage.setScene(scene);
        stage.show();

        // La ventana abre siempre; si no hay base de datos, solo se avisa.
        try {
            ConexionBD.inicializar();
        } catch (SQLException e) {
            Alert aviso = new Alert(
                    Alert.AlertType.WARNING,
                    "No se pudo conectar a Oracle, así que clientes y membresías no funcionarán todavía.\n\n"
                            + "Revisa alias, carpeta del wallet, usuario y contraseña en ConexionBD.java.\n\n"
                            + "Detalle: " + e.getMessage(),
                    ButtonType.OK);
            aviso.initOwner(stage);
            aviso.show();
        }
    }
    public static void main(String[] args) { launch(args); }
}
