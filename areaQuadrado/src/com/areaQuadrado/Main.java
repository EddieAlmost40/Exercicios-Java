package com.areaQuadrado;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Informe o lado do quadrado: ");
		Double lado = teclado.nextDouble();
		Double area = lado * lado;
		System.out.printf("O quadrado de lado %.2f tem área de %.2f", lado, area);
	}

}
