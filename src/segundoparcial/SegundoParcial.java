package segundoparcial;
/**
 *
 * @author Leonardo Manuel Tolaba
 */
import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SegundoParcial extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../views/vistaTienda.fxml"));
            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.setTitle("Segundo parcial de Programación 2");
            stage.show();
        } catch (IOException e) {
            System.out.println("Error al cargar la vista: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

}
