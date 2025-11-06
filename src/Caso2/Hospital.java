package Caso2;

public class Hospital {
    private String nombre;
    private String ciudad;
    private String capacidad;
    public static int ContarHospital = 0;

    public Hospital(String nombre, String ciudad, String capacidad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capacidad = capacidad;
        ContarHospital++;
    }
    public void mostrarInfo(){
        System.out.println("nombre del hospital :  " + nombre);
        System.out.println("esta hubicado en:  " + ciudad);
        System.out.println("cuantos pacientes puede entrar: " + capacidad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "Hospital{" +
                "nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", capacidad='" + capacidad + '\'' +
                '}';
    }
}

