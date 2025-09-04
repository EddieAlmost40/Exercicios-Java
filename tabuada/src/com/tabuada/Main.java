package com.tabuada;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Insira o número que você saber a tabuada: ");
		float numero = teclado.nextFloat();
		System.out.printf("A tabuada de %.2f é: \n", numero);
		for (int i = 1; i <= 10; i++ ) {
			float tabuada = numero * i;
			System.out.printf("%.2f x %d = %.2f \n", numero, i, tabuada);
		}

	}

}
