package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner leerTeclado= new (System.in);
        System.out.println("Sistema de control de ascenso de personas");

        Integer pesoUsuario;
        Integer alturaUsuario;

        System.out.println("El peso de los 5 usuarios es: ");
        pesoUsuario = leerTeclado.nextInt();

        System.out.println("La altura de los 5 usuarios es: ");
        alturaUsuario = leerTeclado.nextInt();

        if (pesoUsuario<150){
            System.out.println("Sigue tu destino");
        }else{
            System.out.println("Lo siento no puedes");
        }


    }
}