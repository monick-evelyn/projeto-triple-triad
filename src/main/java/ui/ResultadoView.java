package ui;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import jogo.Jogo;
import modelo.Jogador;

public class ResultadoView extends StackPane {
    public ResultadoView(Jogo jogo, Navegador nav) {
        getStyleClass().add("tela");
        
        Jogador j1 = jogo.getJogador1();
        Jogador j2 = jogo.getJogador2();
        String texto;
        
        if (j1.getPontos() > j2.getPontos()) {
            texto = j1.getNome().toUpperCase() + " VENCEU!";
        } else if (j2.getPontos() > j1.getPontos()) {
            texto = j2.getNome().toUpperCase() + " VENCEU!";
        } else {
            texto = "EMPATE!";
        }

        Label titulo = new Label(texto);
        titulo.getStyleClass().add("titulo-secao");
        
        Label p1 = new Label(String.valueOf(j1.getPontos()));
        p1.getStyleClass().addAll("placar", "placar-azul");
        
        Label p2 = new Label(String.valueOf(j2.getPontos()));
        p2.getStyleClass().addAll("placar", "placar-vermelho");
        
        HBox placar = new HBox(16, p1, new Label("x"), p2);
        placar.setAlignment(Pos.CENTER);

        Button denovo = new Button("Jogar novamente");
        denovo.getStyleClass().add("botao-principal");
        denovo.setOnAction(e -> nav.novaPartida(j1.getNome(), j2.getNome()));
        
        Button menu = new Button("Voltar ao menu");
        menu.getStyleClass().add("botao-contorno");
        menu.setOnAction(e -> nav.irParaMenu());

        VBox cartao = new VBox(18, titulo, placar, new HBox(14, denovo, menu));
        cartao.setAlignment(Pos.CENTER);
        cartao.getStyleClass().add("painel-escuro");
        cartao.setMaxSize(520, 320);
        
        getChildren().add(cartao);
    }
}