package ui;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.net.URL;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import modelo.Carta;
import modelo.Direcao;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.css.PseudoClass;

public class CartaView extends StackPane {
    private static final PseudoClass J1 = PseudoClass.getPseudoClass("jogador1");

    private static final PseudoClass J2 = PseudoClass.getPseudoClass("jogador2");

    private static final PseudoClass SELECIONADA = PseudoClass.getPseudoClass("selecionada");

    private final Carta carta;
    private final VBox frente;
    private final Label verso;

    public CartaView(Carta carta) {

        this.carta = carta;
        this.setAlignment(Pos.CENTER);
        this.getStyleClass().add("carta");

        frente = new VBox(2);
        frente.setAlignment(Pos.CENTER);
        verso = new Label("?");
        verso.getStyleClass().add("carta-verso");

        Label nome = new Label(carta.getNome());
        nome.getStyleClass().add("carta-nome");

        Label id = new Label("#" + carta.getId());
        id.getStyleClass().add("carta-id");
        StackPane miolo = new StackPane(id);
        ImageView imagem = criarImagem();
        if (imagem != null) {
            miolo.getChildren().add(imagem);
        }
        frente.getChildren().addAll(nome, miolo);

        GridPane valores = new GridPane();
        valores.setAlignment(Pos.CENTER);
        valores.setHgap(6);
        valores.setVgap(0);
        valores.getStyleClass().add("carta-valores");

        Label cima = new Label(formatarValor(carta.getLado(Direcao.CIMA)));
        
        Label direita = new Label(formatarValor(carta.getLado(Direcao.DIREITA)));
    
        Label baixo = new Label(formatarValor(carta.getLado(Direcao.BAIXO)));
        
        Label esquerda = new Label(formatarValor(carta.getLado(Direcao.ESQUERDA)));

        valores.add(cima, 1, 0);
        valores.add(direita, 2, 1);
        valores.add(baixo, 1, 2);
        valores.add(esquerda, 0, 1);
        frente.getChildren().add(valores);
        this.getChildren().addAll(frente, verso);

        setFechada(false);


    }

    private String formatarValor(int valor) {
        if (valor == 10) {
            return "A";
        }

        return String.valueOf(valor);

    }


    private ImageView criarImagem() {
        String caminho = String.format(
                "/cardsImages/%03d.png", carta.getId());

        URL recurso = getClass().getResource(caminho);

        if (recurso == null) {
            return null;
        }

        ImageView imagem = new ImageView(
                new Image(recurso.toExternalForm()));

        imagem.setFitWidth(50);
        imagem.setFitHeight(50);
        imagem.setPreserveRatio(true);

        return imagem;

    }

    public void setDono(int dono) {
        pseudoClassStateChanged(J1, dono == 1);
        pseudoClassStateChanged(J2, dono == 2);

    }

    public void setDono(boolean jogador1) {
        if (jogador1) {
            setDono(1);
        } else {
            setDono(2);
        }
    }

    public void setFechada(boolean fechada) {
        frente.setVisible(!fechada);
        frente.setManaged(!fechada);

        verso.setVisible(fechada);
        verso.setManaged(fechada);
    }

    public void setSelecionada(boolean selecionada) {
        pseudoClassStateChanged(SELECIONADA, selecionada);
    }

}
