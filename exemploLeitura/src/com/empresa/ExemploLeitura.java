package com.empresa;
import java.util.Scanner;
public class ExemploLeitura {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Digite sua idade");
		int idade=teclado.nextInt();
		System.out.println("Sua idade é: " + idade + " anos.");
	}

}
