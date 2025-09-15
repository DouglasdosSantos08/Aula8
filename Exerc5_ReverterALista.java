package Aula8_ARRAYLIST;

import java.util.ArrayList;
import java.util.Scanner;

public class Exerc5_ReverterALista {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ArrayList<String> palavras = new ArrayList<>();

        String opc;

        System.out.println("Digite 6 Palavras: ");
        for (int i = 0; i < 6; i++) {
            System.out.println("Palavra " + (i + 1) + " :");
            opc = teclado.nextLine();
            palavras.add(opc);

        }
        System.out.println("Suas " + palavras + " São");

        int tamanho = palavras.size();

        System.out.println("Ordem Inversa");
        for (int i = 0; i <= tamanho / 2; i++) {
            String temp = palavras.get(i);
            palavras.set(i, palavras.get(tamanho - 1 - i));

            palavras.set(tamanho - 1 - i, temp);
            
            
        }
        System.out.println("Lista Revertida: "+palavras);
    }

}
