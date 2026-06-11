package Acitividad7;

	public class Main {
	    public static void main(String[] args) {

	        Manga m1 = new Manga("Naruto", "Kishimoto", 5, 0, 1, "Kishimoto");
	        
	      
	        Manga m2 = new Manga("One Piece", "Oda", 3, 0, 10, "Oda");

	        AudioLibro a1 = new AudioLibro("1984", "Orwell", 2, 0, 300, "Juan");
	        AudioLibro a2 = new AudioLibro("It", "King", 1, 0, 600, "Pedro");

	        // pruebas
	        m1.prestamo();
	        m1.prestamo();

	        a1.prestamo();
	        a1.devolucion();
	        
	        // prestamo
	        m2.prestamo();
	        a2.prestamo();

	        // cambio con setter(nombre narrador)
	        a1.setNarrador("Carlos");

	        // mostrar
	        System.out.println(m1);
	        System.out.println(m2);
	        System.out.println(a1);
	        System.out.println(a2);
	    }
	}


