/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_16;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA1_16 {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
         double numero1, numero2;
         System.out.println("El numero1 solicitado:");
          numero1 = captu.nextDouble();
          System.out.println("El numero2 solicitado:");
          numero2 = captu.nextDouble();
           if(numero1 > numero2){//solo para verdadero o falso
        System.out.println("Numero 1 es mayor que numero 2");}
        if (numero2 > numero1){
        System.out.println("Numero 2 es mayor que numero 1");}
        else{
            System.out.println("Los dos numeros son iguales");
        }
    }
}
