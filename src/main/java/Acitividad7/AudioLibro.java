package Acitividad7;

public final class AudioLibro extends Libro{

	    private int duracion;
	    private String narrador;

	    // constructor
	    public AudioLibro(String titulo, String autor, int ejemplares, int prestados, int duracion, String narrador) {
	        super(titulo, autor, ejemplares, prestados);
	        this.duracion = duracion;
	        this.narrador = narrador;
	    }
	    //constructor copia 
	    public AudioLibro(AudioLibro a) {
	        super(a.getTitulo(), a.getAutor(), a.getEjemplares(), a.getPrestados());
	        this.duracion = a.duracion;
	        this.narrador = a.narrador;
	    }

	    // getters y setters
	    public int getDuracion() {
	        return duracion;
	    }

	    public void setDuracion(int duracion) {
	        this.duracion = duracion;
	    }

	    public String getNarrador() {
	        return narrador;
	    }

	    public void setNarrador(String narrador) {
	        this.narrador = narrador;
	    }

	    @Override
	    public String toString() {
	        return super.toString() + "\nduracion: " + duracion + "\nnarrador: " + narrador ;
	    }
	}

