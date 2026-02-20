
public class Aplicacion {

	Biblioteca b;
	
	public Aplicacion() {
		b = new Biblioteca();;
		Persistencia p=new Persistencia("fichero.dat");
		p.recuperar(b);
		System.out.println("Listado de libros:");
		System.out.println(b);
		System.out.println("Total de libros: "+b.getNumeroLibros());
		System.out.println("Total de libros de García Márquez:");
		System.out.println(b.getLibrosPorAutor("Gabriel García Márquez"));
	}
	
	public static void main(String[] args) {
		new Aplicacion();
	}
}
