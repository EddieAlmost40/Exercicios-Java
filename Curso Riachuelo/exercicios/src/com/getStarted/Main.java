package com.getStarted;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Olá, informe o seu nome: ");
		String name = scanner.next();
		System.out.println("informe sua idade: ");
		int age = scanner.nextInt();
		System.out.printf("Olá %s, sua idade é %s anos. \n", name, age);
	}

}
