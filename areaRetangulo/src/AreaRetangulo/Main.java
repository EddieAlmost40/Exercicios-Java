package AreaRetangulo;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Digite a base do retangulo: ");
		double base = teclado.nextDouble();
		System.out.println("Digite a altura do retângulo: ");
		double altura = teclado.nextDouble();
		double areaRetangulo = base * altura;
		System.out.printf("A area do retangulo de base %.2f e altura %.2f /n é %.2f", base, altura, areaRetangulo);
	}
}
