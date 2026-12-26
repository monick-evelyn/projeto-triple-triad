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
    	
    	Scene cena = new Scene(new StackPane(), 1100, 720);
        cena.getStylesheets().add(getClass().getResource("/jogo.css").toExternalForm());
        Navegador navegador = new Navegador(cena);
        
        List<Carta> baralho = LeitorCSV.lerDoRecurso("/cards.csv");
        //DEMOSTRAÇÃO:
        //List<Carta> baralho = LeitorCSV.lerDoRecurso("/cardsApresentacao.csv");

        navegador.carregarBaralho(baralho);
        
        navegador.irParaMenu();
        palco.setMinWidth(1000); palco.setMinHeight(680);
        palco.setTitle("Triple Triad");
        palco.setScene(cena);
        palco.show();
    }
}