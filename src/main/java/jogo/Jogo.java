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
		//System.out.println("O jogador que começa é: " + jogadorAtual.getNome());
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

	//TODO: Apagar métodos
		/*
		private Carta escolherCarta() {
			Tela.desenharMaoOponente(oponente(), config.isThreeOpen());
			Tela.desenharMao(jogadorAtual);
			int indice = Entrada.lerInteiro("Qual carta deseja escolher: ", 1, jogadorAtual.getMao().size());
			return jogadorAtual.jogarCarta(indice - 1);
		}

		private int escolherCelula() {
			int escolhaCelula = Entrada.lerInteiro("Qual célula deseja escolher: ", 1, 9);
			while (!tabuleiro.getCelula(escolhaCelula).estaVazia()) {
				System.out.println("A célula está ocupada, escolha outra: ");
				escolhaCelula = Entrada.lerInteiro("Qual célula deseja escolher: ", 1, 9);
			}
			return escolhaCelula;
		}
		*/
	
	//TODO: Apagar metodo
	/*
	@SuppressWarnings("unused")
	private void jogarTurno() throws Exception {
		Tela.mostrarRegras(config);
		Tela.desenharTabuleiro(tabuleiro, jogador1, jogador2);

		Carta carta = escolherCarta();
		int posicao = escolherCelula();

		tabuleiro.colocarCarta(posicao, carta, jogadorAtual);

		List<Integer> capturadas = motor.aplicar(tabuleiro, posicao, jogadorAtual);
		atualizarPontuacao(capturadas.size());
		if (!capturadas.isEmpty()) {
			Tela.mostrarJogada(jogadorAtual.getNome(), capturadas.size(), motor.getRegrasAtivadas(),
					motor.getCapturasEmCadeia());
		}
		
		if (jogador1.getPontos() != 10 && jogador2.getPontos() != 10) {
			Tela.desenharPlacar(jogador1, jogador2);
		}
	}*/
	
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
	
	/* TODO: Apagar metodo
	public void finalizar() {
		Tela.mostrarResultado(tabuleiro, jogador1, jogador2, getVencedor());
	}*/
	
	public boolean terminou() {
	    return tabuleiro.estaCheio();
	}

	public ConfiguracoesRegras getConfig() {
	    return config;
	}
	
	//TODO: Mostrar mensagems de combo
	public void getRegrasAtivas() {
		return;
	}
	
	public void getCapturasEmCadeia() {
		return;
	}
	
	
}
