package ui;

import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.beans.binding.Bindings;

public class CadastroView extends VBox{
    private final Navegador navegador;
    private final TextField campoNome1;
    private final TextField campoNome2;

    public CadastroView(Navegador navegador) {
        this.navegador = navegador;
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.getStyleClass().add("menu");

        Label titulo = new Label("CADASTRO DE JOGADORES");
        titulo.getStyleClass().add("menu-titulo");

        HBox painelJogadores = new HBox(30);
        painelJogadores.setAlignment(Pos.CENTER);

        VBox painelJogador1 = new VBox(10);
        painelJogador1.setAlignment(Pos.CENTER);
        painelJogador1.getStyleClass().add("painel-jogador1");
        
        Label tituloJogador1 = new Label("Jogador 1");
        campoNome1 = new TextField();
        campoNome1.setPromptText("Digite seu nome: ");
        painelJogador1.getChildren().addAll(tituloJogador1, campoNome1);

        VBox painelJogador2 = new VBox(10);
        painelJogador2.setAlignment(Pos.CENTER);
        painelJogador2.getStyleClass().add("painel-jogador2");
        Label tituloJogador2 = new Label("Jogador 2");
        campoNome2 = new TextField();
        campoNome2.setPromptText("Digite seu nome: ");
        painelJogador2.getChildren().addAll(tituloJogador2, campoNome2);

        painelJogadores.getChildren().addAll(painelJogador1, painelJogador2);

        Button btnIniciar = new Button("Iniciar partida");
        btnIniciar.getStyleClass().add("menu-botao");

        Button btnVoltar = new Button("Voltar");
        btnVoltar.getStyleClass().add("menu-botao");

        btnIniciar.disableProperty().bind(Bindings.createBooleanBinding( 
            () -> campoNome1.getText().isBlank() || 
            campoNome2.getText().isBlank(),
            campoNome1.textProperty(),
            campoNome2.textProperty()
        )
        );

        btnVoltar.setOnAction(e -> navegador.irParaMenu());
        btnIniciar.setOnAction(e -> {
            String nome1 = campoNome1.getText().trim();
            String nome2 = campoNome2.getText().trim();
            navegador.novaPartida(nome1, nome2);

        });

        this.getChildren().addAll(titulo, painelJogadores,btnIniciar, btnVoltar);
    }
}
