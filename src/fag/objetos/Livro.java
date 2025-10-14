package fag.objetos;

public class Livro {

	private String titulo;
	private int paginas;
	
	public Livro() {}
	public Livro(String titulo, int paginas) {
		setTitulo(titulo);
		setPaginas(paginas);
	}
	
	public void setTitulo(String titulo) {
		if(titulo != null && !titulo.isEmpty()) {
			this.titulo = titulo;
		}
	}
	
	public void setPaginas(int paginas) {
		if(paginas > 0) {
			this.paginas = paginas;
		}
	}
	public String getTitulo() {
		return titulo;
	}
	
	public int getPaginas() {
		return paginas;
	}
	
	public String resumo() {
		return "Título: "+titulo+" ( "+paginas+" págs ).";
	}
	
	
	
}
