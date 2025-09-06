/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temperaturas;

/**
 *
 * @author PC 1
 */
public class TEMPERATURAS {

    public static void main(String[] args) {
    
       
        String[] ciudades = {"Quito", "Guayaquil"};
        String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};
        String[] semanas = {"Semana 1","Semana 2"};

     
        int[][][] temperaturas = {
            { {14, 13}, {15, 14}, {15, 14}, {16, 15}, {16, 15}, {14, 13}, {13, 12} }, 
            { {28, 29}, {28, 30}, {29, 30}, {30, 31}, {30, 31}, {29, 30}, {28, 29} }, 

        };

        System.out.println("Promedios de temperatura (°C) por ciudad y semana");
        System.out.println("-------------------------------------------------");

        for (int i = 0; i < ciudades.length; i++) {
            System.out.println("Ciudad: " + ciudades[i]);
            for (int j = 0; j < semanas.length; j++) {
                int suma = 0;
                for (int k = 0; k < dias.length; k++) {
                    suma += temperaturas[i][k][j];
                }
                double promedio = (double) suma / dias.length;
                System.out.println("  " + semanas[j] + " -> Promedio: " + promedio);
            }
            System.out.println();
        }
    }
}
