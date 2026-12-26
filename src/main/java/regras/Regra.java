package regras;

import modelo.Jogador;
import modelo.Tabuleiro;
import java.util.List;

public interface Regra {
	
	public List<Integer> capturas(Tabuleiro tabuleiro, int posicao, Jogador jogador) throws Exception;
	
	public String getNome();
}
