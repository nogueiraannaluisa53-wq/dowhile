package dowhile;

import java.util.Scanner;

public class senha {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int senhacorreta = 1234, senhadigitada;
		int tentativas = 0;
		
		do {
			tentativas++;
			System.out.println("Digite a senha: ");
			senhadigitada = ler.nextInt();
			
			if (senhacorreta != senhadigitada) {
				System.out.println("Acesso negado! ");
			}
		} while (senhacorreta != senhadigitada);
		System.out.println("Acesso liberado! ");
		System.out.println("O total de tentativas foi de: " + tentativas);
		ler.close();
	}
}
