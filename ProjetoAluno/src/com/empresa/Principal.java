package com.empresa;

public class Principal {

	public static void main(String[] args) {
		Aluno mario = new Aluno();
		mario.cpf = "111.111.111-11";
		mario.nome = "Super Mário";
		mario.matricula = 1001;
		mario.info();
		Media mariom = new Media();
		mariom.n1 = 8f;
		mariom.n2 = 9.5f;
		mariom.n3 = 8.5f;
		float resultado = mariom.aritmetica();
		System.out.println("Média = " + resultado);
			resultado = mariom.ponderada();
			System.out.println("Ponderada = " + resultado);
			System.out.println("");
		
		Aluno luigi = new Aluno();
		luigi.cpf = "222.222.222-22";
		luigi.nome = "Super Luigi";
		luigi.matricula = 1002;
		luigi.info();
		Media luigim = new Media();
		luigim.n1 = 5.5f;
		luigim.n2 = 4.3f;
		luigim.n3 = 3.1f;
		float resultadol = luigim.aritmetica();
		System.out.println("Média = " + resultadol);
			resultadol = luigim.ponderada();
			System.out.println("Ponderada = " + resultadol);
			System.out.println("");
		
		Aluno yoshi = new Aluno();
		yoshi.cpf = "333.333.333-33";
		yoshi.nome = "Super Yoshi";
		yoshi.matricula = 1000;
		yoshi.info();
		Media yoshim = new Media();
		yoshim.n1 = 10f;
		yoshim.n2 = 10f;
		yoshim.n3 = 10f;
		float resultadoy = yoshim.aritmetica();
		System.out.println("Média = " + resultadoy);
			resultadoy = yoshim.ponderada();
			System.out.println("Ponderada = " + resultadoy);
			System.out.println("");
		
		Aluno antigo;
		if(mario.matricula < luigi.matricula && mario.matricula < yoshi.matricula) {
			antigo = mario;
		}
		
		else if(luigi.matricula < mario.matricula && luigi.matricula < yoshi.matricula) {
			antigo = luigi;
		}
		
		else {
			antigo = yoshi;
		}
		System.out.println("Aluno mais antigo: " + antigo.nome);
	}
}