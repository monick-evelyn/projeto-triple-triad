package test;

import java.io.InputStream;
import java.util.List;

import dados.LeitorCSV;  
import modelo.Carta;
import modelo.Direcao;

public class TesteLeitorCSV {

	public static void main(String[] args) throws Exception {
		List<Carta> cartas = LeitorCSV.lerDoRecurso("/cards.csv");

		// 1) quantidade
		conferir(cartas.size() == 110, "deveria ter 110 cartas, veio " + cartas.size());
		System.out.println("Retorno: " + cartas.size() + " cartas. ");

		// 2) a carta 16 (Belhelmel)
		Carta c = null;
		for (Carta atual : cartas) {
			if (atual.getId() == 16) {
				c = atual;
				System.out.println("Carta encontrada: " + c);
			}
		}
		conferir(c != null, "carta de id 16 não encontrada");
		conferir(c.getNome().equals("Belhelmel"), "nome errado: " + c.getNome());
		conferir(c.getLado(Direcao.CIMA) == 3, "cima deveria ser 3");
		conferir(c.getLado(Direcao.DIREITA) == 4, "direita deveria ser 4");
		conferir(c.getLado(Direcao.BAIXO) == 5, "baixo deveria ser 5");
		conferir(c.getLado(Direcao.ESQUERDA) == 3, "esquerda deveria ser 3");

		// 3) o valor A virou 10 (Bahamut, id 97, tem UP:10)
		for (Carta atual : cartas) {
			if (atual.getId() == 97) {
				conferir(atual.getLado(Direcao.CIMA) == 10, "o A deveria virar 10");
			}
		}

		System.out.println("LeitorCSV: todos os testes passaram.");
	}

	private static void conferir(boolean condicao, String mensagem) {
		if (!condicao) {
			throw new IllegalStateException("FALHOU: " + mensagem);
		}
	}
}