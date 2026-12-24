package ui;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;

public class RegrasView extends VBox {
    private final Navegador navegador;
    private final Label tituloRegra;
    private final Label descricaoRegra;
    private final Label exemploRegra;
    

    public RegrasView(Navegador navegador) {
        this.navegador = navegador;
        this.setAlignment(Pos.CENTER);
        this.setSpacing(20);
        this.getStyleClass().add("regras");

        Label titulo = new Label("REGRAS DO JOGO");
        titulo.getStyleClass().add("menu-titulo");

        ToggleGroup grupo = new ToggleGroup();

        ToggleButton basica = new ToggleButton("Básica");
        ToggleButton same = new ToggleButton("Same");
        ToggleButton plus = new ToggleButton("Plus");
        ToggleButton combo = new ToggleButton("Combo");
        ToggleButton threeOpen = new ToggleButton("Three Open");
        basica.setToggleGroup(grupo);
        same.setToggleGroup(grupo);
        plus.setToggleGroup(grupo);
        combo.setToggleGroup(grupo);
        threeOpen.setToggleGroup(grupo);

        basica.getStyleClass().add("regra-aba");
        same.getStyleClass().add("regra-aba");
        plus.getStyleClass().add("regra-aba");
        combo.getStyleClass().add("regra-aba");
        threeOpen.getStyleClass().add("regra-aba");

        basica.setSelected(true);

        grupo.selectedToggleProperty().addListener(
                (obs, anterior, atual) -> {
                    if (atual == null && anterior != null) {
                        grupo.selectToggle(anterior);
                    }
                }
        );

        HBox abas = new HBox(10);
        abas.setAlignment(Pos.CENTER);

        abas.getChildren().addAll(
                basica, same, plus, combo, threeOpen);

        this.getChildren().addAll(titulo, abas);

        tituloRegra = new Label();
        tituloRegra.getStyleClass().add("regra-titulo");

        descricaoRegra = new Label();
        descricaoRegra.getStyleClass().add("regra-descricao");
        descricaoRegra.setWrapText(true);

        exemploRegra = new Label();
        exemploRegra.getStyleClass().add("regra-exemplo");
        exemploRegra.setWrapText(true);

        VBox painelRegra = new VBox(15);
        painelRegra.setAlignment(Pos.CENTER);
        painelRegra.getStyleClass().add("regra-painel");

        painelRegra.getChildren().addAll(
                tituloRegra, descricaoRegra, exemploRegra);

        this.getChildren().add(painelRegra);
        basica.setOnAction(e -> atualizarRegra("Básica"));
        same.setOnAction(e -> atualizarRegra("Same"));
        plus.setOnAction(e -> atualizarRegra("Plus"));
        combo.setOnAction(e -> atualizarRegra("Combo"));
        threeOpen.setOnAction(e -> atualizarRegra("Three Open"));

        atualizarRegra("Básica");

        Label pontuacao = new Label(
        "Cada jogador começa com 5 pontos. "
        + "Cada captura soma 1 ponto ao jogador "
        + "e retira 1 ponto do adversário. "
        + "Vence quem tiver mais pontos ao final da partida. "
        + "Em caso de igualdade, vence quem possuir mais células "
        + "no tabuleiro. Se a igualdade persistir, ocorre um empate."
        );

        pontuacao.setWrapText(true);
        pontuacao.getStyleClass().add("regra-rodape");

        this.getChildren().add(pontuacao);

        Button voltar = new Button("Voltar ao menu");
        voltar.getStyleClass().add("menu-botao");

        voltar.setOnAction(e -> navegador.irParaMenu());

        this.getChildren().add(voltar);

    }
    private void atualizarRegra(String regra) {
    switch (regra) {
        case "Básica":
            tituloRegra.setText("Regra Básica");
            descricaoRegra.setText(
                "Uma carta captura uma carta adversária quando "
                + "seu valor no lado adjacente é maior."
            );
            exemploRegra.setText(
                "Exemplo: se o lado direito da sua carta vale 8 "
                + "e o lado esquerdo da adversária vale 5, "
                + "você captura a carta adversária."
            );
            break;

        case "Same":
            tituloRegra.setText("Regra Same");
            descricaoRegra.setText(
                "É ativada quando pelo menos dois pares de lados "
                + "adjacentes possuem valores iguais, envolvendo "
                + "pelo menos uma carta adversária."
            );
            exemploRegra.setText(
                "Exemplo: dois lados da carta jogada possuem "
                + "valores 5 e 7, iguais aos lados correspondentes "
                + "das cartas vizinhas."
            );
            break;

        case "Plus":
            tituloRegra.setText("Regra Plus");
            descricaoRegra.setText(
                "É ativada quando as somas de pelo menos dois pares "
                + "de lados adjacentes são iguais, envolvendo "
                + "pelo menos uma carta adversária."
            );
            exemploRegra.setText(
                "Exemplo: 4 + 6 = 10 e 7 + 3 = 10."
            );
            break;

        case "Combo":
            tituloRegra.setText("Regra Combo");
            descricaoRegra.setText(
                "Cartas capturadas pelas regras Same ou Plus "
                + "podem gerar novas capturas em cadeia "
                + "pela comparação básica."
            );
            exemploRegra.setText(
                "Exemplo: uma carta capturada por Same possui "
                + "um lado de valor 9 contra uma adversária "
                + "de valor 4, gerando outra captura."
            );
            break;

        case "Three Open":
            tituloRegra.setText("Regra Three Open");
            descricaoRegra.setText(
                "Três cartas da mão de cada jogador são "
                + "reveladas ao adversário no início da partida."
            );
            exemploRegra.setText(
                "Exemplo: das cinco cartas de um jogador, "
                + "três ficam visíveis e duas permanecem ocultas."
            );
            break;
    }
}

    
}
