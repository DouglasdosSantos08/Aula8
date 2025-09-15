
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc3_VerificarContém {
    
    public static void main(String[] args) {
       
        String opc;
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> cores = new ArrayList<>();
        
System.out.println("============");
       cores.add("Vermelho");
       cores.add("Verde");
       cores.add("Azul");
System.out.println("============");       
             
        System.out.println(cores);
             
       
       
        System.out.println("A cor amarela está na lista?");
       opc = teclado.nextLine();
        
        boolean contemAmarelo = cores.contains("Amarelo");
             System.out.println("A lista não contem? "+contemAmarelo);
        
        
        
        
        
        
    }
    
}
