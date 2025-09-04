package com.nomeIdade;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int anoAtual = 2025;
		System.out.println("Informe o seu nome: ");
		String nome = teclado.next();
		System.out.println("Informe seu ano de nascimento");
		int nas = teclado.nextInt();
		int idade = anoAtual - nas;
		System.out.printf("Seu nome é %s e você tem %d anos de idade.", nome, idade);
	}

}
