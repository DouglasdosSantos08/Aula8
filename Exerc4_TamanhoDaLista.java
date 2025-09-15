
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;


public class Exerc4_TamanhoDaLista {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> listas = new ArrayList<>();   
        
        String opc;
        
       System.out.println("Digite 4 Letras: ");
        for (int i = 0; i < 4; i++) {
            System.out.println("Letra "+(i+1)+" :");    
             opc = teclado.nextLine();
            listas.add(opc);
            
            
            
            
              int tamanho = listas.size();
             System.out.println("Tem " +tamanho+ " Letras");
             
             
            
            
        }
        
        
        
        
        
        
        
        
    }
    
}
