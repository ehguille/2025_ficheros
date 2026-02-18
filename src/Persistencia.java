import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Persistencia {
	
	Path ruta;
	
	public Persistencia(String ruta) {
		this.ruta=Path.of(ruta);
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
				b.add(new Libro(unLibro[0],unLibro[1]));
			}
			} catch (IOException e) {
					e.printStackTrace();
		}
	}
	

}
