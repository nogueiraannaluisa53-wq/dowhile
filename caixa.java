package dowhile;

import java.util.Scanner;

public class caixa {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int escolha, depositar = 0, saque = 0;
		double saldo = 1000;
		boolean sair = false;

		do {
			System.out.println("O que deseja realizar: ");
			System.out.println(" 1 - Consultar saldo ");
			System.out.println(" 2 - Depositar dinheiro ");
			System.out.println(" 3 - Sacar dinheiro");
			System.out.println(" 4 - Encerrar sistema ");
			escolha = ler.nextInt();
			ler.close();

			switch (escolha) {
			case 1:
				System.out.println("Seu saldo é de: " + saldo);
				break;
			case 2:
				depositar = 0;
				System.out.println("Quanto você deseja depositar? ");
				depositar = ler.nextInt();
				saldo += depositar;
				System.out.println("Valor depositado com sucesso! ");
				break;
			case 3:
				System.out.println("Você sacou" + saque + "rais! ");
				break;
			case 4:
				System.out.println("Obrigado (a) pela preferência! ");
			default:
				break;
			}
		} while (!sair);

	}
}
