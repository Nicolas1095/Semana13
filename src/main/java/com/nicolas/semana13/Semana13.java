/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package com.nicolas.semana13;
import java.util.Scanner;

/**
 *
 * @author USUARIO
 */
public class Semana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese nota 1: ");
        double nota1 = sc.nextDouble();
        System.out.print("Ingrese nota 2: ");
        double nota2 = sc.nextDouble();
        System.out.print("Ingrese nota 3: ");
        double nota3 = sc.nextDouble();
        double promedio = calcularPromedio(nota1, nota2, nota3);
        System.out.println("Su promedio es: " + promedio);
        
    }
    public static double calcularPromedio(double nota1, double nota2, double nota3){
        double promedio;
        promedio = (nota1+ nota2+nota3)/3;
        return promedio;
    }
}
