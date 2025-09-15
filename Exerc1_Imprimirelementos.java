
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc1_Imprimirelementos {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();
        
        System.out.println("Digite 5 nomes de Cidades: ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Cidade "+(i+1)+" :");    
            String nome = teclado.nextLine();
            nomes.add(nome);
       
            
            
        
        
        }
        System.out.println("Suas cidades são "+nomes);
        
    }
    
}
