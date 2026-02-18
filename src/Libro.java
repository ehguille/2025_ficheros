
public class Libro {
	
	private final String titulo, autor;
	
	/**
	 * TODO: Poner una restricción para que ni título ni autor
	 * puedan tener el carácter #, que usamos como separador.
	 * @param titulo
	 * @param autor
	 */
	public Libro(String titulo, String autor) {
		this.titulo=titulo;
		this.autor=autor;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public String getAutor() {
		return autor;
	}
	
	public String toString() {
		return titulo+"#"+autor;
	}

}
