package com.impressãoReversa;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class ImpressãoReversaClass {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		List<String> listaDeNomes = new ArrayList<>();
		String entrada;
		
		do {
			System.out.println("Insira uma palavra ou frase (Digite 'fim' para terminar): ");
			entrada = teclado.nextLine();
			if (entrada.equalsIgnoreCase("fim")) {
				break;
			}
			listaDeNomes.add(entrada);
		} while(true);
		
		System.out.println("Lista Original: ");
		for (String nome: listaDeNomes) {
			System.out.println("-" + nome);
		}
		
		System.out.println("Lista Reversa: ");
		for (int i = listaDeNomes.size() - 1; i >= 0; i--) {
            System.out.println(listaDeNomes.get(i));
        }
		
		teclado.close();		
	}
}
