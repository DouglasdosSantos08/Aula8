
package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;


public class Exemp03_SubstituirElementos {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> frutas = new ArrayList<>();
        
        System.out.println("Digite 5 nomes de frutas: ");
        for (int i = 0; i < 5; i++) {
            System.out.println("Fruta "+(i+1)+" :");    
            String fruta = teclado.nextLine();
            frutas.add(fruta);
            
            
        }
        System.out.println("Digite a nova fruta para substituir a terceira: ");
        String novaFruta = teclado.nextLine();
        frutas.set(2, novaFruta);
        
        System.out.println("Lista de frutas após a substituição: "+frutas);
        
        
        
        
        
    }
    
}
