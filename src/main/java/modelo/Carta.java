package modelo;

public class Carta {
	private int id;
	private String nome;
	private String tipo;
	private int cima; 
	private int direita; 
	private int baixo;
	private int esquerda;

	public Carta(int id, String nome, int cima, int direita, int baixo, int esquerda, String tipo) {
		this.id = id;
		this.nome = nome;
		this.cima = validarValor(cima);
		this.direita = validarValor(direita);
		this.baixo = validarValor(baixo);
		this.esquerda = validarValor(esquerda);
		this.tipo = tipo;
	}
	
	//CONSTRUTORES ANTIGOS - para rodar o testes
	public Carta(String nome, int cima, int direita, int baixo, int esquerda, String tipo) {
		this.nome = nome;
		this.cima = validarValor(cima);
		this.direita = validarValor(direita);
		this.baixo = validarValor(baixo);
		this.esquerda = validarValor(esquerda);
		this.tipo = tipo;
	}

	public Carta(String nome, int cima, int direita, int baixo, int esquerda) {
		this.nome = nome;
		this.cima = validarValor(cima);
		this.direita = validarValor(direita);
		this.baixo = validarValor(baixo);
		this.esquerda = validarValor(esquerda);
		this.tipo = "";
	}

	public int getLado(Direcao direcao) {
		switch (direcao) {
		case CIMA:
			return cima;
		case DIREITA:
			return direita;
		case BAIXO:
			return baixo;
		case ESQUERDA:
			return esquerda;
		default:
			throw new IllegalArgumentException("ERRO: Não existe um lado para essa direção");
		}
	}

	private int validarValor(int valor) {
		if (valor < 0 || valor > 10) {
			throw new IllegalArgumentException("ERRO: O lado deve ser um número de 0 a 10.");
		}
		return valor;
	}

	public String getNome() {
		return nome;
	}

	public String getTipo() {
		return tipo;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Carta: " + nome + " | Tipo: " + tipo + " | Cima: " + cima + " | Direita: " + direita + " | Baixo: "
				+ baixo + " | Esquerda: " + esquerda;
	}

}
