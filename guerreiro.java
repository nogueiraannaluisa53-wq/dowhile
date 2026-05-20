package dowhile;

import java.util.Scanner;

public class guerreiro {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		int pontos = 100, danos = 0;

		System.out.println("Bem-vindo ao jogo 'Sobreviva!' ");
		System.out.println("Ao iniciar, você terá 100 pontos. ");
		System.out.println("Quem sabe eles se mantenham até o final? ");

		do {
			System.out.println("Após esta rodada, quantos danos foram levados? ");
			danos = ler.nextInt();

			pontos = pontos - danos;
			System.out.println("Isso significa que você tem " + pontos + " pontos!");

		} while (pontos > 0);
		System.out.println("GAME OVER! ");
		ler.close();

	}
}
