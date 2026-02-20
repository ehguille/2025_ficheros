
public class Libro {
	
	private final String titulo, autor;
	private final int anioPublicacion;
	
	/**
	 * TODO: Poner una restricción para que ni título ni autor
	 * puedan tener el carácter #, que usamos como separador.
	 * @param titulo
	 * @param autor
	 */
	public Libro(String titulo, String autor, int anioPublicacion) {
		this.titulo=titulo;
		this.autor=autor;
		this.anioPublicacion=anioPublicacion;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public String getAutor() {
		return autor;
	}
	
	public int getAnioPublicacion() {
		return anioPublicacion;
	}
	
	public String toString() {
		return anioPublicacion+"#"+titulo+"#"+autor;
	}

}
