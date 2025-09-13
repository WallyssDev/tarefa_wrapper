package br.com.wsousa;

public class Main {
    public static void main(String[] args) {
        // TIPO PRIMITIVA
        System.out.println("**** ABAIXO EM TIPO PRIMITIVO ****");
        int nota = 10;
        System.out.println(nota);

        //CONVERSÃO PARA WRAPPER
        System.out.println("**** CONVERSÃO PARA WRAPPER ****");
        Integer nota1 = Integer.valueOf(nota);
        System.out.println(nota1);


    }
}