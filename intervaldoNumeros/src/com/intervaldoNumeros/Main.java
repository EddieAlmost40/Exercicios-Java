package com.intervaldoNumeros;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Escolha um primeiro número: ");
		int numero1 = teclado.nextInt();
		int numero2;
		do {
			System.out.println("Escolha um segundo número (Tem que ser maior que o primeiro): ");
			numero2 = teclado.nextInt();
			if (numero1 >= numero2) {
				System.out.println("Erro! O segundo número tem que ser maior que o primeiro.");
			}
		} while (numero1 >= numero2);
		
		System.out.printf("O primeiro número é %d e o segundo é %d\n", numero1, numero2);
		
		teclado.nextLine();
		
		System.out.println("Escolha impar ou par: ");
		String parOuImpar;
		
		do {
            parOuImpar = teclado.nextLine();
            
            if (!parOuImpar.equalsIgnoreCase("impar") && !parOuImpar.equalsIgnoreCase("par")) {
                System.out.println("Opção inválida. Tente novamente.");
            }
		} while (!parOuImpar.equalsIgnoreCase("impar") && !parOuImpar.equalsIgnoreCase("par"));
		
			if (parOuImpar.equalsIgnoreCase("impar")) {
	            System.out.println("Você escolheu ímpar.");
	        } else {
	            System.out.println("Você escolheu par.");
	        }
		
		if (parOuImpar.equalsIgnoreCase("impar")) {
			System.out.printf("Lista dos números impares entre %d e %d:\n", numero2, numero1);
			for (int i = numero2; i >= numero1; i--) {
				if (i % 2 == 1) {
					System.out.println(i);
				}
			}
		} else {
			System.out.printf("Lista dos números pares entre %d e %d:\n", numero2, numero1);
			for (int i = numero2; i >= numero1; i--) {
				if (i % 2 == 0) {
					System.out.println(i);
				}
			}
		}
			
		}
	
	}


