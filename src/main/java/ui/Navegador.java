package ui;

import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import jogo.ConfiguracoesRegras;
import jogo.Jogo;
import javafx.geometry.Pos;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.scene.control.Alert;

import javafx.scene.Scene;
import modelo.Carta;

public class Navegador {

    private final Scene cena;
    private final List<Carta> baralho;

    public Navegador(Scene cena) {
        this.cena = cena;
        this.baralho = new ArrayList<>();
    }

    public void irParaMenu() {
        cena.setRoot(new MenuView(this));
    }

    public void carregarBaralho(List<Carta> cartas) {
        this.baralho.clear();
        this.baralho.addAll(cartas);
    }

    public void irParaCadastro() {
        cena.setRoot(new CadastroView(this));
    }

    public void irParaRegras() {
        mostrarTelaProvisoria("Regras do jogo");
    }

    private void mostrarTelaProvisoria(String titulo) {
    VBox tela = new VBox(20);
    tela.setAlignment(Pos.CENTER);
    tela.getStyleClass().add("menu");

    Label mensagem = new Label(titulo + " - Em desenvolvimento");
    mensagem.getStyleClass().add("menu-titulo");

    Button btnVoltar = new Button("Voltar");
    btnVoltar.getStyleClass().add("menu-botao");
    btnVoltar.setOnAction(e -> irParaMenu());

    tela.getChildren().addAll(mensagem, btnVoltar);

    cena.setRoot(tela);
}

    public void novaPartida(String nome1, String nome2) {
        List<Carta> copiaBaralho = new ArrayList<>(baralho);

        ConfiguracoesRegras config = new ConfiguracoesRegras();
        Random random = new Random();
    
        Jogo jogo = new Jogo(nome1, nome2, copiaBaralho, config, random);
    
        try{
            jogo.iniciar();
            cena.setRoot(new PartidaView(jogo, this));
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);            alerta.setTitle("Erro!");
            alerta.setHeaderText("Não foi possível iniciar a partida");
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
        
    }
    
    /*public void irParaResultado(Jogo jogo) {
        ResultadoView resultadoView = new ResultadoView(jogo, this);
        cena.setRoot(resultadoView);
    }*/
     
    
}
