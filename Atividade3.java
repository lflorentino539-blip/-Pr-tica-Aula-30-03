/*  * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license 
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template  */ 
package javaapplication3;  
import java.util.Scanner; 
public class Tabuada {

    public static void main(String[] args) {

        // Loop para os números de 1 a 10
        for (int i = 1; i <= 10; i++) {

            System.out.println("Tabuada do " + i + ":");

            // Loop para multiplicar de 1 a 10
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }

            // Linha em branco para separar
            System.out.println();
        }
    }
}