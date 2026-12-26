package ui;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.List;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import jogo.Jogo;
import modelo.Jogador;

public class PartidaView extends BorderPane {
	private final Jogo jogo;
	private final Navegador navegador;
	private final TabuleiroView tabuleiro;
	private final MaoView mao1;
	private final MaoView mao2;
	private final Label placar1 = new Label();
	private final Label placar2 = new Label();
	private final Label vez = new Label();
	private final Label aviso = new Label();
	private int cartaEscolhida = -1;
	
	private boolean maoRevelada = false;
	private final Button btnRevelar = new Button();
	
	private final Button btnResultado = new Button("Ver resultado");

	public PartidaView(Jogo jogo, Navegador navegador) {
		this.jogo = jogo;
		this.navegador = navegador;
		this.getStyleClass().add("menu");
		

		this.tabuleiro = new TabuleiroView(posicao -> aoClicarCelula(posicao));
		mao1 = new MaoView(i -> aoClicarCarta(jogo.getJogador1(), i));
		mao2 = new MaoView(i -> aoClicarCarta(jogo.getJogador2(), i));

		// TOPO: placar + vez
		placar1.getStyleClass().add("placar");
		placar2.getStyleClass().add("placar");
		vez.getStyleClass().add("menu-titulo");
		aviso.getStyleClass().add("partida-texto");

		VBox centroTopo = new VBox(4, vez, aviso);
		centroTopo.setAlignment(Pos.CENTER);

		Label nome1 = new Label(jogo.getJogador1().getNome() + " · azul");
		nome1.getStyleClass().add("partida-texto");
		Label nome2 = new Label(jogo.getJogador2().getNome() + " · vermelho");
		nome2.getStyleClass().add("partida-texto");

		HBox topo = new HBox(40, new HBox(12, placar1, nome1), 
				centroTopo, 
				new HBox(12, nome2, placar2));
		
		topo.setAlignment(Pos.CENTER);

		setTop(topo);
		setCenter(tabuleiro);
		setLeft(mao1);
		setRight(mao2);

		// BASE: regras ativas + nova partida
		Label regras = new Label("Same · Plus · Combo · Three Open");
		regras.getStyleClass().add("partida-texto");
		Button nova = new Button("Nova partida");
		nova.getStyleClass().add("menu-botao");
		nova.setOnAction(e -> navegador.irParaCadastro());
		
		aviso.setText(jogo.getJogadorAtual().getNome() + " foi sorteado para começar.");
		
		btnRevelar.setText("Mostrar minha mão");
		btnRevelar.getStyleClass().add("botao-revelar");
		btnRevelar.setOnAction(e -> {
			maoRevelada = true;
			aviso.setText("Escolha uma carta da sua mão.");
			atualizar();
		});
		
		btnResultado.getStyleClass().add("botao-revelar");
		btnResultado.setOnAction(e -> navegador.irParaResultado(jogo));
		btnResultado.setVisible(false);
		btnResultado.setManaged(false);

		BorderPane base = new BorderPane();
		base.setLeft(regras);
		base.setCenter(new StackPane(btnRevelar, btnResultado));
		base.setRight(nova);
		setBottom(base);
		
		atualizar();
	}

	private void aoClicarCelula(int posicao){
		if (!maoRevelada) {
			aviso.setText("Clique em \"mostrar minha mão\" primeiro.");
			return;
		}
		
		if (cartaEscolhida < 0) {
			aviso.setText("Escolha uma carta primeiro.");
			return;
		}

		List<Integer> capturadas;
		try {
			capturadas = jogo.jogar(cartaEscolhida, posicao);
		} catch (Exception e) {
			aviso.setText(e.getMessage());
			return;
		}
		
		cartaEscolhida = -1;
		maoRevelada = false;  //mão fecha pro próximo jogador
		atualizar();
		aviso.setText(descreverJogada(capturadas.size())); 
	}

	private void aoClicarCarta(Jogador dono, int indice) {
		if (dono != jogo.getJogadorAtual() || !maoRevelada) {
			return; // só a mão de quem joga reage
		}

		cartaEscolhida = indice;
		String nomeCarta = dono.getMao().get(indice).getNome();
		aviso.setText(nomeCarta + " selecionada. Clique numa casa vazia.");
		atualizar();
	}

	private void atualizar() {
		boolean vezDoJ1 = jogo.getJogadorAtual() == jogo.getJogador1();
		boolean threeOpenAtiva = jogo.getConfig().isThreeOpen();
		
		boolean abrirMao1 = vezDoJ1 && maoRevelada;
		boolean abrirMao2 = !vezDoJ1 && maoRevelada;
		
		btnRevelar.setText("Sou " + jogo.getJogadorAtual().getNome() + ", mostrar minha mão");
		btnRevelar.setVisible(!maoRevelada && !jogo.terminou());
		btnRevelar.setManaged(!maoRevelada && !jogo.terminou());

		tabuleiro.atualizar(jogo);
		mao1.atualizar(jogo.getJogador1(), true, abrirMao1, threeOpenAtiva, vezDoJ1 ? cartaEscolhida : -1);
		mao2.atualizar(jogo.getJogador2(), false, abrirMao2, threeOpenAtiva, vezDoJ1 ? -1 : cartaEscolhida);

		placar1.setText(String.valueOf(jogo.getJogador1().getPontos()));
		placar2.setText(String.valueOf(jogo.getJogador2().getPontos()));

		vez.setText("VEZ DE " + jogo.getJogadorAtual().getNome().toUpperCase());
		
		boolean fim = jogo.terminou();
		btnResultado.setVisible(fim);
		btnResultado.setManaged(fim);
		vez.setText(fim ? "FIM DE PARTIDA" : "VEZ DE " + jogo.getJogadorAtual().getNome().toUpperCase());
	}
	
	private String descreverJogada(int totalCapturadas) {
		if (totalCapturadas == 0) {
			return "Nenhuma captura.";
		}
		String regras = String.join(" + ", jogo.getRegrasAtivadas());   //Ex.: "Básica + Combo"
		String cartas = (totalCapturadas == 1) ? "1 carta capturada." : totalCapturadas + " cartas capturadas.";
		return regras + ": " + cartas;
	}
}
