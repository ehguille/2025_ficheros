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
	
	public String mostrarBiblioteca() {
		return toString();
	}
	
	public ArrayList<Libro> getLibrosPorAutor(String autor){
		ArrayList<Libro> resultadoConsulta=new ArrayList<Libro>();
		for(int i=0;i<libros.size();i++) {
			System.err.println(libros.get(i).getAutor()+"--"+autor);
			if(libros.get(i).getAutor().equals(autor))
				resultadoConsulta.add(libros.get(i));
		}
		return resultadoConsulta;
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
