/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.practicaencasa;

import java.util.Scanner;

/**
 *
 * @author Fernanda
 */
public class PracticaEnCasa {

    public static void main(String[] args) {
        Scanner calculadora = new Scanner(System.in);

        int n1, n2, resultado, opc;

        do {
            System.out.println("Ingrese la operacion que desee");
            System.out.println("1. Suma");
            System.out.println("2. resta");
            System.out.println("3. salir");

            opc = calculadora.nextInt();

            switch (opc) {
                case 1: {
                    System.out.println("Ingrese el primer num");
                    n1 = calculadora.nextInt();
                    System.out.println("Ingrese el segundo num");
                    n2 = calculadora.nextInt();

                    resultado = n1 + n2;
                    System.out.println("El resultado de la suma es: " + resultado);
                }
                break;

                case 2: {
                    System.out.println("Ingrese el primer num");
                    n1 = calculadora.nextInt();
                    System.out.println("Ingrese el segundo num");
                    n2 = calculadora.nextInt();

                    resultado = n1 - n2;
                    System.out.println("El resultado de la resta es: " + resultado);
                }
                break;

                case 3: {
                    System.out.println("saliendo...");
                }
                break;

                default:
                    System.out.println("Opcion incorrecta");

            }
        }while(opc!=3);
    }
}
