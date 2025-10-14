package fag.objetos;

public class Produto {

	private String nome;
	private double preco;
	private double descontoPercent;
	
	public Produto() {
	}

	public Produto(String nome, double preco, double descontoPercent) {
		setNome(nome);
		setPreco(preco);
		setDescontoPercent(descontoPercent);
	}

	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preco) {
		if(preco >= 0) {
			this.preco = preco;
		}
	}

	public double getDescontoPercent() {
		return descontoPercent;
	}

	public void setDescontoPercent(double descontoPercent) {
		if(descontoPercent >= 0 && descontoPercent <= 100) {
			this.descontoPercent = descontoPercent;
		}
	}
	
	public double precoComDesconto() {
		return  preco - (preco * descontoPercent/100);
	}
	
	
	
}
