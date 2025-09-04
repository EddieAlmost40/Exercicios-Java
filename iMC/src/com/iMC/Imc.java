package com.iMC;

import java.util.Scanner;

public class Imc {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Digite seu peso: ");
		double peso = teclado.nextDouble();
		System.out.println("Digiete a sua altura: ");
		double h = teclado.nextDouble();
		double imc = peso/(h*h);
		System.out.printf("Seu IMC é: %.2f",imc);
		teclado.close();
	}

}
