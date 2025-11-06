package Caso1;

public class MainBiblioteca {
    public static void main(String[] args) {
Biblioteca biblioteca1 = new Biblioteca("vargas llosa"," lima","5524455");
biblioteca1.mostrarInfo();

Libro libro1 = new Libro("los gallinas sin plumas","lima","525","doki","grecia");
  libro1.mostrarInfo();

        System.out.println("el total es :"+Biblioteca.ContarBiblioteca);
    }

}
