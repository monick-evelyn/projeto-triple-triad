package ui;

import java.util.List;
import java.util.function.IntConsumer;

import javafx.scene.layout.GridPane;
import modelo.Carta;
import modelo.Jogador;

public class MaoView extends GridPane {

    private final IntConsumer aoEscolher;

    public MaoView(IntConsumer aoEscolher) {
        this.aoEscolher = aoEscolher;

        setHgap(8);
        setVgap(8);
    }
    public void atualizar(Jogador jogador, boolean jogador1,
        boolean mostrarTudo, boolean threeOpen, int selecionada) {

    getChildren().clear();

    List<Carta> mao = jogador.getMao();

    for (int i = 0; i < mao.size(); i++) {

        Carta carta = mao.get(i);
        CartaView cv = new CartaView(carta);

        cv.setDono(jogador1);
        boolean aberta = mostrarTudo || (threeOpen && jogador.estaAberta(carta));
        cv.setFechada(!aberta);
        cv.setSelecionada(mostrarTudo && i == selecionada);

        final int indice = i;
        if (mostrarTudo) {
            cv.setOnMouseClicked(e -> aoEscolher.accept(indice));
        }
        add(cv, i % 2, i / 2);
    }
}
}