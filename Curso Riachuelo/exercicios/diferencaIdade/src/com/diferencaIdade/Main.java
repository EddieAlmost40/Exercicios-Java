package com.diferencaIdade;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Insira o nome e a idade da primeira pessoa: ");
		String nome1 = teclado.next();
		int idade1 = teclado.nextInt();
		System.out.println("Insira o nome e a idade da segunda pessoa: ");
		String nome2 = teclado.next();
		int idade2 = teclado.nextInt();
		int diferenca;
		if (idade1 > idade2) {
			diferenca = idade1 - idade2;
		}
		else if (idade2 > idade1) {
			diferenca = idade2 - idade1;
		}
		else diferenca = 0;
		System.out.printf("A diferenca de idade entre %s e %s é igual a %d anos.", nome1, nome2, diferenca);
	}

}
