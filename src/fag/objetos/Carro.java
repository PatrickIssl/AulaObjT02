package fag.objetos;

public class Carro {
	private String modelo;
	private int velocidade;
	
	public Carro(String modelo) {
		setModelo(modelo);
		velocidade = 0;
	}
	
	public void setModelo(String modelo) {
		if(modelo != null && !modelo.isBlank()) {
			this.modelo = modelo;
		}
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public int getVelocidade() {
		return velocidade;
	}
	
	public void acelerar(int delta) {
		if( delta > 0) {
			velocidade += delta;
		}
	}
	
	public void frear(int delta) {
		if( delta > 0 && (velocidade - delta) >= 0) {
			this.velocidade = velocidade - delta;
		}
	}
	
	
	
}
