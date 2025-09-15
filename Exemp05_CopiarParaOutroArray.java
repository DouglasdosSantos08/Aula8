
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Exemp05_CopiarParaOutroArray {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        ArrayList<String> animais = new ArrayList<>();
        
          System.out.println("Digite 4 nomes de animais: ");
        for (int i = 0; i < 4; i++) {
            System.out.println("animal "+(i+1)+" :");    
            String animal = teclado.nextLine();
            animais.add(animal);
        
        
    }
        ArrayList<String> copiaAnimais = new ArrayList<>(animais);
        System.out.println("novo ArrayList de animais: "+copiaAnimais);
        
        
    }      
        
}
