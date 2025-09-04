package com.nNumeros;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;


public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escolha o primeiro número: ");
		int numero1 = teclado.nextInt();
		int numeroLido;
		int contador = 2;
		List<Integer> numeros = new ArrayList<>();
		do {
			System.out.printf("Adicione o %dº número: ", contador);
			numeroLido = teclado.nextInt();
			if (numeroLido > numero1 && numeroLido % numero1 == 0) {
				System.out.println("Número adicionado!");
				numeros.add(numeroLido);
			} else if (numeroLido > numero1 && numeroLido % numero1 != 0) {
				System.out.println("Fim da leitura de dados.");
				break;
			} else if (numeroLido <= numero1){
				System.out.println("Número adicionado menor ou igual ao primeiro número.");
				System.out.println("Número ignorado!");
			}
			contador = ++contador;
						
		} while (true);
		
		System.out.println(numeros);
		
		teclado.close();
	}
	

}
