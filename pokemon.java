package dowhile;

import java.util.Scanner;

public class pokemon {

	public static void main(String[] args) {
		int escolha;
		
		Scanner ler = new Scanner(System.in);
		
		do {
			System.out.println("Escolha seu Pokemon ");
			System.out.println("1 - Charmander ");
			System.out.println("2 - Bulbassaur ");
			System.out.println("3 - Squirtle ");
			System.out.println("Digite sua escolha ");
			escolha = ler.nextInt();
			
			switch (escolha) {
			case 1: 
				System.out.println("Um pokemon de fogo! ");
				break;
			case 2: 
				System.out.println("Um tipo de planta! ");
				break;
			case 3: 
				System.out.println("Um tipo de água! ");
				break;
				default: 
					System.out.println("Escolha inválida! ");
			}
		} while (escolha <1 || escolha >3);
		ler.close();
		System.out.println("Saindo do laboratório com seu novo pokemon! ");
		
		
	}
}
