import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Persistencia {
	
	private Path ruta;
	
	public Persistencia(String nombreFichero) {
		this.ruta=Path.of(nombreFichero);
	}
	
	public void guardar(Biblioteca b) {
		try {
			Files.writeString(ruta, b.toString(), StandardOpenOption.CREATE, StandardOpenOption.WRITE);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public void recuperar(Biblioteca b) {
		try {
			String libros=Files.readString(ruta);
			//Mejorable con: libros.lines().forEach(linea -> System.out.println(linea));
			String[] listaLibros=libros.split("\n");
			for(int i=0;i<listaLibros.length;i++) {
				String[] unLibro=listaLibros[i].split("#");
				String titulo=unLibro[0];
				String autor=unLibro[1];
				String anio=unLibro[2];
				int anioEntero=Integer.parseInt(anio.substring(0, 3));
				b.add(new Libro(titulo,autor,anioEntero));
			}
			} catch (IOException e) {
					e.printStackTrace();
		}
	}
	

}
