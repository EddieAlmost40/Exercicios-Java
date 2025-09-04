package com.leonidas;

import java.util.Scanner;

public class Advinha {

	public static void main(String[] args) {
		int persas = 10000;
		int chute;
		Scanner teclado = new Scanner(System.in);
		
		do {
			System.out.println("Quantos soldados os 300 de Esparta vão enfrentar?");
			chute = teclado.nextInt();
			if (chute < persas) {
				System.out.println("Um pouco mais!");
				System.out.println("Dê um novo palpite");
			}
			else if (chute > persas) {
				System.out.println("Um pouco menos!");
				System.out.println("Dê um novo palpite");
			}
		} while (chute != persas);
		
		System.out.println("Acertô, Mizeravi!");
		teclado.close();
	}
}
