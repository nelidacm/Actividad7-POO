package Acitividad7;

public class Manga extends Libro {

	    private int numeroTomo;
	    private String ilustrador;

	    public Manga(String titulo, String autor, int ejemplares, int prestados, int numeroTomo, String ilustrador) {
	        super(titulo, autor, ejemplares, prestados);
	        this.numeroTomo = numeroTomo;
	        this.ilustrador = ilustrador;
	    }
	    
	    public Manga(Manga m) {
	        super(m.getTitulo(), m.getAutor(), m.getEjemplares(), m.getPrestados());
	        this.numeroTomo = m.numeroTomo;
	        this.ilustrador = m.ilustrador;
	    }

	    public int getNumeroTomo() {
	        return numeroTomo;
	    }

	    public void setNumeroTomo(int numeroTomo) {
	        this.numeroTomo = numeroTomo;
	    }

	    public String getIlustrador() {
	        return ilustrador;
	    }

	    public void setIlustrador(String ilustrador) {
	        this.ilustrador = ilustrador;
	    } 
	    


	    @Override
	    public String toString() {
	        return super.toString() + "\ntomo: " + numeroTomo + "\nilustrador: " + ilustrador;
	    }
	 //  Esto no se puede en Java
	 // public class Manga extends Libro, MaterialDigital { }

	 // Java no permite herencia múltiple (solo una clase padre)
	    
	   
	}


