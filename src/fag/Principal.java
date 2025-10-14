package fag;

import fag.objetos.Carro;
import fag.objetos.Livro;
import fag.objetos.Produto;

public class Principal {

	public static void main(String[] args) {
		atividadeTres();
	}
	
	public static void atividadeUm() {
		Produto produto = new Produto("Borracha", 5.9, 10);
		System.out.printf("Produto: %s, Preço final: %.2f", produto.getNome(), produto.precoComDesconto());	
	}
	
	public static void atividadeDois() {
		Carro carro = new Carro("Corsa");
		carro.acelerar(100);
		carro.frear(25);
		System.out.println(carro.getVelocidade());
	}

	public static void atividadeTres() {
		Livro livroUm = new Livro("Saudades mil", 350);

		Livro livroDois = new Livro("Diario de um banana: Faça voce mesmo!", 224);

		System.out.println(livroUm.resumo());
		System.out.println(livroDois.resumo());
		
	}	
}
