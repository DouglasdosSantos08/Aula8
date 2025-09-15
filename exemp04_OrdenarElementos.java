
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class exemp04_OrdenarElementos {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();
        Random rd = new Random();
        
        System.out.println("Digite 10 numeros inteiros: ");
        for (int i = 0; i < 10; i++) {
       //     System.out.println("Numero "+(i+1)+" :"); 
       int numeroaleatorio = rd.nextInt(101);
      numeros.add(numeroaleatorio);
       System.out.println("Numero "+(i+1)+" :"+numeroaleatorio); 
            
        }
     Collections.sort(numeros);  //ordenar a lista em ordem crescente
        System.out.println("Numeros ordenados "+numeros);  
        
        }
        
        
        
    }
    

