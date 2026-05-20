package dowhile;

import java.util.Scanner;

public class lanchonete {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int escolha, itens = 0, valor = 0;
		boolean sair = false;
		
		do {
			System.out.println("O que deseja comprar: ");
			System.out.println(" 1 - Hambúrguer: R$20 ");
			System.out.println(" 2 - Refrigerante: R$8 ");
			System.out.println(" 3 - Batata frita: R$15 ");
			System.out.println(" 4 - Finalizar pedido ");
			escolha = ler.nextInt();
	

			switch (escolha) {
			case 1:
				System.out.println("Você escolheu hambúrguer. Quantos deseja comprar? ");
				itens = ler.nextInt();
				escolha += itens;
				valor += itens * 20;
				System.out.println("O gasto foi de: " + itens* 20);
				break;
				
			case 2: 
				System.out.println("Você escolheu refrigerante. Quantos deseja comprar? ");
				itens = ler.nextInt();
				escolha += itens;
				valor += itens * 8;
				System.out.println("O gasto foi de: " + itens* 8);
				break;	
				
			case 3: 
				System.out.println("Você escolheu batata frita. Quantos deseja comprar? ");
				itens = ler.nextInt();
				escolha += itens;
				valor += itens * 15;
				System.out.println("O gasto foi de: " + itens* 15);
				break;
				
			case 4: 
				System.out.println("O valor final foi de: " + valor);
				System.out.println("A quantidade de itens foram: " + itens);
				
				if (valor > 100) {
					System.out.println("Você possui um desconto de 10%, totalizando em: " + valor * 0.1);
					valor = ler.nextInt();
					ler.close();
				}
				sair = true;
				break;
		
			}
		} while (!sair);
		System.out.println("Fim da compra! ");

	}
}
