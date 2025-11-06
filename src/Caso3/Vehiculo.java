package Caso3;

public class Vehiculo extends Concesionario{
    private String marca;
    private int precio;

    public Vehiculo(String nombre, String direccion, String stock, String marca, int precio) {
        super(nombre, direccion, stock);
        this.marca = marca;
        this.precio = precio;
    }
    public void mostraInfo(){
        super.mostrarInfo();
        System.out.println(" la marca es: "+ marca);
        System.out.println("su precio es de = " + precio);



}
}
