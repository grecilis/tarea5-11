package Caso2;

import Caso1.Biblioteca;

public class MainHospital {
    public static void main(String[] args) {
        Hospital hospital1 = new Hospital("fonk", "tingo maria", "1521");
        hospital1.mostrarInfo();

Paciente paciente1 = new Paciente("guadalupe","aucayacu","1552","luis","cancer");
paciente1.mostrarInfo();

        System.out.println("el total es :"+Hospital.ContarHospital);

    }
}
