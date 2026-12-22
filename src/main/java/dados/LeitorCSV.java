package dados;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;

import modelo.Carta;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LeitorCSV {

	private static final int MINIMO_CARTAS = 10;

	// 1) Lê de um arquivo do disco. Pode manter para os testes.
	public static List<Carta> ler(InputStream in) throws FileNotFoundException {
		BufferedReader leitor = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_16));
		return converter(leitor.lines().toList());
	}

	// 2) NOVO: lê de dentro do projeto (src/main/resources). É o que o JavaFX usa.
	public static List<Carta> lerDoRecurso(String caminho) {
		try (InputStream in = LeitorCSV.class.getResourceAsStream(caminho)) {
			if (in == null) {
				throw new IllegalStateException("Arquivo não encontrado: " + caminho);
			}
			InputStreamReader stream = new InputStreamReader(in, StandardCharsets.UTF_16);
			BufferedReader leitor = new BufferedReader(stream);
			return converter(leitor.lines().toList());
		} catch (Exception e) {
			throw new IllegalStateException("Erro ao ler " + caminho, e);
		}
	}
	
	public static List<Carta> converter(List<String> linhas) {
		List<Carta> cartas = new ArrayList<>();
		
		String linha;
		// pula o cabeçalho (id;name;ranks;element)
		int contador = 1;

		while (contador < linhas.size()) {
			try {
				linha = linhas.get(contador).trim();
				cartas.add(converterLinha(linha));
				contador++;
			} catch (RuntimeException e) {
				System.out.println("Aviso: linha " + (contador) + " ignorada (" + e.getMessage() + ")");
				contador++;
			}
		}

		if (cartas.size() < MINIMO_CARTAS) {
			throw new IllegalStateException(
					"Erro: o CSV tem " + cartas.size() + " cartas válidas; são necessárias " + MINIMO_CARTAS + ".");
		}
		
		return cartas;
	}

	private static List<String> lerLinhas(String caminho) {
		try {
			return Files.readAllLines(Path.of(caminho), StandardCharsets.UTF_16);
		} catch (NoSuchFileException e) {
			System.out.println("Erro: arquivo de cartas não encontrado em " + caminho);
		} catch (Exception e) {
			System.out.println("Erro ao ler " + caminho + ": " + e.getMessage());
		}
		System.exit(1);
		return List.of(); // nunca chega aqui
	}

	private static Carta converterLinha(String linha) {
		String csvSeparador = ";";
		String[] colunas = linha.split(csvSeparador);

		if (colunas.length < 4) {
			throw new IllegalArgumentException("Esperava 4 colunas, veio " + colunas.length);
		}

		int id = Integer.parseInt(colunas[0].trim());
		String nome = colunas[1].trim();
		String tipo = colunas[3].trim();

		int cima = -1, baixo = -1, esquerda = -1, direita = -1;
		String lados = colunas[2].replace("[", "").replace("]", ""); // retira []

		for (String par : lados.split(",")) {
			String[] chaveValor = par.split(":");

			if (chaveValor.length != 2) {
				throw new IllegalArgumentException("Lado não está no padrão detectável: " + par);
			}

			int valor = converterValor(chaveValor[1]);

			switch (chaveValor[0].trim().toUpperCase()) {
			case "UP":
				cima = valor;
				break;

			case "DOWN":
				baixo = valor;
				break;

			case "LEFT":
				esquerda = valor;
				break;

			case "RIGHT":
				direita = valor;
				break;

			default:
				throw new IllegalArgumentException("Lado desconhecido: " + chaveValor[0]);
			}
		}

		if (cima < 0 || baixo < 0 || esquerda < 0 || direita < 0) {
			throw new IllegalArgumentException("Faltou algum dos 4 lados");
		}
		return new Carta(id, nome, cima, direita, baixo, esquerda, tipo);
	}

	private static int converterValor(String texto) {
		if (texto.trim().equalsIgnoreCase("A")) {
			return 10;
		}
		return Integer.parseInt(texto);
	}
}
