
package Aula8_ARRAYLIST;

import java.util.ArrayList;


public class Exemplo01ArrayList {
    
    public static void main(String[] args) {
        
      
      //criar um arraylist de String  
       ArrayList<String>ListadeNomes = new ArrayList<>(); 
       
       //adicionar alguns elementos nele
      ListadeNomes.add("Douglas"); 
       ListadeNomes.add("Brenda"); 
        ListadeNomes.add("Gui");
        
     
            
           //ver o nome da posição 0 - Douglas 
             String primeiroNome = ListadeNomes.get(0);
        System.out.println(primeiroNome);
             
             
             
             //remover um elemento
           //  ListadeNomes.remove("brenda"); //removendo o NOME
             ListadeNomes.remove(1);
             
             
             //Verificar o Tamanho da Lista
             int tamanho = ListadeNomes.size();
             System.out.println(tamanho);
             
             //verificar se a lista contem um elemento x
             boolean contemGui = ListadeNomes.contains("Gui");
             System.out.println("A lista contem o nome Douglas? "+contemGui);
             //retornar True se "Ryan" Estiver na lista 
               
            
             
             
       //imprimir os elementos da lista
        for(String nome : ListadeNomes) { //cada elemento da ListadeNomes
            System.out.println(nome);        //ele vai imprimir o 'nome'
             
             
             
        }
        
        
        
    }
    
}
