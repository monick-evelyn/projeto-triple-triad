package jogo;

import modelo.Carta;
import modelo.Jogador;
import modelo.Tabuleiro;
import regras.MotorDeCaptura;
import java.util.List;
import java.util.Random;

public class Jogo {
	private Tabuleiro tabuleiro;
	private Jogador jogador1;
	private Jogador jogador2;
	private Jogador jogadorAtual;
	private ConfiguracoesRegras config;
	private MotorDeCaptura motor;
	private List<Carta> baralho;
	private Random random;

	public Jogo(String nome1, String nome2, List<Carta> baralho, ConfiguracoesRegras config, Random random) {
		this.tabuleiro = new Tabuleiro();
		this.jogador1 = new Jogador(nome1);
		this.jogador2 = new Jogador(nome2);
		this.config = config;
		this.random = random;
		this.baralho = baralho;
		this.motor = new MotorDeCaptura(config);
	}

	public Jogador getJogador1() {
		return jogador1;
	}

	public Jogador getJogador2() {
		return jogador2;
	}

	public Jogador getJogadorAtual() {
		return jogadorAtual;
	}

	public Jogador getVencedor() { //Pega pela pontuação 
		if (jogador1.getPontos() > jogador2.getPontos()) return jogador1;
	    if (jogador2.getPontos() > jogador1.getPontos()) return jogador2;
	    
	    //Empata quem tiver mais celulas
	    //Pode ser retirado
	    int celulasJ1 = tabuleiro.contarCelulas(jogador1);
		int celulasJ2 = tabuleiro.contarCelulas(jogador2);

		if (celulasJ1 > celulasJ2) return jogador1;
		if (celulasJ2 > celulasJ1) return jogador2;
		return null;
	}

	public Tabuleiro getTabuleiro() {
		return tabuleiro;
	}

	public void iniciar() throws Exception {
		distribuirCartas();
		if (config.isThreeOpen()) {
			jogador1.abrirCartas(3, random);
			jogador2.abrirCartas(3, random);
		}
		sortearPrimeiro();
		
	}
	
	private void sortearPrimeiro() {
		int sorteado = random.nextInt(2);
		if (sorteado == 0) {
			jogadorAtual = jogador1;
		} else {
			jogadorAtual = jogador2;
		}
	}

	public void distribuirCartas() {
		Jogador.distribuirCartas(baralho, jogador1, jogador2, random);
	}

	public void trocarJogador() {
		if (jogadorAtual == jogador1) {
			jogadorAtual = jogador2;
		} else {
			jogadorAtual = jogador1;
		}
	}

	private Jogador oponente() {
		if (jogadorAtual == jogador1) {
			return jogador2;
		} else {
			return jogador1;
		}
	}
	
	public void atualizarPontuacao(int capturas) throws IllegalAccessException {
		for (int i = 0; i < capturas; i++) {
			jogadorAtual.ganharPonto();
			oponente().perderPonto();
		}
		if (jogador1.getPontos() + jogador2.getPontos() != 2 * Jogador.PONTOS_INICIAIS) {
			throw new IllegalAccessException("Pontuação inválida: a soma dos pontos deve ser 10.");
		}
	}
	
	public List<Integer> jogar(int indiceCarta, int posicao) throws Exception {
	    if (terminou()) {
	        throw new IllegalStateException("A partida já terminou.");
	    }
	    if (!tabuleiro.getCelula(posicao).estaVazia()) {
	        throw new IllegalArgumentException("Célula ocupada.");
	    }
	    Carta carta = jogadorAtual.jogarCarta(indiceCarta);
	    tabuleiro.colocarCarta(posicao, carta, jogadorAtual);

	    List<Integer> capturadas = motor.aplicar(tabuleiro, posicao, jogadorAtual);
	    try {
	        atualizarPontuacao(capturadas.size());
	    } catch (IllegalAccessException e) {
	        throw new IllegalStateException(e.getMessage());
	    }
	    if (!terminou()) {
	        trocarJogador();
	    }
	    return capturadas;
	}
	
	public boolean terminou() {
	    return tabuleiro.estaCheio();
	}

	public ConfiguracoesRegras getConfig() {
	    return config;
	}
	
	public List<String> getRegrasAtivadas() {
		return motor.getRegrasAtivadas();
	}

	public int getCapturasEmCadeia() {
		return motor.getCapturasEmCadeia();
	}
}
