package ui;

import java.util.function.IntConsumer;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import jogo.Jogo;
import modelo.Celula;

public class TabuleiroView extends GridPane {
	private final int LIMITE_TABULEIRO = 9;
    private final StackPane[] celulas = new StackPane[LIMITE_TABULEIRO+1];

    public TabuleiroView(IntConsumer aoClicar) {
        setHgap(8);
        setVgap(8);
        setAlignment(Pos.CENTER);
        
        for (int pos = 1; pos <= LIMITE_TABULEIRO; pos++) {
            StackPane celula = new StackPane();
            celula.getStyleClass().add("celula");
            celula.setPrefSize(112, 140);
            
            final int posicao = pos;
            celula.setOnMouseClicked(e -> {
                if (celula.getChildren().isEmpty()) { //bloqueia célula ocupada
                    aoClicar.accept(posicao);
                }
            });
            
            celulas[pos] = celula;
            add(celula, (pos - 1) % 3, (pos - 1) / 3);
        }
    }

    public void atualizar(Jogo jogo) {
        for (int pos = 1; pos <= LIMITE_TABULEIRO; pos++) {
            Celula celula = jogo.getTabuleiro().getCelula(pos);
            celulas[pos].getChildren().clear();
            
            if (!celula.estaVazia()) {
                CartaView cartaView = new CartaView(celula.getCarta());
                cartaView.setDono(celula.getDono() == jogo.getJogador1());
                celulas[pos].getChildren().add(cartaView);
            }
        }
    }
}
