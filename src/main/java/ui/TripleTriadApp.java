package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TripleTriadApp extends Application {

    public static void iniciar(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage palco) {
        Scene cena = new Scene(new StackPane(new Label("JavaFX funcionando!")), 800, 600);
        palco.setTitle("Triple Triad");
        palco.setScene(cena);
        palco.show();
    }
}