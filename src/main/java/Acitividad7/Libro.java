package Acitividad7;
	
public class Libro{
	    private String titulo;
	    private String autor;
	    private int ejemplares;
	    private int ejemprestados;

	    //constructor por defecto
	    public Libro() {
	    }

	    //constructor con parámetros
	    public Libro(String titulo, String autor, int ejemplares, int ejemprestados) {                                    
	        this.titulo = titulo;
	        this.autor = autor;
	        this.ejemplares = ejemplares;
	        this.ejemprestados = ejemprestados;
	    }
	    

	    //getters y setters
	    public String getAutor() {
	        return autor;
	    }

	    public void setAutor(String autor) {
	        this.autor = autor;
	    }

	    public int getEjemplares() {
	        return ejemplares;
	    }

	    public void setEjemplares(int ejemplares) {
	        this.ejemplares = ejemplares;
	    }

	    public int getPrestados() {
	        return ejemprestados;
	    }

	    public void setPrestados(int ejemprestados) {
	        this.ejemprestados = ejemprestados;
	    }

	    public String getTitulo() {
	        return titulo;
	    }

	    public void setTitulo(String titulo) {
	        this.titulo = titulo;
	    }

	    //método para realizar el prestamo de un libro
	    public boolean prestamo() {
	        boolean ejemprestado = true;
	        if (ejemprestados < ejemplares) {
	            ejemprestados++;
	        } else {
	            ejemprestado = false;
	        }
	        return ejemprestado;
	    }

	    //método para realizar la devolución de un libro
	    public boolean devolucion() {
	        boolean devuelto = true;
	        if (ejemprestados == 0) {
	            devuelto = false;
	        } else {
	            ejemprestados--;
	        }
	        return devuelto;
	    }

	    //método toString sobrescrito para mostrar los datos de la clase Libro
	    @Override
	    public String toString() {
	        return "\n---------------LIBRO--------------\n" +"titulo: " + titulo + "\nautor: " + autor +
	                  "\nejemplares: " + ejemplares + "\nprestados: " + ejemprestados;                                    
	    }
	    
	    
}
