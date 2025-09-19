/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva1_24_califas;

import java.util.Scanner;

/**
 *
 * @author chchc
 */
public class EVA1_24_CALIFAS {

    public static void main(String[] args) {
        
       Scanner input = new Scanner(System.in);
        int califa;
       
        
        System.out.println("Introduzca su calificacion");
        califa = Byte.parseByte(input.nextLine());
        
        
        if(califa>=90){
            System.out.println("Tu calificacion es A");   
       }else
         if(califa>=80&& califa<=89){
            System.out.println("Tu calificacion es B");   
       }else
          if(califa>=70&& califa<=79){
            System.out.println("Tu calificacion es C");   
       }else
           if(califa>=60&& califa<=69){
            System.out.println("Tu calificacion es D");   
       }else
            if(califa>=0 && califa<=59){
            System.out.println("Tu calificacion es F");   
       }
    }
}
