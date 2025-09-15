
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;


public class Exerc2_ElementosPorIndice {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<Double> numeros = new ArrayList<>();
        
        double numero = 0;
        
          System.out.println("Digite 5 numeros decimais: ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Numero "+(i+1)+" :");    
             numero = teclado.nextDouble();
            numeros.add(numero);
        
        
        }
        
       System.out.println("Lista de Numeros após a substituição: "+numeros.get(2));
        
        
        
    }
    
}
