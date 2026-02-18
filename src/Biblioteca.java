import java.util.ArrayList;

public class Biblioteca {
	
	private ArrayList<Libro> libros;
	
	public Biblioteca() {
		libros=new ArrayList<Libro>();
	}
	
	public void add(Libro l) {
		libros.add(l);
	}
	
	public void remove(Libro l) {
		libros.remove(l);
	}
	
	public int getNumeroLibros() {
		return libros.size();
	}
	
	public String toString() {
		String resultado="";
		for(int i=0;i<libros.size();i++) {
			resultado+=libros.get(i);
			if(i<libros.size()-1)
				resultado+="\n";
		}
		return resultado;
	}

}
