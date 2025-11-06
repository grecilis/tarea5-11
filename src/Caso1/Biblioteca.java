package Caso1;

public class Biblioteca {
    private String nombre;
    private String direccion;
    private String cantidadLibros;

    public static int ContarBiblioteca = 0;

    public Biblioteca(String nombre, String direccion, String cantidadLibros) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.cantidadLibros = cantidadLibros;
        ContarBiblioteca++;
    }
    public static int ObtenertotalBiblioteca(){
        return ContarBiblioteca;
    }
    public void mostrarInfo(){
        System.out.println("nombre de la biblioteca :  " + nombre);
        System.out.println("direccion:  " + direccion);
        System.out.println("cantidad de libros: " + cantidadLibros);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCantidadLibros() {
        return cantidadLibros;
    }

    public void setCantidadLibros(String cantidadLibros) {
        this.cantidadLibros = cantidadLibros;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", cantidadLibros='" + cantidadLibros + '\'' +
                '}';
    }
}


