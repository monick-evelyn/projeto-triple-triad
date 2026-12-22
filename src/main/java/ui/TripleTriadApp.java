package ui;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import modelo.Carta;
import dados.LeitorCSV;

public class TripleTriadApp extends Application {
	
    public static void iniciar(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage palco) throws FileNotFoundException {
    	//InputStream in = getClass().getResourceAsStream("/dados/cards.csv");
    	//List<Carta> baralho = LeitorCSV.lerDoRecurso("/dados/cards.csv");
    	
        Scene cena = new Scene(new StackPane(new Label("JavaFX funcionando!")), 800, 600);
        palco.setTitle("Triple Triad");
        palco.setScene(cena);
        palco.show();
    }
}