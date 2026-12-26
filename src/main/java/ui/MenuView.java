package ui;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class MenuView extends VBox {

    private final Navegador navegador;

    public MenuView(Navegador navegador) {
        this.navegador = navegador;
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);

        Label titulo = new Label("TRIPLE TRIAD");
        Button btnIniciar = new Button("Iniciar jogo");
        Button btnRegras = new Button("Consultar regras");
        Button btnSair = new Button("Sair");

        this.getStyleClass().add("menu");
        titulo.getStyleClass().add("menu-titulo");

        btnIniciar.getStyleClass().add("menu-botao");
        btnRegras.getStyleClass().add("menu-botao");
        btnSair.getStyleClass().add("menu-botao");

        this.getChildren().addAll(titulo, btnIniciar, btnRegras, btnSair);

        btnIniciar.setOnAction(e -> navegador.irParaCadastro());
        btnRegras.setOnAction(e -> navegador.irParaRegras());
        btnSair.setOnAction(e -> Platform.exit());
    }
}