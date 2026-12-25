package ui;

import jogo.ConfiguracoesRegras;
import jogo.Jogo;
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
        cena.setRoot(new RegrasView(this));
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
    
    public void irParaResultado(Jogo jogo) {
    	System.out.println("Resultado");
    	/* TODO: Descomentar quando resultadoView estiver pronto (T9)
        ResultadoView resultadoView = new ResultadoView(jogo, this);
        cena.setRoot(resultadoView);
        */
    }
    
}
