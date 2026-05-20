package dowhile;

import java.util.Scanner;

public class corrida {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int carroA = 0, carroB = 0;

		System.out.println("Bem-vindo a corrida dos carros! ");

		do {
			System.out.println("Quantos metros foram percorridos até aqui com o carro A? ");
			carroA += ler.nextInt();
			
			System.out.println("E com o carro B?");
			carroB += ler.nextInt();
			
			if (carroA == carroB) {
				System.out.println("Empate! ");
			} else if (carroA < carroB) {
				System.out.println("Carro B é líder ");
			} else {
				System.out.println("Carro A líder");
			}

		} while (carroA < 100 && carroB < 100);
		System.out.println("Acabou a corrida! ");
		ler.close();
	}
}
