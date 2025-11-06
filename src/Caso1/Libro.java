package Caso1;

public class Libro extends Biblioteca{
    private String titulo;
    private String autor;

    public Libro(String nombre, String direccion, String cantidadLibros, String titulo, String autor) {
        super(nombre, direccion, cantidadLibros);
        this.titulo = titulo;
        this.autor = autor;
    }
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("el titulo del libro es: " + titulo);
        System.out.println(" el autor es: " + autor);

    }
}
