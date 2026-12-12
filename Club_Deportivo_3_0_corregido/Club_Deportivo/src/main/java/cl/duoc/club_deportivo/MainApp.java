package cl.duoc.club_deportivo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/cl/duoc/club_deportivo/main-menu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 780, 580);
        stage.setTitle("Gestión Club Deportivo - Plantel de Fútbol");
        stage.setScene(scene);
        stage.show();
    }

}
