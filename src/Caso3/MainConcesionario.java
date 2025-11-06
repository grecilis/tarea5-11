package Caso3;

import Caso1.Biblioteca;

public class MainConcesionario {
    public static void main(String[] args) {
        Concesionario concesionario1 = new Concesionario("Auto Express", "lima", "55");
        concesionario1.mostrarInfo();

        Vehiculo vehiculo1 = new Vehiculo("Ruedas Dinámicas", "pumahuasi", "", "benz", 5020);
        vehiculo1.mostraInfo();

        System.out.println("el total es :" + Concesionario.ContarConcesionario);
    }

    }

