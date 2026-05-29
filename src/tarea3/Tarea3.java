/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea3;

import java.util.Scanner;

/**
 *
 * @author juanp
 */
public class Tarea3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in);
        int opcion;

do {

    System.out.println("1. Formar palabra");
    System.out.println("2. Numeros primero");
    System.out.println("3. Ordenar alfabeticamente");
    System.out.println("4. Codificar cadenas");
    System.out.println("5. Salir");
    

    opcion = entrada.nextInt();
    entrada.nextLine();

    switch(opcion){

        case 1:
            ejercicioFormarPalabra();
            break;

        case 2:
            numerosPrimero();
            break;

        case 3:
           ordenarAlfabeticamente();
            break;

        case 4:
            codificarCadena();
            break;

        case 5:
            System.out.println("Fin de la tarea");
            break;

    }

}while(opcion != 5);

    }
    public static void ejercicioFormarPalabra() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Ingrese palabra 1:");
    String palabra1 = entrada.nextLine().toLowerCase();

    System.out.println("Ingrese palabra 2:");
    String palabra2 = entrada.nextLine().toLowerCase();

    String mayor;
    String menor;

    if (palabra1.length() >= palabra2.length()) {
        mayor = palabra1;
        menor = palabra2;
    } else {
        mayor = palabra2;
        menor = palabra1;
    }

    boolean sePuede = true;

    for (int i = 0; i < menor.length(); i++) {

        char letra = menor.charAt(i);

        if (letra == ' ') {
            continue;
        }

        boolean encontrada = false;

        for (int j = 0; j < mayor.length(); j++) {

            if (letra == mayor.charAt(j)) {
                encontrada = true;
                break;
            }
        }

        if (!encontrada) {
            sePuede = false;
            break;
        }
    }

    if (sePuede) {
        System.out.println("Si se puede formar");
    } else {
        System.out.println("No se puede formar");
    }

}
    public static void numerosPrimero() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Ingrese una cadena:");
    String texto = entrada.nextLine();

    String numeros = "";
    String letras = "";

    for (int i = 0; i < texto.length(); i++) {

        char c = texto.charAt(i);

        if (c >= '0' && c <= '9') {
            numeros += c;
        } else {
            letras += c;
        }
    }

    System.out.println(numeros + letras);

}
    public static void ordenarAlfabeticamente() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Ingrese texto:");
    String texto = entrada.nextLine().toLowerCase();

    int contador = 0;
    String ordenado = "";

    for (char letra = 'a'; letra <= 'z'; letra++) {

        for (int i = 0; i < texto.length(); i++) {

            char c = texto.charAt(i);

            if (c == letra) {
                ordenado += c;
            }

            if (c >= '0' && c <= '9') {
                contador++;
            }
        }
    }

    System.out.println("Ordenado: " + ordenado);
    System.out.println("Cantidad numeros: " + contador);

}
    public static void codificarCadena() {

    Scanner entrada = new Scanner(System.in);

    System.out.println("Ingrese texto:");
    String texto = entrada.nextLine().toLowerCase();

    String resultado = "";

    for (int i = 0; i < texto.length(); i++) {

        char c = texto.charAt(i);

        if (c >= 'a' && c <= 'z') {

            int numero = c - 96;
            resultado += numero + "-";

        } else if (c >= '0' && c <= '9') {

            switch (c) {

                case '1':
                    resultado += "A";
                    break;

                case '2':
                    resultado += "B";
                    break;

                case '3':
                    resultado += "C";
                    break;

                case '4':
                    resultado += "D";
                    break;

                case '5':
                    resultado += "E";
                    break;

                case '6':
                    resultado += "F";
                    break;

                case '7':
                    resultado += "G";
                    break;

                case '8':
                    resultado += "H";
                    break;

                case '9':
                    resultado += "I";
                    break;

                case '0':
                    resultado += "J";
                    break;
            }

        } else {

            resultado += " ";
        }

    }

    System.out.println(resultado);

}
}