package Caso3;

public class Concesionario {
    private String nombre;
    private String direccion;
    private String stock;
    public static int ContarConcesionario = 0;

    public Concesionario(String nombre, String direccion, String stock) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.stock = stock;
    }

    public void mostrarInfo() {
        System.out.println("Concesionario: " + nombre + " | Dirección: " + direccion + " | Stock: " + stock);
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

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Concesionario{" +
                "nombre='" + nombre + '\'' +
                ", direccion='" + direccion + '\'' +
                ", stock='" + stock + '\'' +
                '}';

}
}
