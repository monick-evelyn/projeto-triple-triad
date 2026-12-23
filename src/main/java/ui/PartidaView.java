package ui;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import jogo.Jogo;

public class PartidaView extends VBox {
    private final Jogo jogo;
    private final Navegador navegador;

    public PartidaView(Jogo jogo, Navegador navegador) {
        this.jogo = jogo;
        this.navegador = navegador;
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.getStyleClass().add("menu");

        Label titulo = new Label("PARTIDA INICIADA");
        titulo.getStyleClass().add("menu-titulo");

        Label jogadores = new Label(
            jogo.getJogador1().getNome()+" VS "+
            jogo.getJogador2().getNome()
        );
        jogadores.getStyleClass().add("partida-texto");
        Label primeiroJogador=new Label(
            jogo.getJogadorAtual().getNome()+" começa a partida!"
        );
        primeiroJogador.getStyleClass().add("partida-texto");

        Button btnVoltar = new Button("voltar ao menu");
        btnVoltar.getStyleClass().add("menu-botao");
        btnVoltar.setOnAction(e -> navegador.irParaMenu());

        this.getChildren().addAll(
            titulo,
            jogadores,
            primeiroJogador,
            btnVoltar
        );

    }
    
}
