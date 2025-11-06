package Caso2;

public class Paciente extends Hospital{
    private String nombrePaciente;
    private String enfermedad;

    public Paciente(String nombre, String ciudad, String capacidad, String nombrePaciente, String enfermedad) {
        super(nombre, ciudad, capacidad);
        this.nombrePaciente = nombrePaciente;
        this.enfermedad = enfermedad;
    }
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("nombre del paciente: " + nombrePaciente);
        System.out.println(" su enfermedad es : " + enfermedad);

    }
}
