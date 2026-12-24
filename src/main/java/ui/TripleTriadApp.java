package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.util.List;
import modelo.Carta;
import dados.LeitorCSV;

public class TripleTriadApp extends Application {
	
    public static void iniciar(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage palco) {
    	
        Scene cena = new Scene(new StackPane(), 800, 600);
        cena.getStylesheets().add(getClass().getResource("/jogo.css").toExternalForm());
        Navegador navegador = new Navegador(cena);
        List<Carta> baralho = LeitorCSV.lerDoRecurso("/cards.csv");

        navegador.carregarBaralho(baralho);
        
        navegador.irParaMenu();
        palco.setTitle("Triple Triad");
        palco.setScene(cena);
        palco.show();
    }
}